package cs1302.api;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

/**
 * Custom input component for querying TheMealDB RESTful JSON API.
 */
public class MealInputPane extends HBox {
    private final TextField dishField;
    private final ComboBox<String> cuisineFilter;
    private final Button searchButton;

    /**
     * Constructs a {@code MealInputPane} with dish input, cuisine filter, and search button.
     */
    public MealInputPane() {
        super(10);
        this.setPadding(new Insets(10));
        this.setAlignment(Pos.CENTER_LEFT);

        Label dishLabel = new Label("Dish Keyword:");
        this.dishField = new TextField("pasta");
        this.dishField.setPrefWidth(200);

        Label filterLabel = new Label("Preferred Origin:");
        this.cuisineFilter = new ComboBox<>();
        this.cuisineFilter.getItems().addAll(
            "Any", "Italian", "French", "Japanese", "Mexican", "Indian", "American"
        );
        this.cuisineFilter.setValue("Any");

        this.searchButton = new Button("Search Meals");

        this.getChildren().addAll(
            dishLabel,
            this.dishField,
            filterLabel,
            this.cuisineFilter,
            this.searchButton
        );
    } // MealInputPane

    /**
     * Returns the trimmed dish search keyword.
     *
     * @return dish name query
     */
    public String getDishQuery() {
        return this.dishField.getText().trim();
    } // getDishQuery

    /**
     * Returns the selected cuisine origin filter.
     *
     * @return selected cuisine string
     */
    public String getSelectedCuisine() {
        return this.cuisineFilter.getValue();
    } // getSelectedCuisine

    /**
     * Returns the search button for event registration and rate-limit state control.
     *
     * @return search {@code Button}
     */
    public Button getSearchButton() {
        return this.searchButton;
    } // getSearchButton
} // MealInputPane
