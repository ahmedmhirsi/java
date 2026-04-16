package com.smartnexus.ui;

import com.smartnexus.dao.impl.ChannelDAOImpl;
import com.smartnexus.entity.Channel;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Controller for the channel dialog.
 * Handles input validation and saving for Channels.
 */
public class ChannelDialogController {
    
    private static final Logger logger = LoggerFactory.getLogger(ChannelDialogController.class);
    
    @FXML
    private TextField nomField;
    @FXML
    private ComboBox<String> typeCombo;
    @FXML
    private TextArea descriptionField;
    
    private MainController mainController;
    private ChannelDAOImpl channelDAO;
    private Channel existingChannel;
    
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    
    @FXML
    private void initialize() {
        this.channelDAO = new ChannelDAOImpl();
        typeCombo.getItems().addAll("Public", "Private", "Voice", "Announcement");
        typeCombo.getSelectionModel().selectFirst();
    }
    
    public void setChannel(Channel channel) {
        this.existingChannel = channel;
        if (channel != null) {
            nomField.setText(channel.getNom());
            typeCombo.getSelectionModel().select(channel.getType());
            descriptionField.setText(channel.getDescription());
        }
    }
    
    public boolean saveChannel() {
        if (!validateInput()) {
            return false;
        }
        
        try {
            Channel channel = existingChannel != null ? existingChannel : new Channel();
            channel.setNom(nomField.getText());
            channel.setType(typeCombo.getValue());
            channel.setDescription(descriptionField.getText());
            
            if (existingChannel == null) {
                channel.setStatut("Active");
                channel.setLocked(false);
                channelDAO.create(channel);
            } else {
                channelDAO.update(channel);
            }
            return true;
        } catch (Exception e) {
            logger.error("Error saving channel", e);
            return false;
        }
    }
    
    private boolean validateInput() {
        if (nomField.getText() == null || nomField.getText().trim().isEmpty()) {
            return false;
        }
        return true;
    }
}
