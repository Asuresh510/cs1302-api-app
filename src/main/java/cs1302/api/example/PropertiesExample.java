package cs1302.api.example;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Example driver that shows how to read the {@code "resources/config.properties"}
 * file using the {@link Properties} and {@link FileInputStream} classes.
 *
 * <p>
 * The example assumes {@code "resources/config.properties"} looks like this:
 *
 * <pre>
 * thedogapi.apikey=the-dogapi-key-value
 * thecatapi.apikey=the-catapi-key-value
 * </pre>
 *
 * <p>
 * To run this example on Odin, use the following commands:
 *
 * <pre>
 * $ ./run.sh cs1302.api.example.PropertiesExample
 * </pre>
 *
 * <p>
 * or both of these commands:
 *
 * <pre>
 * $ mvn -e clean compile verify
 * $ mvn -e exec:exec -Dexec.mainClass=cs1302uga.api/cs1302.api.example.PropertiesExample
 * </pre>
 *
 * @see <a href="https://cs1302book.com/projects/cs1302-api-app/cs1302-api-app-api.html#api-example-thedogapi">API Example: TheDogApi</a>
 * @see java.util.Properties
 */
public class PropertiesExample {

    /**
     * Constructs an {@code PropertiesExample} object.
     */
    public PropertiesExample() {
        // No explicit initialization is needed.
    } // PropertiesExample

    /**
     * Main entry-point for the application.
     * @param args The command-line arguments.
     */
    public static void main(String[] args) {

        // path to the config.properties file, relative to the project root directory
        String configPath = "resources/config.properties";

        // the following try-statement is called a try-with-resources statement
        // see https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html
        try (FileInputStream configFileStream = new FileInputStream(configPath)) {
            Properties config = new Properties();
            config.load(configFileStream);
            String dogApiKey = config.getProperty("thedogapi.apikey"); // get thedogapi.apikey
            String catApiKey = config.getProperty("thecatapi.apikey"); // get thecatapi.apikey
            System.out.printf("Dog API key configured: %b%n",
                dogApiKey != null && !dogApiKey.isBlank());
            System.out.printf("Cat API key configured: %b%n",
                catApiKey != null && !catApiKey.isBlank());
        } catch (IOException ioe) {
            System.err.println(ioe);
            ioe.printStackTrace();
        } // try

    } // main

} // PropertiesExample
