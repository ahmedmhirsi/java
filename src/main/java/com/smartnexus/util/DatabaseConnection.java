package com.smartnexus.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Utility class for managing database connections.
 * Follows singleton pattern to ensure single connection instance.
 */
public class DatabaseConnection {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseConnection.class);
    private static DatabaseConnection instance;
    private final Properties properties;
    private final String url;
    private final String username;
    private final String password;
    private final String driver;

    private DatabaseConnection() {
        properties = new Properties();
        loadProperties();
        this.url = properties.getProperty("db.url");
        this.username = properties.getProperty("db.username");
        this.password = properties.getProperty("db.password");
        this.driver = properties.getProperty("db.driver");
        
        try {
            Class.forName(driver);
            logger.info("Database driver loaded successfully: {}", driver);
        } catch (ClassNotFoundException e) {
            logger.error("Failed to load database driver: {}", driver, e);
            throw new RuntimeException("Database driver not found", e);
        }
    }

    /**
     * Gets the singleton instance of DatabaseConnection.
     * @return DatabaseConnection instance
     */
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    /**
     * Loads database properties from the configuration file.
     */
    private void loadProperties() {
        try (InputStream input = DatabaseConnection.class.getClassLoader()
                .getResourceAsStream("database.properties")) {
            if (input == null) {
                logger.error("Unable to find database.properties");
                throw new RuntimeException("Database configuration file not found");
            }
            properties.load(input);
            logger.info("Database properties loaded successfully");
        } catch (IOException e) {
            logger.error("Error loading database properties", e);
            throw new RuntimeException("Failed to load database configuration", e);
        }
    }

    /**
     * Creates a new database connection.
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(url, username, password);
        logger.debug("Database connection established");
        return connection;
    }

    /**
     * Closes the given database connection.
     * @param connection Connection to close
     */
    public void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                logger.debug("Database connection closed");
            } catch (SQLException e) {
                logger.error("Error closing database connection", e);
            }
        }
    }

    /**
     * Tests the database connection.
     * @return true if connection is successful, false otherwise
     */
    public boolean testConnection() {
        try (Connection connection = getConnection()) {
            logger.info("Database connection test successful");
            return connection.isValid(5); // 5 seconds timeout
        } catch (SQLException e) {
            logger.error("Database connection test failed", e);
            return false;
        }
    }

    /**
     * Gets the database URL.
     * @return database URL
     */
    public String getUrl() {
        return url;
    }

    /**
     * Gets the database username.
     * @return username
     */
    public String getUsername() {
        return username;
    }
}
