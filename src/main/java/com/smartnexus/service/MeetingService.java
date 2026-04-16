package com.smartnexus.service;

import com.smartnexus.entity.Meeting;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for Meeting business operations.
 * Provides high-level business logic for meeting management.
 */
public interface MeetingService {
    
    /**
     * Creates a new meeting with business validation.
     * @param meeting the meeting to create
     * @return the created meeting with generated ID
     * @throws ServiceException if business rules are violated or operation fails
     */
    Meeting createMeeting(Meeting meeting) throws ServiceException;
    
    /**
     * Retrieves a meeting by its ID.
     * @param id the meeting ID
     * @return Optional containing the meeting if found, empty otherwise
     * @throws ServiceException if operation fails
     */
    Optional<Meeting> getMeetingById(int id) throws ServiceException;
    
    /**
     * Retrieves all meetings.
     * @return list of all meetings
     * @throws ServiceException if operation fails
     */
    List<Meeting> getAllMeetings() throws ServiceException;
    
    /**
     * Updates an existing meeting with business validation.
     * @param meeting the meeting to update
     * @return true if update was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean updateMeeting(Meeting meeting) throws ServiceException;
    
    /**
     * Deletes a meeting by its ID with business validation.
     * @param id the meeting ID
     * @return true if deletion was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean deleteMeeting(int id) throws ServiceException;
    
    /**
     * Finds meetings by status.
     * @param status the meeting status
     * @return list of meetings with the specified status
     * @throws ServiceException if operation fails
     */
    List<Meeting> getMeetingsByStatus(String status) throws ServiceException;
    
    /**
     * Finds upcoming meetings.
     * @return list of upcoming meetings
     * @throws ServiceException if operation fails
     */
    List<Meeting> getUpcomingMeetings() throws ServiceException;
    
    /**
     * Finds past meetings.
     * @return list of past meetings
     * @throws ServiceException if operation fails
     */
    List<Meeting> getPastMeetings() throws ServiceException;
    
    /**
     * Finds meetings in a date range.
     * @param startDate the start date
     * @param endDate the end date
     * @return list of meetings within the date range
     * @throws ServiceException if operation fails
     */
    List<Meeting> getMeetingsInDateRange(java.time.LocalDateTime startDate, 
                                        java.time.LocalDateTime endDate) throws ServiceException;
    
    /**
     * Cancels a meeting.
     * @param id the meeting ID
     * @return true if cancellation was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean cancelMeeting(int id) throws ServiceException;
    
    /**
     * Reschedules a meeting to a new date/time.
     * @param id the meeting ID
     * @param newDateTime the new date and time
     * @return true if rescheduling was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean rescheduleMeeting(int id, java.time.LocalDateTime newDateTime) throws ServiceException;
}
