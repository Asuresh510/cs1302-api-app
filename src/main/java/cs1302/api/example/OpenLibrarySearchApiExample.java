package cs1302.api.example;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.net.http.HttpRequest;
import java.nio.charset.StandardCharsets;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * Example using Open Library Search API.
 *
 * <p>
 * To run this example on Odin, use the following command:
 *
 * <pre>
 * $ ./run.sh cs1302.api.example.OpenLibrarySearchApiExample
 * </pre>
 *
 * <p>
 * or both of these commands:
 *
 * <pre>
 * $ mvn -e clean compile verify
 * $ mvn -e exec:exec -Dexec.mainClass=cs1302uga.api/cs1302.api.example.OpenLibrarySearchApiExample
 * </pre>
 *
 * @see <a href="https://cs1302book.com/projects/cs1302-api-app/cs1302-api-app-api.html#api-example-open-library-search-api">API Example: Open Library Search API</a>
 * @see cs1302.api.example.OpenLibraryResult
 * @see cs1302.api.example.OpenLibraryDoc
 */
public class OpenLibrarySearchApiExample {

    /**
     * Constructs an {@code OpenLibrarySearchApiExample} object.
     */
    public OpenLibrarySearchApiExample() {
        // No explicit initialization is needed.
    } // OpenLibrarySearchApiExample

    /** HTTP client. */
    public static final HttpClient HTTP_CLIENT = HttpClient.newBuilder()
        .version(HttpClient.Version.HTTP_2)           // uses HTTP protocol version 2 where possible
        .followRedirects(HttpClient.Redirect.NORMAL)  // always redirects, except from HTTPS to HTTP
        .build();                                     // creates the HTTP client

    /** Google {@code Gson} object for parsing JSON-formatted strings. */
    public static final Gson GSON = new GsonBuilder()
        .setPrettyPrinting()                          // enable nice output when printing
        .create();                                    // returns with a reference to a Gson object

    /** Endpoint URI for the Open Library Search API. */
    private static final String ENDPOINT = "https://openlibrary.org/search.json";

    /**
     * Main entry-point for the application.
     * @param args The command-line arguments.
     */
    public static void main(String[] args) {
        String q = "the lord of the rings";
        OpenLibraryResult result = OpenLibrarySearchApiExample.search(q);
        if (result == null) {
            System.err.printf("error fetching result for: %s\n", q);
        } else {
            System.out.printf("numFound = %d\n", result.numFound);
            for (OpenLibraryDoc doc: result.docs) {
                System.out.println(doc.title);
            } // for
        } // if
    } // main

    /**
     * Searches for books using the supplied query.
     * @param q query string
     * @return a reference to the search result, or {@code null} if the request fails
     */
    public static OpenLibraryResult search(String q) {
        System.out.printf("Searching for: %s\n", q);
        System.out.println("This may take some time to download...");
        try {
            String url =  String.format(
                "%s?q=%s",
                OpenLibrarySearchApiExample.ENDPOINT,
                URLEncoder.encode(q, StandardCharsets.UTF_8)
            );
            String json = OpenLibrarySearchApiExample.fetchString(url);
            OpenLibraryResult result = GSON.fromJson(json, OpenLibraryResult.class);
            return result;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        } catch (IllegalArgumentException | IOException e) {
            return null;
        } // try
    } // search

    /**
     * Fetches the response body from a URI.
     * @param uri location of desired content
     * @return a reference to the response body string
     * @throws IOException if an I/O error occurs when sending or receiving
     * @throws InterruptedException if the HTTP client's {@code send} method is
     *     interrupted
     */
    private static String fetchString(String uri) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(uri))
            .build();
        HttpResponse<String> response = HTTP_CLIENT
            .send(request, BodyHandlers.ofString());
        int statusCode = response.statusCode();
        if (statusCode != 200) {
            throw new IOException("response status code not 200:" + statusCode);
        } // if
        return response.body().trim();
    } // fetchString

} // OpenLibrarySearchApiExample
