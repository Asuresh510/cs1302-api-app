package cs1302.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Space & Culinary Explorer application showcasing the Spaceflight News API
 * and TheMealDB API using custom JavaFX components.
 */
public class ApiApp extends Application {
    private static final HttpClient HTTP_CLIENT = HttpClient.newBuilder()
        .version(HttpClient.Version.HTTP_2)
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build();

    private static final Gson GSON = new GsonBuilder()
        .setPrettyPrinting()
        .create();

    private SpaceInputPane spaceInputPane;
    private SpaceVisualPane spaceVisualPane;
    private MealInputPane mealInputPane;
    private MealVisualPane mealVisualPane;
    private Label statusLabel;
    private int requestCount;

    /**
     * Constructs an {@code ApiApp} instance.
     */
    public ApiApp() {
        this.requestCount = 0;
    } // ApiApp

    /** {@inheritDoc} */
    @Override
    public void start(Stage stage) {
        this.spaceInputPane = new SpaceInputPane();
        this.spaceVisualPane = new SpaceVisualPane();
        this.mealInputPane = new MealInputPane();
        this.mealVisualPane = new MealVisualPane();

        this.statusLabel = new Label("Status: Ready. Choose an API tab above to search.");
        this.statusLabel.setPadding(new Insets(8, 12, 8, 12));
        this.statusLabel.setStyle("-fx-background-color: #efefef; -fx-font-weight: bold;");

        VBox spaceTabContent = new VBox(8,
            new Label("Active API: Spaceflight News API (api.spaceflightnewsapi.net)"),
            this.spaceInputPane,
            this.spaceVisualPane
        );
        spaceTabContent.setPadding(new Insets(10));

        VBox mealTabContent = new VBox(8,
            new Label("Active API: TheMealDB Culinary Database (themealdb.com)"),
            this.mealInputPane,
            this.mealVisualPane
        );
        mealTabContent.setPadding(new Insets(10));

        Tab spaceTab = new Tab("1. Spaceflight News API", spaceTabContent);
        spaceTab.setClosable(false);

        Tab mealTab = new Tab("2. TheMealDB Culinary API", mealTabContent);
        mealTab.setClosable(false);

        TabPane tabPane = new TabPane(spaceTab, mealTab);

        this.spaceInputPane.getSearchButton().setOnAction(e -> handleSpaceSearch());
        this.mealInputPane.getSearchButton().setOnAction(e -> handleMealSearch());

        BorderPane root = new BorderPane();
        root.setCenter(tabPane);
        root.setBottom(this.statusLabel);

        Scene scene = new Scene(root, 960, 620);
        stage.setTitle("Space & Culinary Explorer - CSCI 1302 API App");
        stage.setScene(scene);
        stage.setMaxWidth(1280);
        stage.setMaxHeight(720);
        stage.show();
    } // start

    /**
     * Sends an asynchronous HTTP GET request to the Spaceflight News API.
     */
    private void handleSpaceSearch() {
        String topic = this.spaceInputPane.getTopicQuery();
        if (topic.isEmpty()) {
            this.statusLabel.setText("Status: Please enter a space keyword before searching.");
            return;
        } // if

        int limit = this.spaceInputPane.getArticleLimit();
        setButtonsDisabled(true);
        this.statusLabel.setText("Status: Querying Spaceflight News API...");

        Thread worker = new Thread(() -> {
            try {
                String encoded = URLEncoder.encode(topic, StandardCharsets.UTF_8);
                String uri = "https://api.spaceflightnewsapi.net/v4/articles/?search="
                    + encoded + "&limit=" + limit;

                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .GET()
                    .build();

                HttpResponse<String> response = HTTP_CLIENT.send(
                    request, HttpResponse.BodyHandlers.ofString()
                );

                if (response.statusCode() != 200) {
                    throw new IOException("HTTP Status " + response.statusCode());
                } // if

                SpaceNewsResponse parsed = GSON.fromJson(
                    response.body(), SpaceNewsResponse.class
                );
                List<SpaceArticle> results = (parsed != null) ? parsed.getResults() : null;

                Platform.runLater(() -> {
                    this.requestCount++;
                    this.spaceVisualPane.setArticles(results);
                    applyRateLimitCooldown("Spaceflight News API");
                });
            } catch (IOException | InterruptedException ex) {
                Platform.runLater(() -> {
                    this.statusLabel.setText("Error querying Spaceflight News: " + ex.getMessage());
                    setButtonsDisabled(false);
                });
            } // try
        });
        worker.setDaemon(true);
        worker.start();
    } // handleSpaceSearch

    /**
     * Sends an asynchronous HTTP GET request to TheMealDB API.
     */
    private void handleMealSearch() {
        String dish = this.mealInputPane.getDishQuery();
        if (dish.isEmpty()) {
            this.statusLabel.setText("Status: Please enter a dish keyword before searching.");
            return;
        } // if

        String cuisine = this.mealInputPane.getSelectedCuisine();
        setButtonsDisabled(true);
        this.statusLabel.setText("Status: Querying TheMealDB API...");

        Thread worker = new Thread(() -> {
            try {
                String encoded = URLEncoder.encode(dish, StandardCharsets.UTF_8);
                String uri = "https://www.themealdb.com/api/json/v1/1/search.php?s=" + encoded;

                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .GET()
                    .build();

                HttpResponse<String> response = HTTP_CLIENT.send(
                    request, HttpResponse.BodyHandlers.ofString()
                );

                if (response.statusCode() != 200) {
                    throw new IOException("HTTP Status " + response.statusCode());
                } // if

                MealSearchResponse parsed = GSON.fromJson(
                    response.body(), MealSearchResponse.class
                );
                List<MealItem> filtered = filterMealsByCuisine(parsed, cuisine);

                Platform.runLater(() -> {
                    this.requestCount++;
                    this.mealVisualPane.setMeals(filtered);
                    applyRateLimitCooldown("TheMealDB API");
                });
            } catch (IOException | InterruptedException ex) {
                Platform.runLater(() -> {
                    this.statusLabel.setText("Error querying TheMealDB API: " + ex.getMessage());
                    setButtonsDisabled(false);
                });
            } // try
        });
        worker.setDaemon(true);
        worker.start();
    } // handleMealSearch

    /**
     * Filters returned meals by the user's selected cuisine origin.
     *
     * @param response parsed {@code MealSearchResponse}
     * @param cuisine selected cuisine filter
     * @return filtered list of {@code MealItem} objects
     */
    private List<MealItem> filterMealsByCuisine(MealSearchResponse response, String cuisine) {
        List<MealItem> matches = new ArrayList<>();
        if (response == null || response.getMeals() == null) {
            return matches;
        } // if
        for (MealItem item : response.getMeals()) {
            if ("Any".equalsIgnoreCase(cuisine)
                || (item.getStrArea() != null && item.getStrArea().equalsIgnoreCase(cuisine))) {
                matches.add(item);
            } // if
        } // for
        return matches;
    } // filterMealsByCuisine

    /**
     * Disables search controls briefly and displays a rate-limit notice to the user.
     *
     * @param apiName name of the API queried
     */
    private void applyRateLimitCooldown(String apiName) {
        this.statusLabel.setText(
            "Total Requests: " + this.requestCount
            + " | Intentionally waiting 1.5s to deal with " + apiName + " rate limits..."
        );
        PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
        pause.setOnFinished(event -> {
            setButtonsDisabled(false);
            this.statusLabel.setText(
                "Status: Ready (Total API requests made: " + this.requestCount + ")"
            );
        });
        pause.play();
    } // applyRateLimitCooldown

    /**
     * Enables or disables both search buttons.
     *
     * @param disabled {@code true} to lock buttons, {@code false} to unlock
     */
    private void setButtonsDisabled(boolean disabled) {
        this.spaceInputPane.getSearchButton().setDisable(disabled);
        this.mealInputPane.getSearchButton().setDisable(disabled);
    } // setButtonsDisabled
} // ApiApp
