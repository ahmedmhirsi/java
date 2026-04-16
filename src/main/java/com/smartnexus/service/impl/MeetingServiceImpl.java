package com.smartnexus.service.impl;

import com.smartnexus.dao.DAOException;
import com.smartnexus.dao.MeetingDAO;
import com.smartnexus.entity.Meeting;
import com.smartnexus.service.MeetingService;
import com.smartnexus.service.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of MeetingService interface.
 * Provides business logic for meeting management operations.
 */
public class MeetingServiceImpl implements MeetingService {
    
    private static final Logger logger = LoggerFactory.getLogger(MeetingServiceImpl.class);
    private final MeetingDAO meetingDAO;
    
    public MeetingServiceImpl(MeetingDAO meetingDAO) {
        this.meetingDAO = meetingDAO;
    }
    
    @Override
    public Meeting createMeeting(Meeting meeting) throws ServiceException {
        logger.info("Creating new meeting: {}", meeting.getTitre());
        
        try {
            validateMeetingForCreation(meeting);
            return meetingDAO.create(meeting);
        } catch (DAOException e) {
            logger.error("Error creating meeting: {}", meeting.getTitre(), e);
            throw new ServiceException("Failed to create meeting", e);
        }
    }
    
    @Override
    public Optional<Meeting> getMeetingById(int id) throws ServiceException {
        logger.debug("Retrieving meeting by ID: {}", id);
        
        try {
            return meetingDAO.findById(id);
        } catch (DAOException e) {
            logger.error("Error retrieving meeting by ID: {}", id, e);
            throw new ServiceException("Failed to retrieve meeting", e);
        }
    }
    
    @Override
    public List<Meeting> getAllMeetings() throws ServiceException {
        logger.debug("Retrieving all meetings");
        
        try {
            return meetingDAO.findAll();
        } catch (DAOException e) {
            logger.error("Error retrieving all meetings", e);
            throw new ServiceException("Failed to retrieve meetings", e);
        }
    }
    
    @Override
    public boolean updateMeeting(Meeting meeting) throws ServiceException {
        logger.info("Updating meeting: {}", meeting.getIdMeeting());
        
        try {
            validateMeetingForUpdate(meeting);
            return meetingDAO.update(meeting);
        } catch (DAOException e) {
            logger.error("Error updating meeting: {}", meeting.getIdMeeting(), e);
            throw new ServiceException("Failed to update meeting", e);
        }
    }
    
    @Override
    public boolean deleteMeeting(int id) throws ServiceException {
        logger.info("Deleting meeting: {}", id);
        
        try {
            validateMeetingForDeletion(id);
            return meetingDAO.delete(id);
        } catch (DAOException e) {
            logger.error("Error deleting meeting: {}", id, e);
            throw new ServiceException("Failed to delete meeting", e);
        }
    }
    
    @Override
    public List<Meeting> getMeetingsByStatus(String status) throws ServiceException {
        logger.debug("Retrieving meetings by status: {}", status);
        
        try {
            validateStatus(status);
            return meetingDAO.findByStatus(status);
        } catch (DAOException e) {
            logger.error("Error retrieving meetings by status: {}", status, e);
            throw new ServiceException("Failed to retrieve meetings by status", e);
        }
    }
    
    @Override
    public List<Meeting> getUpcomingMeetings() throws ServiceException {
        logger.debug("Retrieving upcoming meetings");
        
        try {
            LocalDateTime now = LocalDateTime.now();
            return meetingDAO.findByDateRange(now, now.plusMonths(1));
        } catch (DAOException e) {
            logger.error("Error retrieving upcoming meetings", e);
            throw new ServiceException("Failed to retrieve upcoming meetings", e);
        }
    }
    
    @Override
    public List<Meeting> getPastMeetings() throws ServiceException {
        logger.debug("Retrieving past meetings");
        
        try {
            LocalDateTime now = LocalDateTime.now();
            return meetingDAO.findByDateRange(now.minusYears(1), now);
        } catch (DAOException e) {
            logger.error("Error retrieving past meetings", e);
            throw new ServiceException("Failed to retrieve past meetings", e);
        }
    }
    
    @Override
    public List<Meeting> getMeetingsInDateRange(LocalDateTime startDate, LocalDateTime endDate) throws ServiceException {
        logger.debug("Retrieving meetings between {} and {}", startDate, endDate);
        
        try {
            validateDateRange(startDate, endDate);
            return meetingDAO.findByDateRange(startDate, endDate);
        } catch (DAOException e) {
            logger.error("Error retrieving meetings in date range", e);
            throw new ServiceException("Failed to retrieve meetings in date range", e);
        }
    }
    
    @Override
    public boolean cancelMeeting(int id) throws ServiceException {
        logger.info("Cancelling meeting: {}", id);
        
        try {
            Optional<Meeting> meetingOpt = meetingDAO.findById(id);
            if (meetingOpt.isEmpty()) {
                throw new ServiceException("Meeting not found with ID: " + id);
            }
            
            Meeting meeting = meetingOpt.get();
            if ("Annulé".equals(meeting.getStatut()) || "Terminé".equals(meeting.getStatut())) {
                throw new ServiceException("Cannot cancel meeting that is already " + meeting.getStatut());
            }
            
            meeting.setStatut("Annulé");
            return meetingDAO.update(meeting);
        } catch (DAOException e) {
            logger.error("Error cancelling meeting: {}", id, e);
            throw new ServiceException("Failed to cancel meeting", e);
        }
    }
    
    @Override
    public boolean rescheduleMeeting(int id, LocalDateTime newDateTime) throws ServiceException {
        logger.info("Rescheduling meeting: {} to {}", id, newDateTime);
        
        try {
            Optional<Meeting> meetingOpt = meetingDAO.findById(id);
            if (meetingOpt.isEmpty()) {
                throw new ServiceException("Meeting not found with ID: " + id);
            }
            
            Meeting meeting = meetingOpt.get();
            if ("Terminé".equals(meeting.getStatut()) || "Annulé".equals(meeting.getStatut())) {
                throw new ServiceException("Cannot reschedule meeting that is " + meeting.getStatut());
            }
            
            validateDateTime(newDateTime);
            meeting.setDateDebut(newDateTime);
            meeting.setStatut("Planifié");
            
            return meetingDAO.update(meeting);
        } catch (DAOException e) {
            logger.error("Error rescheduling meeting: {}", id, e);
            throw new ServiceException("Failed to reschedule meeting", e);
        }
    }
    
    // Validation methods
    
    private void validateMeetingForCreation(Meeting meeting) throws ServiceException {
        if (meeting == null) {
            throw new ServiceException("Meeting cannot be null");
        }
        
        if (meeting.getTitre() == null || meeting.getTitre().trim().isEmpty()) {
            throw new ServiceException("Meeting title is required");
        }
        
        if (meeting.getDateDebut() == null) {
            throw new ServiceException("Meeting start date is required");
        }
        
        validateDateTime(meeting.getDateDebut());
        
        if (meeting.getDuree() <= 0) {
            throw new ServiceException("Meeting duration must be positive");
        }
        
        if (meeting.getStatut() == null || meeting.getStatut().trim().isEmpty()) {
            meeting.setStatut("Planifié");
        }
        
        validateStatus(meeting.getStatut());
    }
    
    private void validateMeetingForUpdate(Meeting meeting) throws ServiceException {
        if (meeting == null) {
            throw new ServiceException("Meeting cannot be null");
        }
        
        if (meeting.getIdMeeting() <= 0) {
            throw new ServiceException("Valid meeting ID is required for update");
        }
        
        validateMeetingForCreation(meeting);
    }
    
    private void validateMeetingForDeletion(int id) throws ServiceException {
        if (id <= 0) {
            throw new ServiceException("Valid meeting ID is required for deletion");
        }
        
        try {
            Optional<Meeting> meetingOpt = meetingDAO.findById(id);
            if (meetingOpt.isEmpty()) {
                throw new ServiceException("Meeting not found with ID: " + id);
            }
            
            Meeting meeting = meetingOpt.get();
            if ("En cours".equals(meeting.getStatut())) {
                throw new ServiceException("Cannot delete a meeting that is currently in progress");
            }
        } catch (DAOException e) {
            throw new ServiceException("Error validating meeting for deletion", e);
        }
    }
    
    private void validateStatus(String status) throws ServiceException {
        if (status == null || status.trim().isEmpty()) {
            throw new ServiceException("Status cannot be null or empty");
        }
        
        List<String> validStatuses = List.of("Planifié", "En cours", "Terminé", "Annulé");
        if (!validStatuses.contains(status)) {
            throw new ServiceException("Invalid status: " + status + ". Valid statuses are: " + validStatuses);
        }
    }
    
    private void validateDateTime(LocalDateTime dateTime) throws ServiceException {
        if (dateTime.isBefore(LocalDateTime.now().minusMinutes(5))) {
            throw new ServiceException("Meeting cannot be scheduled in the past");
        }
    }
    
    private void validateDateRange(LocalDateTime startDate, LocalDateTime endDate) throws ServiceException {
        if (startDate == null || endDate == null) {
            throw new ServiceException("Start date and end date are required");
        }
        
        if (startDate.isAfter(endDate)) {
            throw new ServiceException("Start date must be before end date");
        }
        
        if (startDate.isAfter(LocalDateTime.now().plusYears(1))) {
            throw new ServiceException("Date range cannot exceed 1 year in the future");
        }
    }
}
