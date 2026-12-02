package cs1302.api;

/**
 * Represents an individual meal object from TheMealDB API.
 */
public class MealItem {
    private String strMeal;
    private String strCategory;
    private String strArea;
    private String strInstructions;
    private String strMealThumb;

    /**
     * Returns the name of the meal.
     *
     * @return meal name
     */
    public String getStrMeal() {
        return strMeal;
    } // getStrMeal

    /**
     * Returns the culinary category of the meal.
     *
     * @return category name
     */
    public String getStrCategory() {
        return strCategory;
    } // getStrCategory

    /**
     * Returns the geographic origin/cuisine of the meal.
     *
     * @return cuisine area
     */
    public String getStrArea() {
        return strArea;
    } // getStrArea

    /**
     * Returns the preparation instructions.
     *
     * @return preparation instructions
     */
    public String getStrInstructions() {
        return strInstructions;
    } // getStrInstructions

    /**
     * Returns the thumbnail image URL for the dish.
     *
     * @return image URL string
     */
    public String getStrMealThumb() {
        return strMealThumb;
    } // getStrMealThumb
} // MealItem
