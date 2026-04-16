package com.smartnexus.service.impl;

import com.smartnexus.dao.DAOException;
import com.smartnexus.dao.MessageDAO;
import com.smartnexus.entity.Message;
import com.smartnexus.service.MessageService;
import com.smartnexus.service.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of MessageService interface.
 * Provides business logic for message management operations.
 */
public class MessageServiceImpl implements MessageService {
    
    private static final Logger logger = LoggerFactory.getLogger(MessageServiceImpl.class);
    private final MessageDAO messageDAO;
    
    public MessageServiceImpl(MessageDAO messageDAO) {
        this.messageDAO = messageDAO;
    }
    
    @Override
    public Message createMessage(Message message) throws ServiceException {
        logger.info("Creating new message from author: {}", message.getAuthorName());
        
        try {
            validateMessageForCreation(message);
            return messageDAO.create(message);
        } catch (DAOException e) {
            logger.error("Error creating message", e);
            throw new ServiceException("Failed to create message", e);
        }
    }
    
    @Override
    public Optional<Message> getMessageById(int id) throws ServiceException {
        logger.debug("Retrieving message by ID: {}", id);
        
        try {
            return messageDAO.findById(id);
        } catch (DAOException e) {
            logger.error("Error retrieving message by ID: {}", id, e);
            throw new ServiceException("Failed to retrieve message", e);
        }
    }
    
    @Override
    public List<Message> getAllMessages() throws ServiceException {
        logger.debug("Retrieving all messages");
        
        try {
            return messageDAO.findAll();
        } catch (DAOException e) {
            logger.error("Error retrieving all messages", e);
            throw new ServiceException("Failed to retrieve messages", e);
        }
    }
    
    @Override
    public boolean updateMessage(Message message) throws ServiceException {
        logger.info("Updating message: {}", message.getIdMessage());
        
        try {
            validateMessageForUpdate(message);
            return messageDAO.update(message);
        } catch (DAOException e) {
            logger.error("Error updating message: {}", message.getIdMessage(), e);
            throw new ServiceException("Failed to update message", e);
        }
    }
    
    @Override
    public boolean deleteMessage(int id) throws ServiceException {
        logger.info("Deleting message: {}", id);
        
        try {
            validateMessageForDeletion(id);
            return messageDAO.delete(id);
        } catch (DAOException e) {
            logger.error("Error deleting message: {}", id, e);
            throw new ServiceException("Failed to delete message", e);
        }
    }
    
    @Override
    public boolean softDeleteMessage(int id) throws ServiceException {
        logger.info("Soft deleting message: {}", id);
        
        try {
            Optional<Message> messageOpt = messageDAO.findById(id);
            if (messageOpt.isEmpty()) {
                throw new ServiceException("Message not found with ID: " + id);
            }
            
            return messageDAO.softDelete(id);
        } catch (DAOException e) {
            logger.error("Error soft deleting message: {}", id, e);
            throw new ServiceException("Failed to soft delete message", e);
        }
    }
    
    @Override
    public List<Message> getMessagesByChannel(int channelId) throws ServiceException {
        logger.debug("Retrieving messages by channel: {}", channelId);
        
        try {
            validateChannelId(channelId);
            return messageDAO.findByChannel(channelId);
        } catch (DAOException e) {
            logger.error("Error retrieving messages by channel: {}", channelId, e);
            throw new ServiceException("Failed to retrieve messages by channel", e);
        }
    }
    
    @Override
    public List<Message> getMessagesByAuthor(String authorName) throws ServiceException {
        logger.debug("Retrieving messages by author: {}", authorName);
        
        try {
            validateAuthorName(authorName);
            return messageDAO.findByAuthor(authorName);
        } catch (DAOException e) {
            logger.error("Error retrieving messages by author: {}", authorName, e);
            throw new ServiceException("Failed to retrieve messages by author", e);
        }
    }
    
    @Override
    public List<Message> getRecentMessagesByChannel(int channelId, int limit) throws ServiceException {
        logger.debug("Retrieving recent messages by channel: {} (limit: {})", channelId, limit);
        
        try {
            validateChannelId(channelId);
            validateLimit(limit);
            
            List<Message> messages = messageDAO.findByChannel(channelId);
            return messages.stream()
                    .filter(msg -> msg.getDeletedAt() == null)
                    .limit(limit)
                    .toList();
        } catch (DAOException e) {
            logger.error("Error retrieving recent messages by channel: {}", channelId, e);
            throw new ServiceException("Failed to retrieve recent messages", e);
        }
    }
    
    @Override
    public List<Message> getPublicMessages() throws ServiceException {
        logger.debug("Retrieving public messages");
        
        try {
            return messageDAO.findByVisibility("public");
        } catch (DAOException e) {
            logger.error("Error retrieving public messages", e);
            throw new ServiceException("Failed to retrieve public messages", e);
        }
    }
    
    @Override
    public boolean moderateMessage(int id) throws ServiceException {
        logger.info("Moderating message: {}", id);
        
        try {
            Optional<Message> messageOpt = messageDAO.findById(id);
            if (messageOpt.isEmpty()) {
                throw new ServiceException("Message not found with ID: " + id);
            }
            
            Message message = messageOpt.get();
            if (message.isModerated()) {
                throw new ServiceException("Message is already moderated");
            }
            
            message.setModerated(true);
            return messageDAO.update(message);
        } catch (DAOException e) {
            logger.error("Error moderating message: {}", id, e);
            throw new ServiceException("Failed to moderate message", e);
        }
    }
    
    @Override
    public Message sendMessageToChannel(int channelId, String content, String authorName) throws ServiceException {
        logger.info("Sending message to channel: {} from author: {}", channelId, authorName);
        
        try {
            validateChannelId(channelId);
            validateContent(content);
            validateAuthorName(authorName);
            
            Message message = new Message();
            message.setContenu(content);
            message.setDateEnvoi(LocalDateTime.now());
            message.setStatut("Visible");
            message.setVisibility("public");
            message.setIdChannel(channelId);
            message.setModerated(false);
            message.setAuthorName(authorName);
            message.setType("user");
            
            return messageDAO.create(message);
        } catch (DAOException e) {
            logger.error("Error sending message to channel: {}", channelId, e);
            throw new ServiceException("Failed to send message", e);
        }
    }
    
    // Validation methods
    
    private void validateMessageForCreation(Message message) throws ServiceException {
        if (message == null) {
            throw new ServiceException("Message cannot be null");
        }
        
        if (message.getContenu() == null || message.getContenu().trim().isEmpty()) {
            throw new ServiceException("Message content is required");
        }
        
        validateContent(message.getContenu());
        
        if (message.getIdChannel() <= 0) {
            throw new ServiceException("Valid channel ID is required");
        }
        
        if (message.getAuthorName() == null || message.getAuthorName().trim().isEmpty()) {
            throw new ServiceException("Author name is required");
        }
        
        validateAuthorName(message.getAuthorName());
        
        if (message.getDateEnvoi() == null) {
            message.setDateEnvoi(LocalDateTime.now());
        }
        
        if (message.getStatut() == null || message.getStatut().trim().isEmpty()) {
            message.setStatut("Visible");
        }
        
        if (message.getVisibility() == null || message.getVisibility().trim().isEmpty()) {
            message.setVisibility("public");
        }
        
        if (message.getType() == null || message.getType().trim().isEmpty()) {
            message.setType("user");
        }
        
        validateStatus(message.getStatut());
        validateVisibility(message.getVisibility());
        validateType(message.getType());
    }
    
    private void validateMessageForUpdate(Message message) throws ServiceException {
        if (message == null) {
            throw new ServiceException("Message cannot be null");
        }
        
        if (message.getIdMessage() <= 0) {
            throw new ServiceException("Valid message ID is required for update");
        }
        
        validateMessageForCreation(message);
    }
    
    private void validateMessageForDeletion(int id) throws ServiceException {
        if (id <= 0) {
            throw new ServiceException("Valid message ID is required for deletion");
        }
        
        try {
            Optional<Message> messageOpt = messageDAO.findById(id);
            if (messageOpt.isEmpty()) {
                throw new ServiceException("Message not found with ID: " + id);
            }
            
            Message message = messageOpt.get();
            if (message.getDeletedAt() != null) {
                throw new ServiceException("Cannot delete a message that is already soft deleted");
            }
        } catch (DAOException e) {
            throw new ServiceException("Error validating message for deletion", e);
        }
    }
    
    private void validateContent(String content) throws ServiceException {
        if (content.length() > 4000) {
            throw new ServiceException("Message content cannot exceed 4000 characters");
        }
    }
    
    private void validateAuthorName(String authorName) throws ServiceException {
        if (authorName.length() > 100) {
            throw new ServiceException("Author name cannot exceed 100 characters");
        }
    }
    
    private void validateChannelId(int channelId) throws ServiceException {
        if (channelId <= 0) {
            throw new ServiceException("Valid channel ID is required");
        }
    }
    
    private void validateLimit(int limit) throws ServiceException {
        if (limit <= 0 || limit > 100) {
            throw new ServiceException("Limit must be between 1 and 100");
        }
    }
    
    private void validateStatus(String status) throws ServiceException {
        List<String> validStatuses = List.of("Visible", "Hidden", "Deleted");
        if (!validStatuses.contains(status)) {
            throw new ServiceException("Invalid status: " + status + ". Valid statuses are: " + validStatuses);
        }
    }
    
    private void validateVisibility(String visibility) throws ServiceException {
        List<String> validVisibilities = List.of("public", "private", "team");
        if (!validVisibilities.contains(visibility)) {
            throw new ServiceException("Invalid visibility: " + visibility + ". Valid visibilities are: " + validVisibilities);
        }
    }
    
    private void validateType(String type) throws ServiceException {
        List<String> validTypes = List.of("user", "system", "bot");
        if (!validTypes.contains(type)) {
            throw new ServiceException("Invalid type: " + type + ". Valid types are: " + validTypes);
        }
    }
}
