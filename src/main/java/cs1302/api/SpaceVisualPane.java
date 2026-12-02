package cs1302.api;

import java.util.ArrayList;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Custom visual component rendering spaceflight articles with images and structured labels.
 */
public class SpaceVisualPane extends VBox {
    private final ImageView articleImageView;
    private final Label headlineLabel;
    private final Label metaLabel;
    private final Label summaryLabel;
    private final Label pageLabel;
    private final Button prevButton;
    private final Button nextButton;

    private List<SpaceArticle> articles;
    private int currentIndex;

    /**
     * Constructs a {@code SpaceVisualPane} for browsing spaceflight news results.
     */
    public SpaceVisualPane() {
        super(10);
        this.setPadding(new Insets(12));
        this.setAlignment(Pos.CENTER);
        this.articles = new ArrayList<>();
        this.currentIndex = 0;

        this.articleImageView = new ImageView();
        this.articleImageView.setFitWidth(360);
        this.articleImageView.setFitHeight(210);
        this.articleImageView.setPreserveRatio(true);

        this.headlineLabel = new Label("Enter a space topic above to load mission briefings.");
        this.headlineLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
        this.headlineLabel.setWrapText(true);
        this.headlineLabel.setMaxWidth(820);

        this.metaLabel = new Label("Source: -  |  Published: -");

        this.summaryLabel = new Label("Article summary will appear here.");
        this.summaryLabel.setWrapText(true);
        this.summaryLabel.setMaxWidth(820);

        this.prevButton = new Button("Previous Article");
        this.nextButton = new Button("Next Article");
        this.pageLabel = new Label("0 / 0");

        this.prevButton.setDisable(true);
        this.nextButton.setDisable(true);

        this.prevButton.setOnAction(e -> showArticle(this.currentIndex - 1));
        this.nextButton.setOnAction(e -> showArticle(this.currentIndex + 1));

        HBox navBar = new HBox(12, this.prevButton, this.pageLabel, this.nextButton);
        navBar.setAlignment(Pos.CENTER);

        this.getChildren().addAll(
            this.articleImageView,
            this.headlineLabel,
            this.metaLabel,
            this.summaryLabel,
            navBar
        );
    } // SpaceVisualPane

    /**
     * Loads a new list of articles into the visual viewer.
     *
     * @param results list of {@code SpaceArticle} items
     */
    public void setArticles(List<SpaceArticle> results) {
        this.articles = (results == null) ? new ArrayList<>() : results;
        this.currentIndex = 0;
        if (this.articles.isEmpty()) {
            this.articleImageView.setImage(null);
            this.headlineLabel.setText("No spaceflight articles matched your search.");
            this.metaLabel.setText("Source: -  |  Published: -");
            this.summaryLabel.setText("Try another keyword such as Rocket, NASA, or Orbit.");
            this.pageLabel.setText("0 / 0");
            this.prevButton.setDisable(true);
            this.nextButton.setDisable(true);
        } else {
            showArticle(0);
        } // if
    } // setArticles

    /**
     * Updates all visual nodes to display the article at {@code index}.
     *
     * @param index list position
     */
    private void showArticle(int index) {
        if (index < 0 || index >= this.articles.size()) {
            return;
        } // if
        this.currentIndex = index;
        SpaceArticle item = this.articles.get(index);

        String title = (item.getTitle() != null) ? item.getTitle() : "Untitled Article";
        String source = (item.getNewsSite() != null) ? item.getNewsSite() : "Unknown Source";
        String date = (item.getPublishedAt() != null && item.getPublishedAt().length() >= 10)
            ? item.getPublishedAt().substring(0, 10) : "Unknown Date";

        this.headlineLabel.setText(title);
        this.metaLabel.setText("Source: " + source + "  |  Published: " + date);

        String summary = (item.getSummary() != null) ? item.getSummary().trim() : "";
        if (summary.length() > 240) {
            summary = summary.substring(0, 240) + "...";
        } // if
        this.summaryLabel.setText(summary.isEmpty() ? "No summary available." : summary);

        this.pageLabel.setText((index + 1) + " / " + this.articles.size());
        this.prevButton.setDisable(index == 0);
        this.nextButton.setDisable(index == this.articles.size() - 1);

        if (item.getImageUrl() != null && !item.getImageUrl().isBlank()) {
            this.articleImageView.setImage(new Image(item.getImageUrl(), true));
        } else {
            this.articleImageView.setImage(null);
        } // if
    } // showArticle
} // SpaceVisualPane
