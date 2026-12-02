package cs1302.api;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

/**
 * Custom input component for querying the Spaceflight News API.
 */
public class SpaceInputPane extends HBox {
    private final TextField topicField;
    private final ComboBox<Integer> limitBox;
    private final Button searchButton;

    /**
     * Constructs a {@code SpaceInputPane} with mission keyword input, result limit, and button.
     */
    public SpaceInputPane() {
        super(10);
        this.setPadding(new Insets(10));
        this.setAlignment(Pos.CENTER_LEFT);

        Label topicLabel = new Label("Mission / Space Keyword:");
        this.topicField = new TextField("Mars");
        this.topicField.setPrefWidth(210);

        Label countLabel = new Label("Articles:");
        this.limitBox = new ComboBox<>();
        this.limitBox.getItems().addAll(3, 5, 8);
        this.limitBox.setValue(5);

        this.searchButton = new Button("Fetch Space News");

        this.getChildren().addAll(
            topicLabel,
            this.topicField,
            countLabel,
            this.limitBox,
            this.searchButton
        );
    } // SpaceInputPane

    /**
     * Returns the trimmed mission keyword entered by the user.
     *
     * @return keyword string
     */
    public String getTopicQuery() {
        return this.topicField.getText().trim();
    } // getTopicQuery

    /**
     * Returns the selected maximum number of articles to retrieve.
     *
     * @return integer result limit
     */
    public int getArticleLimit() {
        return this.limitBox.getValue();
    } // getArticleLimit

    /**
     * Returns the search button for attaching actions and rate-limit disabling.
     *
     * @return search {@code Button}
     */
    public Button getSearchButton() {
        return this.searchButton;
    } // getSearchButton
} // SpaceInputPane
