import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Manages JDBC connections.
 * Credentials are loaded from a local db.properties file (not committed) or environment variables.
 */
public class Database {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/vehicle_service_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String CONFIG_FILE = "db.properties";

    private Database() {
    }

    public static Connection getConnection() throws SQLException {
        Properties properties = loadProperties();

        String url = getValue(properties, "db.url", "DB_URL", DEFAULT_URL);
        String user = getValue(properties, "db.user", "DB_USER", "");
        String password = getValue(properties, "db.password", "DB_PASSWORD", "");

        if (user.isEmpty()) {
            throw new SQLException("Database user is missing. Set db.user in db.properties or DB_USER env var.");
        }

        return DriverManager.getConnection(url, user, password);
    }

    private static Properties loadProperties() throws SQLException {
        Properties properties = new Properties();
        Path path = Path.of(CONFIG_FILE);

        if (!Files.exists(path)) {
            return properties; // Fall back to environment variables.
        }

        try (InputStream input = Files.newInputStream(path)) {
            properties.load(input);
            return properties;
        } catch (IOException e) {
            throw new SQLException("Could not read " + CONFIG_FILE + ": " + e.getMessage(), e);
        }
    }

    private static String getValue(Properties properties, String propertyKey, String envKey, String defaultValue) {
        String fromProperties = properties.getProperty(propertyKey);
        if (fromProperties != null && !fromProperties.trim().isEmpty()) {
            return fromProperties.trim();
        }

        String fromEnv = System.getenv(envKey);
        if (fromEnv != null && !fromEnv.trim().isEmpty()) {
            return fromEnv.trim();
        }

        return defaultValue;
    }
}
