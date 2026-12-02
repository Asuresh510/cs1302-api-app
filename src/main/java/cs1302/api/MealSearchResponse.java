package cs1302.api;

import java.util.List;

/**
 * Represents the top-level JSON response from TheMealDB search endpoint.
 */
public class MealSearchResponse {
    private List<MealItem> meals;

    /**
     * Returns the list of meals matching the search query.
     *
     * @return list of {@code MealItem} objects, or {@code null} if none found
     */
    public List<MealItem> getMeals() {
        return meals;
    } // getMeals
} // MealSearchResponse
