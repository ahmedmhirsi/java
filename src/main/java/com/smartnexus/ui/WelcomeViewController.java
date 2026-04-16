package com.smartnexus.ui;

import javafx.fxml.FXML;

/**
 * Controller for the welcome view.
 */
public class WelcomeViewController {
    
    private MainController mainController;
    
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    
    @FXML
    private void initialize() {
    }
    
    @FXML
    private void handleNewMeeting() {
        if (mainController != null) {
            mainController.handleNewMeeting();
        }
    }
    
    @FXML
    private void handleViewMeetings() {
    }
    
    @FXML
    private void handleViewMessages() {
    }
    
    @FXML
    private void handleViewChannels() {
    }
}
