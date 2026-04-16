package com.smartnexus.dao;

import com.smartnexus.entity.Meeting;

import java.util.List;
import java.util.Optional;

/**
 * Data Access Object interface for Meeting entities.
 * Provides CRUD operations for the meeting table.
 */
public interface MeetingDAO {
    
    /**
     * Creates a new meeting in the database.
     * @param meeting the meeting to create
     * @return the created meeting with generated ID
     * @throws DAOException if database operation fails
     */
    Meeting create(Meeting meeting) throws DAOException;
    
    /**
     * Retrieves a meeting by its ID.
     * @param id the meeting ID
     * @return Optional containing the meeting if found, empty otherwise
     * @throws DAOException if database operation fails
     */
    Optional<Meeting> findById(int id) throws DAOException;
    
    /**
     * Retrieves all meetings from the database.
     * @return list of all meetings
     * @throws DAOException if database operation fails
     */
    List<Meeting> findAll() throws DAOException;
    
    /**
     * Updates an existing meeting.
     * @param meeting the meeting to update
     * @return true if update was successful, false otherwise
     * @throws DAOException if database operation fails
     */
    boolean update(Meeting meeting) throws DAOException;
    
    /**
     * Deletes a meeting by its ID.
     * @param id the meeting ID
     * @return true if deletion was successful, false otherwise
     * @throws DAOException if database operation fails
     */
    boolean delete(int id) throws DAOException;
    
    /**
     * Finds meetings by status.
     * @param status the meeting status
     * @return list of meetings with the specified status
     * @throws DAOException if database operation fails
     */
    List<Meeting> findByStatus(String status) throws DAOException;
    
    /**
     * Finds meetings by date range.
     * @param startDate the start date
     * @param endDate the end date
     * @return list of meetings within the date range
     * @throws DAOException if database operation fails
     */
    List<Meeting> findByDateRange(java.time.LocalDateTime startDate, 
                                 java.time.LocalDateTime endDate) throws DAOException;
    
    /**
     * Finds meetings by vocal channel ID.
     * @param channelId the vocal channel ID
     * @return list of meetings associated with the vocal channel
     * @throws DAOException if database operation fails
     */
    List<Meeting> findByVocalChannel(int channelId) throws DAOException;
    
    /**
     * Finds meetings by message channel ID.
     * @param channelId the message channel ID
     * @return list of meetings associated with the message channel
     * @throws DAOException if database operation fails
     */
    List<Meeting> findByMessageChannel(int channelId) throws DAOException;
}
