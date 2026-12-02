package cs1302.api;

import java.util.List;

/**
 * Represents the top-level JSON response from the Spaceflight News API.
 */
public class SpaceNewsResponse {
    private int count;
    private List<SpaceArticle> results;

    /**
     * Returns the total matching article count.
     *
     * @return article count
     */
    public int getCount() {
        return count;
    } // getCount

    /**
     * Returns the list of spaceflight news articles.
     *
     * @return list of {@code SpaceArticle} objects
     */
    public List<SpaceArticle> getResults() {
        return results;
    } // getResults
} // SpaceNewsResponse
