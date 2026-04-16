package com.smartnexus.service;

import com.smartnexus.entity.Message;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for Message business operations.
 * Provides high-level business logic for message management.
 */
public interface MessageService {
    
    /**
     * Creates a new message with business validation.
     * @param message the message to create
     * @return the created message with generated ID
     * @throws ServiceException if business rules are violated or operation fails
     */
    Message createMessage(Message message) throws ServiceException;
    
    /**
     * Retrieves a message by its ID.
     * @param id the message ID
     * @return Optional containing the message if found, empty otherwise
     * @throws ServiceException if operation fails
     */
    Optional<Message> getMessageById(int id) throws ServiceException;
    
    /**
     * Retrieves all messages.
     * @return list of all messages
     * @throws ServiceException if operation fails
     */
    List<Message> getAllMessages() throws ServiceException;
    
    /**
     * Updates an existing message with business validation.
     * @param message the message to update
     * @return true if update was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean updateMessage(Message message) throws ServiceException;
    
    /**
     * Deletes a message by its ID with business validation.
     * @param id the message ID
     * @return true if deletion was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean deleteMessage(int id) throws ServiceException;
    
    /**
     * Soft deletes a message by marking it as deleted.
     * @param id the message ID
     * @return true if soft deletion was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean softDeleteMessage(int id) throws ServiceException;
    
    /**
     * Finds messages by channel ID.
     * @param channelId the channel ID
     * @return list of messages in the specified channel
     * @throws ServiceException if operation fails
     */
    List<Message> getMessagesByChannel(int channelId) throws ServiceException;
    
    /**
     * Finds messages by author name.
     * @param authorName the author name
     * @return list of messages by the specified author
     * @throws ServiceException if operation fails
     */
    List<Message> getMessagesByAuthor(String authorName) throws ServiceException;
    
    /**
     * Finds recent messages in a channel.
     * @param channelId the channel ID
     * @param limit maximum number of messages to return
     * @return list of recent messages
     * @throws ServiceException if operation fails
     */
    List<Message> getRecentMessagesByChannel(int channelId, int limit) throws ServiceException;
    
    /**
     * Finds public messages.
     * @return list of public messages
     * @throws ServiceException if operation fails
     */
    List<Message> getPublicMessages() throws ServiceException;
    
    /**
     * Moderates a message.
     * @param id the message ID
     * @return true if moderation was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean moderateMessage(int id) throws ServiceException;
    
    /**
     * Sends a message to a channel.
     * @param channelId the channel ID
     * @param content the message content
     * @param authorName the author name
     * @return the created message
     * @throws ServiceException if business rules are violated or operation fails
     */
    Message sendMessageToChannel(int channelId, String content, String authorName) throws ServiceException;
}
