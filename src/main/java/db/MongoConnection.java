package db;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.bson.Document;

/**
 * Manages the connection to the MongoDB database and provides access to collections.
 */
public class MongoConnection {

    private static MongoConnection instance;

    private final MongoClient mongoClient;
    private final MongoDatabase database;

    // The database name is still configured here, but the connection string is externalized.
    private static final String DATABASE_NAME = "visitorLogDB";
    private static final String LOGS_COLLECTION = "logs";
    private static final String ADMIN_COLLECTION = "admins";

    /**
     * Private constructor to initialize the MongoDB connection by reading from a properties file.
     */
    private MongoConnection() {
        Properties props = new Properties();
        // Load the properties file from the classpath.
        try (InputStream input = MongoConnection.class.getResourceAsStream("/config.properties")) {
            if (input == null) {
                // This is a critical error, the application cannot start without its configuration.
                throw new RuntimeException("Fatal Error: config.properties file not found on the classpath.");
            }
            props.load(input);
            String connectionString = props.getProperty("mongodb.uri");

            if (connectionString == null || connectionString.trim().isEmpty()) {
                throw new RuntimeException("Fatal Error: 'mongodb.uri' is not defined in config.properties.");
            }
            
            // Now, use the connection string from the file.
            this.mongoClient = MongoClients.create(connectionString);
            this.database = mongoClient.getDatabase(DATABASE_NAME);

        } catch (IOException ex) {
            // This is also a critical failure.
            throw new RuntimeException("Fatal Error: Could not load config.properties.", ex);
        }
    }

    /**
     * Gets the single instance of the MongoConnection class.
     */
    public static synchronized MongoConnection getInstance() {
        if (instance == null) {
            instance = new MongoConnection();
        }
        return instance;
    }

    /**
     * Gets the collection for visitor logs.
     */
    public MongoCollection<Document> getLogsCollection() {
        return database.getCollection(LOGS_COLLECTION);
    }

    /**
     * Gets the collection for admin accounts.
     */
    public MongoCollection<Document> getAdminCollection() {
        return database.getCollection(ADMIN_COLLECTION);
    }
}