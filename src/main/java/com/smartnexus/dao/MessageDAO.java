package com.smartnexus.dao;

import com.smartnexus.entity.Message;

import java.util.List;
import java.util.Optional;

/**
 * Data Access Object interface for Message entities.
 * Provides CRUD operations for the message table.
 */
public interface MessageDAO {
    
    /**
     * Creates a new message in the database.
     * @param message the message to create
     * @return the created message with generated ID
     * @throws DAOException if database operation fails
     */
    Message create(Message message) throws DAOException;
    
    /**
     * Retrieves a message by its ID.
     * @param id the message ID
     * @return Optional containing the message if found, empty otherwise
     * @throws DAOException if database operation fails
     */
    Optional<Message> findById(int id) throws DAOException;
    
    /**
     * Retrieves all messages from the database.
     * @return list of all messages
     * @throws DAOException if database operation fails
     */
    List<Message> findAll() throws DAOException;
    
    /**
     * Updates an existing message.
     * @param message the message to update
     * @return true if update was successful, false otherwise
     * @throws DAOException if database operation fails
     */
    boolean update(Message message) throws DAOException;
    
    /**
     * Deletes a message by its ID.
     * @param id the message ID
     * @return true if deletion was successful, false otherwise
     * @throws DAOException if database operation fails
     */
    boolean delete(int id) throws DAOException;
    
    /**
     * Finds messages by channel ID.
     * @param channelId the channel ID
     * @return list of messages in the specified channel
     * @throws DAOException if database operation fails
     */
    List<Message> findByChannel(int channelId) throws DAOException;
    
    /**
     * Finds messages by author name.
     * @param authorName the author name
     * @return list of messages by the specified author
     * @throws DAOException if database operation fails
     */
    List<Message> findByAuthor(String authorName) throws DAOException;
    
    /**
     * Finds messages by status.
     * @param status the message status
     * @return list of messages with the specified status
     * @throws DAOException if database operation fails
     */
    List<Message> findByStatus(String status) throws DAOException;
    
    /**
     * Finds messages by visibility.
     * @param visibility the visibility level
     * @return list of messages with the specified visibility
     * @throws DAOException if database operation fails
     */
    List<Message> findByVisibility(String visibility) throws DAOException;
    
    /**
     * Finds messages by date range.
     * @param startDate the start date
     * @param endDate the end date
     * @return list of messages within the date range
     * @throws DAOException if database operation fails
     */
    List<Message> findByDateRange(java.time.LocalDateTime startDate, 
                                 java.time.LocalDateTime endDate) throws DAOException;
    
    /**
     * Finds moderated messages.
     * @return list of moderated messages
     * @throws DAOException if database operation fails
     */
    List<Message> findModeratedMessages() throws DAOException;
    
    /**
     * Soft deletes a message by setting deleted_at timestamp.
     * @param id the message ID
     * @return true if soft deletion was successful, false otherwise
     * @throws DAOException if database operation fails
     */
    boolean softDelete(int id) throws DAOException;
}
