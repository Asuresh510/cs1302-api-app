package cs1302.api;

import com.google.gson.annotations.SerializedName;

/**
 * Represents an individual news article from the Spaceflight News API.
 */
public class SpaceArticle {
    private String title;

    @SerializedName("news_site")
    private String newsSite;

    @SerializedName("image_url")
    private String imageUrl;

    @SerializedName("published_at")
    private String publishedAt;

    private String summary;

    /**
     * Returns the article headline.
     *
     * @return article title
     */
    public String getTitle() {
        return title;
    } // getTitle

    /**
     * Returns the publishing news organization.
     *
     * @return news site name
     */
    public String getNewsSite() {
        return newsSite;
    } // getNewsSite

    /**
     * Returns the direct URL to the article's cover image.
     *
     * @return image URL string
     */
    public String getImageUrl() {
        return imageUrl;
    } // getImageUrl

    /**
     * Returns the ISO timestamp when the article was published.
     *
     * @return publication date string
     */
    public String getPublishedAt() {
        return publishedAt;
    } // getPublishedAt

    /**
     * Returns a brief summary of the article.
     *
     * @return summary text
     */
    public String getSummary() {
        return summary;
    } // getSummary
} // SpaceArticle
