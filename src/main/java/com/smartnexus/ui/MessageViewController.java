package com.smartnexus.ui;

import com.smartnexus.dao.impl.MessageDAOImpl;
import com.smartnexus.entity.Message;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Controller for the messages view.
 * Handles display and sending of messages.
 */
public class MessageViewController {
    
    private static final Logger logger = LoggerFactory.getLogger(MessageViewController.class);
    
    @FXML
    private ListView<Message> messageListView;
    @FXML
    private TextField messageInput;
    
    private MessageDAOImpl messageDAO;
    private final ObservableList<Message> messageList = FXCollections.observableArrayList();
    
    @FXML
    private void initialize() {
        logger.info("Initializing MessageViewController");
        this.messageDAO = new MessageDAOImpl();
        
        setupListView();
        refreshMessages();
    }
    
    private void setupListView() {
        messageListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Message item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(String.format("[%s] %s: %s", 
                        item.getDateEnvoi().toString().replace("T", " "),
                        item.getAuthorName() != null ? item.getAuthorName() : "Inconnu",
                        item.getContenu()));
                    setStyle("-fx-text-fill: white; -fx-padding: 5;");
                }
            }
        });
    }
    
    @FXML
    public void refreshMessages() {
        try {
            List<Message> messages = messageDAO.findAll();
            messageList.setAll(messages);
            messageListView.setItems(messageList);
        } catch (Exception e) {
            logger.error("Failed to refresh messages", e);
        }
    }
    
    @FXML
    private void handleSendMessage() {
        String content = messageInput.getText();
        if (content == null || content.trim().isEmpty()) return;
        
        try {
            Message message = new Message();
            message.setContenu(content);
            message.setDateEnvoi(LocalDateTime.now());
            message.setAuthorName("Ines"); // Default user
            message.setStatut("Sent");
            message.setVisibility("Public");
            message.setIdChannel(1); // Default channel
            
            messageDAO.create(message);
            messageInput.clear();
            refreshMessages();
        } catch (Exception e) {
            logger.error("Failed to send message", e);
        }
    }
    
    @FXML
    private void handleDeleteSelected() {
        Message selected = messageListView.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        
        try {
            messageDAO.delete(selected.getIdMessage());
            refreshMessages();
        } catch (Exception e) {
            logger.error("Failed to delete message", e);
        }
    }
}
