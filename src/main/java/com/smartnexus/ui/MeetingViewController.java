package com.smartnexus.ui;

import com.smartnexus.dao.impl.MeetingDAOImpl;
import com.smartnexus.entity.Meeting;
import com.smartnexus.service.MeetingService;
import com.smartnexus.service.impl.MeetingServiceImpl;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;

/**
 * Controller for the meetings view.
 * Handles display and CRUD operations for Meetings.
 */
public class MeetingViewController {
    
    private static final Logger logger = LoggerFactory.getLogger(MeetingViewController.class);
    
    @FXML
    private TableView<Meeting> meetingTable;
    @FXML
    private TableColumn<Meeting, Integer> colId;
    @FXML
    private TableColumn<Meeting, String> colTitle;
    @FXML
    private TableColumn<Meeting, LocalDateTime> colDate;
    @FXML
    private TableColumn<Meeting, Integer> colDuration;
    @FXML
    private TableColumn<Meeting, String> colStatus;
    
    private MeetingService meetingService;
    private final ObservableList<Meeting> meetingList = FXCollections.observableArrayList();
    
    /**
     * Initializes the controller.
     * Sets up the table columns and loads data.
     */
    @FXML
    private void initialize() {
        logger.info("Initializing MeetingViewController");
        
        // Manual instantiation of service layer (as no DI is present)
        this.meetingService = new MeetingServiceImpl(new MeetingDAOImpl());
        
        setupTableColumns();
        refreshMeetings();
    }
    
    private void setupTableColumns() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idMeeting"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateDebut"));
        colDuration.setCellValueFactory(new PropertyValueFactory<>("duree"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("statut"));
        
        // Custom cell factory for date formatting if needed
        colDate.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(LocalDateTime item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.toString().replace("T", " "));
                }
            }
        });
    }
    
    /**
     * Refreshes the table with latest data from database.
     */
    @FXML
    public void refreshMeetings() {
        try {
            List<Meeting> meetings = meetingService.getAllMeetings();
            meetingList.setAll(meetings);
            meetingTable.setItems(meetingList);
            logger.debug("Loaded {} meetings from service", meetings.size());
        } catch (Exception e) {
            logger.error("Failed to refresh meetings", e);
            showAlert("Error", "Could not load meetings from database: " + e.getMessage());
        }
    }
    
    @FXML
    private void handleNewMeeting() {
        logger.info("Triggering new meeting request");
        if (mainController != null) {
            mainController.handleNewMeeting();
            refreshMeetings();
        }
    }
    
    @FXML
    private void handleEditMeeting() {
        Meeting selected = meetingTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("No Selection", "Please select a meeting to edit.");
            return;
        }
        logger.info("Editing meeting: {}", selected.getIdMeeting());
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MeetingDialog.fxml"));
            DialogPane dialogPane = loader.load();
            
            MeetingDialogController controller = loader.getController();
            controller.setMeeting(selected);
            
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);
            dialog.setTitle("Modifier Meeting");
            dialog.getDialogPane().getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());
            
            Button saveButton = (Button) dialog.getDialogPane().lookupButton(dialog.getDialogPane().getButtonTypes().get(0));
            if (saveButton != null) {
                saveButton.addEventFilter(ActionEvent.ACTION, event -> {
                    if (!controller.saveMeeting()) {
                        event.consume();
                    }
                });
            }
            
            dialog.showAndWait();
            refreshMeetings();
            
        } catch (IOException e) {
            logger.error("Failed to open edit dialog", e);
            showAlert("Error", "Failed to open edit dialog: " + e.getMessage());
        }
    }
    
    private MainController mainController;
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    
    @FXML
    private void handleDeleteMeeting() {
        Meeting selected = meetingTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("No Selection", "Please select a meeting to delete.");
            return;
        }
        
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Deletion");
        confirm.setHeaderText("Delete Meeting");
        confirm.setContentText("Are you sure you want to delete this meeting?");
        
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                boolean deleted = meetingService.deleteMeeting(selected.getIdMeeting());
                if (deleted) {
                    refreshMeetings();
                }
            } catch (Exception e) {
                logger.error("Failed to delete meeting", e);
                showAlert("Error", "Could not delete meeting: " + e.getMessage());
            }
        }
    }
    
    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
