package com.smartnexus.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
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
    
    @Override
    public void start(Stage primaryStage) {
        logger.info("Starting SmartNexus application");
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MainView.fxml"));
            BorderPane rootLayout = loader.load();
            
            Scene scene = new Scene(rootLayout);
            scene.getStylesheets().add(getClass().getResource("/styles/main.css").toExternalForm());
            
            primaryStage.setTitle("SmartNexus - Collaboration Platform");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(600);
            primaryStage.show();
            
            logger.info("SmartNexus application started successfully");
        } catch (IOException e) {
            logger.error("Failed to start SmartNexus application", e);
            throw new RuntimeException("Application startup failed", e);
        }
    }
    
    /**
     * Main method to launch the application.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}
