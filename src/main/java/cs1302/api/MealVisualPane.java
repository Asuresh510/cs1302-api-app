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
 * Custom visual component displaying dish photos and culinary metadata from TheMealDB.
 */
public class MealVisualPane extends VBox {
    private final ImageView mealImageView;
    private final Label mealNameLabel;
    private final Label originCategoryLabel;
    private final Label snippetLabel;
    private final Label counterLabel;
    private final Button prevButton;
    private final Button nextButton;

    private List<MealItem> meals;
    private int currentIndex;

    /**
     * Constructs a {@code MealVisualPane} for browsing returned recipes.
     */
    public MealVisualPane() {
        super(10);
        this.setPadding(new Insets(12));
        this.setAlignment(Pos.CENTER);
        this.meals = new ArrayList<>();
        this.currentIndex = 0;

        this.mealImageView = new ImageView();
        this.mealImageView.setFitWidth(280);
        this.mealImageView.setFitHeight(210);
        this.mealImageView.setPreserveRatio(true);

        this.mealNameLabel = new Label("Search above to explore dishes from TheMealDB.");
        this.mealNameLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");

        this.originCategoryLabel = new Label("Origin: -  |  Category: -");

        this.snippetLabel = new Label("Preparation overview will appear here.");
        this.snippetLabel.setWrapText(true);
        this.snippetLabel.setMaxWidth(780);

        this.prevButton = new Button("Previous Dish");
        this.nextButton = new Button("Next Dish");
        this.counterLabel = new Label("0 / 0");

        this.prevButton.setDisable(true);
        this.nextButton.setDisable(true);

        this.prevButton.setOnAction(e -> showMeal(this.currentIndex - 1));
        this.nextButton.setOnAction(e -> showMeal(this.currentIndex + 1));

        HBox navBox = new HBox(12, this.prevButton, this.counterLabel, this.nextButton);
        navBox.setAlignment(Pos.CENTER);

        this.getChildren().addAll(
            this.mealImageView,
            this.mealNameLabel,
            this.originCategoryLabel,
            this.snippetLabel,
            navBox
        );
    } // MealVisualPane

    /**
     * Populates the visual component with filtered meal results.
     *
     * @param results list of {@code MealItem} objects
     */
    public void setMeals(List<MealItem> results) {
        this.meals = (results == null) ? new ArrayList<>() : results;
        this.currentIndex = 0;
        if (this.meals.isEmpty()) {
            this.mealImageView.setImage(null);
            this.mealNameLabel.setText("No matching dishes found.");
            this.originCategoryLabel.setText("Origin: -  |  Category: -");
            this.snippetLabel.setText("Try another keyword or set Preferred Origin to Any.");
            this.counterLabel.setText("0 / 0");
            this.prevButton.setDisable(true);
            this.nextButton.setDisable(true);
        } else {
            showMeal(0);
        } // if
    } // setMeals

    /**
     * Displays the meal at the specified index.
     *
     * @param index target index in {@code meals}
     */
    private void showMeal(int index) {
        if (index < 0 || index >= this.meals.size()) {
            return;
        } // if
        this.currentIndex = index;
        MealItem meal = this.meals.get(index);

        this.mealNameLabel.setText(meal.getStrMeal());
        this.originCategoryLabel.setText(
            "Origin: " + meal.getStrArea() + "  |  Category: " + meal.getStrCategory()
        );

        String rawInstructions = meal.getStrInstructions();
        if (rawInstructions != null && rawInstructions.length() > 230) {
            rawInstructions = rawInstructions.substring(0, 230).replace("\r\n", " ") + "...";
        } else if (rawInstructions != null) {
            rawInstructions = rawInstructions.replace("\r\n", " ");
        } else {
            rawInstructions = "No instructions provided.";
        } // if
        this.snippetLabel.setText("Summary: " + rawInstructions);

        this.counterLabel.setText((index + 1) + " / " + this.meals.size());
        this.prevButton.setDisable(index == 0);
        this.nextButton.setDisable(index == this.meals.size() - 1);

        if (meal.getStrMealThumb() != null && !meal.getStrMealThumb().isBlank()) {
            this.mealImageView.setImage(new Image(meal.getStrMealThumb(), true));
        } else {
            this.mealImageView.setImage(null);
        } // if
    } // showMeal
} // MealVisualPane
