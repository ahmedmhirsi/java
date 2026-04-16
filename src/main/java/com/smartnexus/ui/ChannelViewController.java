package com.smartnexus.ui;

import com.smartnexus.dao.impl.ChannelDAOImpl;
import com.smartnexus.entity.Channel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

/**
 * Controller for the channels view.
 * Handles display and CRUD operations for Channels.
 */
public class ChannelViewController {
    
    private static final Logger logger = LoggerFactory.getLogger(ChannelViewController.class);
    
    @FXML
    private TableView<Channel> channelTable;
    @FXML
    private TableColumn<Channel, Integer> colId;
    @FXML
    private TableColumn<Channel, String> colNom;
    @FXML
    private TableColumn<Channel, String> colType;
    @FXML
    private TableColumn<Channel, String> colStatus;
    @FXML
    private TableColumn<Channel, String> colDescription;
    
    private ChannelDAOImpl channelDAO; // Directly using DAO if no Service is needed or exists
    private final ObservableList<Channel> channelList = FXCollections.observableArrayList();
    
    private MainController mainController;
    
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    
    @FXML
    private void initialize() {
        logger.info("Initializing ChannelViewController");
        this.channelDAO = new ChannelDAOImpl();
        
        colId.setCellValueFactory(new PropertyValueFactory<>("idChannel"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("statut"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        
        refreshChannels();
    }
    
    @FXML
    public void refreshChannels() {
        try {
            List<Channel> channels = channelDAO.findAll();
            channelList.setAll(channels);
            channelTable.setItems(channelList);
        } catch (Exception e) {
            logger.error("Failed to refresh channels", e);
        }
    }
    
    @FXML
    private void handleNewChannel() {
        if (mainController != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ChannelDialog.fxml"));
                DialogPane dialogPane = loader.load();
                
                ChannelDialogController controller = loader.getController();
                controller.setMainController(mainController);
                
                Dialog<ButtonType> dialog = new Dialog<>();
                dialog.setDialogPane(dialogPane);
                dialog.setTitle("Nouveau Channel");
                dialog.getDialogPane().getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());
                
                Button saveButton = (Button) dialog.getDialogPane().lookupButton(dialog.getDialogPane().getButtonTypes().get(0));
                if (saveButton != null) {
                    saveButton.addEventFilter(javafx.event.ActionEvent.ACTION, event -> {
                        if (!controller.saveChannel()) {
                            event.consume();
                        }
                    });
                }
                
                dialog.showAndWait();
                refreshChannels();
            } catch (Exception e) {
                logger.error("Failed to open channel dialog", e);
            }
        }
    }
    
    @FXML
    private void handleEditChannel() {
        Channel selected = channelTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ChannelDialog.fxml"));
            DialogPane dialogPane = loader.load();
            
            ChannelDialogController controller = loader.getController();
            controller.setChannel(selected);
            controller.setMainController(mainController);
            
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);
            dialog.setTitle("Modifier Channel");
            dialog.getDialogPane().getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());
            
            Button saveButton = (Button) dialog.getDialogPane().lookupButton(dialog.getDialogPane().getButtonTypes().get(0));
            if (saveButton != null) {
                saveButton.addEventFilter(javafx.event.ActionEvent.ACTION, event -> {
                    if (!controller.saveChannel()) {
                        event.consume();
                    }
                });
            }
            
            dialog.showAndWait();
            refreshChannels();
        } catch (Exception e) {
            logger.error("Failed to open edit channel dialog", e);
        }
    }
    
    @FXML
    private void handleDeleteChannel() {
        Channel selected = channelTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Deletion");
        confirm.setHeaderText("Delete Channel");
        confirm.setContentText("Are you sure you want to delete this channel?");
        
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                channelDAO.delete(selected.getIdChannel());
                refreshChannels();
            } catch (Exception e) {
                logger.error("Failed to delete channel", e);
            }
        }
    }
}
