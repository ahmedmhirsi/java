package com.smartnexus.ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Main controller for the SmartNexus application.
 * Handles navigation between different views and main application actions.
 */
public class MainController {
    
    private static final Logger logger = LoggerFactory.getLogger(MainController.class);
    
    @FXML
    private StackPane contentArea;
    
    @FXML
    private Label statusLabel;
    
    @FXML
    private Label connectionStatusLabel;
    
    /**
     * Initializes the controller after FXML file has been loaded.
     */
    @FXML
    private void initialize() {
        logger.info("Initializing MainController");
        updateConnectionStatus(true);
        updateStatus("Application ready");
    }
    
    // Menu and toolbar actions
    
    @FXML
    private void handleNewMeeting() {
        logger.info("Opening new meeting dialog");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MeetingDialog.fxml"));
            DialogPane dialogPane = loader.load();
            
            MeetingDialogController controller = loader.getController();
            controller.setMainController(this);
            
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);
            dialog.setTitle("New Meeting");
            dialog.showAndWait();
            
        } catch (IOException e) {
            logger.error("Failed to open meeting dialog", e);
            showErrorAlert("Error", "Failed to open meeting dialog");
        }
    }
    
    @FXML
    private void handleNewChannel() {
        logger.info("Opening new channel dialog");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ChannelDialog.fxml"));
            DialogPane dialogPane = loader.load();
            
            ChannelDialogController controller = loader.getController();
            controller.setMainController(this);
            
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);
            dialog.setTitle("New Channel");
            dialog.showAndWait();
            
        } catch (IOException e) {
            logger.error("Failed to open channel dialog", e);
            showErrorAlert("Error", "Failed to open channel dialog");
        }
    }
    
    @FXML
    private void handleExit() {
        logger.info("Exiting application");
        Stage stage = (Stage) contentArea.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    private void handleRefresh() {
        logger.info("Refreshing current view");
        updateStatus("Refreshing...");
        // Refresh logic would go here
        updateStatus("Ready");
    }
    
    // Navigation actions
    
    @FXML
    private void handleDashboard() {
        logger.info("Navigating to dashboard");
        loadWelcomeView();
        updateStatus("Dashboard loaded");
    }
    
    @FXML
    private void handleViewMeetings() {
        logger.info("Navigating to meetings view");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MeetingView.fxml"));
            Node meetingView = loader.load();
            
            contentArea.getChildren().clear();
            contentArea.getChildren().add(meetingView);
            
            updateStatus("Meetings loaded");
        } catch (IOException e) {
            logger.error("Failed to load meetings view", e);
            showErrorAlert("Error", "Failed to load meetings view");
        }
    }
    
    @FXML
    private void handleViewMessages() {
        logger.info("Navigating to messages view");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MessageView.fxml"));
            Node messageView = loader.load();
            
            contentArea.getChildren().clear();
            contentArea.getChildren().add(messageView);
            
            updateStatus("Messages loaded");
        } catch (IOException e) {
            logger.error("Failed to load messages view", e);
            showErrorAlert("Error", "Failed to load messages view");
        }
    }
    
    @FXML
    private void handleViewChannels() {
        logger.info("Navigating to channels view");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ChannelView.fxml"));
            Node channelView = loader.load();
            
            contentArea.getChildren().clear();
            contentArea.getChildren().add(channelView);
            
            updateStatus("Channels loaded");
        } catch (IOException e) {
            logger.error("Failed to load channels view", e);
            showErrorAlert("Error", "Failed to load channels view");
        }
    }
    
    @FXML
    private void handleSendMessage() {
        logger.info("Opening send message dialog");
        // Implementation for quick message sending
        updateStatus("Message dialog opened");
    }
    
    @FXML
    private void handleAbout() {
        logger.info("Showing about dialog");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About SmartNexus");
        alert.setHeaderText("SmartNexus Collaboration Platform");
        alert.setContentText("Version 1.0.0\n\nA comprehensive collaboration platform for meetings, messages, and channels.\n\nDeveloped with Java, JavaFX, and MySQL.");
        alert.showAndWait();
    }
    
    // Utility methods
    
    /**
     * Loads the welcome view.
     */
    private void loadWelcomeView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/WelcomeView.fxml"));
            Node welcomeView = loader.load();
            
            contentArea.getChildren().clear();
            contentArea.getChildren().add(welcomeView);
        } catch (IOException e) {
            logger.error("Failed to load welcome view", e);
        }
    }
    
    /**
     * Updates the status label.
     * @param status the status message
     */
    public void updateStatus(String status) {
        if (statusLabel != null) {
            statusLabel.setText(status);
        }
    }
    
    /**
     * Updates the connection status label.
     * @param connected true if connected, false otherwise
     */
    public void updateConnectionStatus(boolean connected) {
        if (connectionStatusLabel != null) {
            connectionStatusLabel.setText(connected ? "Connected" : "Disconnected");
            connectionStatusLabel.setStyle(connected ? "-fx-text-fill: green;" : "-fx-text-fill: red;");
        }
    }
    
    /**
     * Shows an error alert.
     * @param title the alert title
     * @param message the alert message
     */
    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Shows an information alert.
     * @param title the alert title
     * @param message the alert message
     */
    public void showInfoAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
