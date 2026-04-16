package com.smartnexus.ui;

import com.smartnexus.util.DatabaseConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Main JavaFX application class for SmartNexus.
 * Entry point for the GUI application.
 */
public class SmartNexusApp extends Application {

    private static final Logger logger = LoggerFactory.getLogger(SmartNexusApp.class);
    private static boolean dbConnected = false;

    @Override
    public void start(Stage primaryStage) {
        logger.info("Starting SmartNexus application");

        // Test database connection
        dbConnected = testDatabaseConnection();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MainView.fxml"));
            BorderPane rootLayout = loader.load();

            // Pass connection status to controller
            MainController controller = loader.getController();
            controller.updateConnectionStatus(dbConnected);

            Scene scene = new Scene(rootLayout);
            // Load enhanced dark theme CSS v2
            scene.getStylesheets().add(getClass().getResource("/styles/smartnexus-dark-v2.css").toExternalForm());

            primaryStage.setTitle("SmartNexus - Collaboration Platform");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(600);
            primaryStage.show();

            logger.info("SmartNexus application started successfully (DB connected: {})", dbConnected);
        } catch (IOException e) {
            logger.error("Failed to start SmartNexus application", e);
            throw new RuntimeException("Application startup failed", e);
        }
    }

    /**
     * Tests the database connection.
     * @return true if connection is successful, false otherwise
     */
    private boolean testDatabaseConnection() {
        try {
            DatabaseConnection dbConn = DatabaseConnection.getInstance();
            boolean connected = dbConn.testConnection();
            if (connected) {
                logger.info("Database connection successful");
            } else {
                logger.warn("Database connection failed - application will run in offline mode");
                showDatabaseError();
            }
            return connected;
        } catch (Exception e) {
            logger.error("Database connection error: {}", e.getMessage());
            showDatabaseError();
            return false;
        }
    }

    /**
     * Shows an error alert for database connection failure.
     */
    private void showDatabaseError() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Database Connection");
        alert.setHeaderText("Database Connection Failed");
        alert.setContentText("Could not connect to MySQL database at localhost:3306/smartnexus.\n\n" +
                "Please ensure:\n" +
                "1. MySQL server is running\n" +
                "2. Database 'smartnexus' exists\n" +
                "3. Username/password are correct\n\n" +
                "The application will start in offline mode.");
        alert.showAndWait();
    }

    /**
     * Returns the database connection status.
     * @return true if connected to database
     */
    public static boolean isDbConnected() {
        return dbConnected;
    }
    
    /**
     * Main method to launch the application.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}
