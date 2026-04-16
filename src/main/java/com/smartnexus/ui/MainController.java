package com.smartnexus.ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javafx.event.ActionEvent;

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
    
    @FXML
    private HBox navDashboard;
    @FXML
    private HBox navMeetings;
    @FXML
    private HBox navChannels;
    @FXML
    private HBox navMessages;
    
    /**
     * Initializes the controller after FXML file has been loaded.
     */
    @FXML
    private void initialize() {
        logger.info("Initializing MainController");
        handleDashboard(); // Load dashboard by default
        updateStatus("Application ready");
    }
    
    private void setActiveNavItem(HBox activeItem) {
        // Reset all
        navDashboard.getStyleClass().remove("sidebar-item-active");
        navMeetings.getStyleClass().remove("sidebar-item-active");
        navChannels.getStyleClass().remove("sidebar-item-active");
        navMessages.getStyleClass().remove("sidebar-item-active");
        
        // Set active
        if (activeItem != null) {
            activeItem.getStyleClass().add("sidebar-item-active");
        }
    }
    
    // Menu and toolbar actions
    
    @FXML
    public void handleNewMeeting() {
        logger.info("Opening new meeting dialog");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MeetingDialog.fxml"));
            DialogPane dialogPane = loader.load();
            
            MeetingDialogController controller = loader.getController();
            controller.setMainController(this);
            
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);
            dialog.setTitle("New Meeting");
            
            // Add custom styling to dialog
            dialog.getDialogPane().getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());
            
            // Handle save button specifically
            // Safety check for button presence to prevent IndexOutOfBoundsException
            Button saveButton = null;
            if (dialog.getDialogPane().getButtonTypes().size() > 0) {
                saveButton = (Button) dialog.getDialogPane().lookupButton(dialog.getDialogPane().getButtonTypes().get(0));
            } else {
                // Look for our custom button ID
                saveButton = (Button) dialog.getDialogPane().lookup("#createButton");
            }
            
            if (saveButton != null) {
                saveButton.addEventFilter(ActionEvent.ACTION, event -> {
                    if (!controller.saveMeeting()) {
                        event.consume(); // Prevent dialog from closing if validation fails
                    } else if (dialog.getDialogPane().getButtonTypes().isEmpty()) {
                        // If we're using custom buttons without ButtonTypes, we need to close manually
                        dialog.setResult(ButtonType.OK);
                        dialog.close();
                    }
                });
            }
            
            // Handle cancel button if using custom layout
            Button cancelButton = (Button) dialog.getDialogPane().lookup("#cancelButton");
            if (cancelButton != null) {
                cancelButton.setOnAction(e -> {
                    dialog.setResult(ButtonType.CANCEL);
                    dialog.close();
                });
            }
            
            dialog.showAndWait();
            
            // Refresh meeting view if it's currently showing
            if (navMeetings.getStyleClass().contains("sidebar-item-active")) {
                handleViewMeetings();
            }
            
        } catch (IOException e) {
            logger.error("Failed to open meeting dialog", e);
            showErrorAlert("Error", "Failed to open meeting dialog: " + e.getMessage());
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
            dialog.getDialogPane().getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());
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
        setActiveNavItem(navDashboard);
        loadWelcomeView();
        updateStatus("Dashboard loaded");
    }
    
    @FXML
    private void handleViewMeetings() {
        logger.info("Navigating to meetings view");
        setActiveNavItem(navMeetings);
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MeetingView.fxml"));
            Node meetingView = loader.load();
            
            MeetingViewController controller = loader.getController();
            controller.setMainController(this);
            
            contentArea.getChildren().clear();
            contentArea.getChildren().add(meetingView);
            
            updateStatus("Meetings loaded");
        } catch (IOException e) {
            logger.error("Failed to load meetings view", e);
            showErrorAlert("Error", "Failed to load meetings view: " + e.getMessage());
        }
    }
    
    @FXML
    private void handleViewMessages() {
        logger.info("Navigating to messages view");
        setActiveNavItem(navMessages);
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
        setActiveNavItem(navChannels);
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
        updateStatus("Message dialog opened");
    }
    
    @FXML
    private void handleAbout() {
        logger.info("Showing about dialog");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About SmartNexus");
        alert.setHeaderText("SmartNexus AI-Powered Collaboration");
        alert.setContentText("Version 1.0.0 Stable\n\nA comprehensive collaboration platform.\n\nDeveloped with Java, JavaFX, and MySQL.");
        
        // Style the alert
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());
        
        alert.showAndWait();
    }
    
    // Utility methods
    
    private void loadWelcomeView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/WelcomeView.fxml"));
            Node welcomeView = loader.load();
            
            WelcomeViewController controller = loader.getController();
            controller.setMainController(this);
            
            contentArea.getChildren().clear();
            contentArea.getChildren().add(welcomeView);
        } catch (IOException e) {
            logger.error("Failed to load welcome view", e);
        }
    }
    
    public void updateStatus(String status) {
        if (statusLabel != null) {
            statusLabel.setText(status);
        }
    }
    
    public void updateConnectionStatus(boolean connected) {
        if (connectionStatusLabel != null) {
            connectionStatusLabel.setText(connected ? "Connecté" : "Déconnecté");
            connectionStatusLabel.setStyle(connected ? "-fx-text-fill: #10b981;" : "-fx-text-fill: #ef4444;");
        }
    }
    
    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.getDialogPane().getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public void showInfoAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getDialogPane().getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
