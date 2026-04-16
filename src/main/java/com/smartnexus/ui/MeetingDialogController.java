package com.smartnexus.ui;

import com.smartnexus.dao.impl.MeetingDAOImpl;
import com.smartnexus.entity.Meeting;
import com.smartnexus.service.MeetingService;
import com.smartnexus.service.impl.MeetingServiceImpl;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Controller for the meeting dialog.
 * Handles input validation and data preparation for creating/editing meetings.
 */
public class MeetingDialogController {
    
    private static final Logger logger = LoggerFactory.getLogger(MeetingDialogController.class);
    
    @FXML
    private TextField titreField;
    @FXML
    private TextArea agendaField;
    @FXML
    private DatePicker datePicker;
    @FXML
    private TextField dureeField;
    @FXML
    private TextField meetLinkField;
    @FXML
    private ComboBox<String> statutCombo;
    
    private MainController mainController;
    private MeetingService meetingService;
    private Meeting existingMeeting; // null if creating new
    
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    
    @FXML
    private void initialize() {
        this.meetingService = new MeetingServiceImpl(new MeetingDAOImpl());
        if (statutCombo != null) {
            statutCombo.getItems().addAll("Planifié", "En cours", "Terminé");
            statutCombo.getSelectionModel().selectFirst();
        }
        logger.info("MeetingDialogController initialized");
    }
    
    /**
     * Fills the dialog with existing meeting data for editing.
     */
    public void setMeeting(Meeting meeting) {
        this.existingMeeting = meeting;
        if (meeting != null) {
            titreField.setText(meeting.getTitre());
            agendaField.setText(meeting.getAgenda());
            datePicker.setValue(meeting.getDateDebut().toLocalDate());
            dureeField.setText(String.valueOf(meeting.getDuree()));
            meetLinkField.setText(meeting.getGoogleMeetLink());
            if (statutCombo != null) {
                statutCombo.getSelectionModel().select(meeting.getStatut());
            }
        }
    }
    
    /**
     * Validates input and saves the meeting.
     * @return true if save was successful
     */
    public boolean saveMeeting() {
        if (!validateInput()) {
            return false;
        }
        
        try {
            Meeting meeting = existingMeeting != null ? existingMeeting : new Meeting();
            meeting.setTitre(titreField.getText());
            meeting.setAgenda(agendaField.getText());
            meeting.setDuree(Integer.parseInt(dureeField.getText()));
            meeting.setGoogleMeetLink(meetLinkField.getText());
            
            // For simplicity, we use the date from picker and current time or a default
            LocalDateTime startDateTime = LocalDateTime.of(datePicker.getValue(), LocalTime.NOON);
            meeting.setDateDebut(startDateTime);
            
            if (existingMeeting == null) {
                meeting.setStatut(statutCombo != null ? statutCombo.getValue() : "Planifié");
                meetingService.createMeeting(meeting);
            } else {
                meeting.setStatut(statutCombo != null ? statutCombo.getValue() : meeting.getStatut());
                meetingService.updateMeeting(meeting);
            }
            
            return true;
        } catch (Exception e) {
            logger.error("Error saving meeting", e);
            showError("Save Error", "Failed to save meeting: " + e.getMessage());
            return false;
        }
    }
    
    private boolean validateInput() {
        String errorMsg = "";
        
        if (titreField.getText() == null || titreField.getText().trim().isEmpty()) {
            errorMsg += "Titre is required.\n";
        }
        if (datePicker.getValue() == null) {
            errorMsg += "Date is required.\n";
        }
        try {
            int duree = Integer.parseInt(dureeField.getText());
            if (duree <= 0) errorMsg += "Duration must be positive.\n";
        } catch (NumberFormatException e) {
            errorMsg += "Duration must be a valid number.\n";
        }
        
        if (errorMsg.isEmpty()) {
            return true;
        } else {
            showError("Invalid Input", errorMsg);
            return false;
        }
    }
    
    private void showError(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
