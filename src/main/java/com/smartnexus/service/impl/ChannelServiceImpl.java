package com.smartnexus.service.impl;

import com.smartnexus.dao.DAOException;
import com.smartnexus.dao.ChannelDAO;
import com.smartnexus.entity.Channel;
import com.smartnexus.service.ChannelService;
import com.smartnexus.service.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of ChannelService interface.
 * Provides business logic for channel management operations.
 */
public class ChannelServiceImpl implements ChannelService {
    
    private static final Logger logger = LoggerFactory.getLogger(ChannelServiceImpl.class);
    private final ChannelDAO channelDAO;
    
    public ChannelServiceImpl(ChannelDAO channelDAO) {
        this.channelDAO = channelDAO;
    }
    
    @Override
    public Channel createChannel(Channel channel) throws ServiceException {
        logger.info("Creating new channel: {}", channel.getNom());
        
        try {
            validateChannelForCreation(channel);
            return channelDAO.create(channel);
        } catch (DAOException e) {
            logger.error("Error creating channel: {}", channel.getNom(), e);
            throw new ServiceException("Failed to create channel", e);
        }
    }
    
    @Override
    public Optional<Channel> getChannelById(int id) throws ServiceException {
        logger.debug("Retrieving channel by ID: {}", id);
        
        try {
            return channelDAO.findById(id);
        } catch (DAOException e) {
            logger.error("Error retrieving channel by ID: {}", id, e);
            throw new ServiceException("Failed to retrieve channel", e);
        }
    }
    
    @Override
    public List<Channel> getAllChannels() throws ServiceException {
        logger.debug("Retrieving all channels");
        
        try {
            return channelDAO.findAll();
        } catch (DAOException e) {
            logger.error("Error retrieving all channels", e);
            throw new ServiceException("Failed to retrieve channels", e);
        }
    }
    
    @Override
    public boolean updateChannel(Channel channel) throws ServiceException {
        logger.info("Updating channel: {}", channel.getIdChannel());
        
        try {
            validateChannelForUpdate(channel);
            return channelDAO.update(channel);
        } catch (DAOException e) {
            logger.error("Error updating channel: {}", channel.getIdChannel(), e);
            throw new ServiceException("Failed to update channel", e);
        }
    }
    
    @Override
    public boolean deleteChannel(int id) throws ServiceException {
        logger.info("Deleting channel: {}", id);
        
        try {
            validateChannelForDeletion(id);
            return channelDAO.delete(id);
        } catch (DAOException e) {
            logger.error("Error deleting channel: {}", id, e);
            throw new ServiceException("Failed to delete channel", e);
        }
    }
    
    @Override
    public List<Channel> getChannelsByType(String type) throws ServiceException {
        logger.debug("Retrieving channels by type: {}", type);
        
        try {
            validateType(type);
            return channelDAO.findByType(type);
        } catch (DAOException e) {
            logger.error("Error retrieving channels by type: {}", type, e);
            throw new ServiceException("Failed to retrieve channels by type", e);
        }
    }
    
    @Override
    public List<Channel> getActiveChannels() throws ServiceException {
        logger.debug("Retrieving active channels");
        
        try {
            return channelDAO.findByStatus("Actif");
        } catch (DAOException e) {
            logger.error("Error retrieving active channels", e);
            throw new ServiceException("Failed to retrieve active channels", e);
        }
    }
    
    @Override
    public List<Channel> findChannelsByName(String name) throws ServiceException {
        logger.debug("Finding channels by name: {}", name);
        
        try {
            if (name == null || name.trim().isEmpty()) {
                throw new ServiceException("Channel name for search cannot be null or empty");
            }
            return channelDAO.findByName(name);
        } catch (DAOException e) {
            logger.error("Error finding channels by name: {}", name, e);
            throw new ServiceException("Failed to find channels by name", e);
        }
    }
    
    @Override
    public boolean lockChannel(int id) throws ServiceException {
        logger.info("Locking channel: {}", id);
        
        try {
            validateChannelForLocking(id);
            return channelDAO.updateLockStatus(id, true);
        } catch (DAOException e) {
            logger.error("Error locking channel: {}", id, e);
            throw new ServiceException("Failed to lock channel", e);
        }
    }
    
    @Override
    public boolean unlockChannel(int id) throws ServiceException {
        logger.info("Unlocking channel: {}", id);
        
        try {
            Optional<Channel> channelOpt = channelDAO.findById(id);
            if (channelOpt.isEmpty()) {
                throw new ServiceException("Channel not found with ID: " + id);
            }
            return channelDAO.updateLockStatus(id, false);
        } catch (DAOException e) {
            logger.error("Error unlocking channel: {}", id, e);
            throw new ServiceException("Failed to unlock channel", e);
        }
    }
    
    @Override
    public Channel createMessageChannelForMeeting(String meetingTitle) throws ServiceException {
        logger.info("Creating message channel for meeting: {}", meetingTitle);
        
        try {
            validateMeetingTitle(meetingTitle);
            
            Channel channel = new Channel();
            channel.setNom(meetingTitle + " - Messages");
            channel.setType("Message");
            channel.setDescription("Canal de messages pour le meeting: " + meetingTitle);
            channel.setStatut("Actif");
            channel.setMaxParticipants(100);
            channel.setLocked(false);
            
            return channelDAO.create(channel);
        } catch (DAOException e) {
            logger.error("Error creating message channel for meeting: {}", meetingTitle, e);
            throw new ServiceException("Failed to create message channel for meeting", e);
        }
    }
    
    @Override
    public Channel createVocalChannelForMeeting(String meetingTitle) throws ServiceException {
        logger.info("Creating vocal channel for meeting: {}", meetingTitle);
        
        try {
            validateMeetingTitle(meetingTitle);
            
            Channel channel = new Channel();
            channel.setNom(meetingTitle + " - Vocal");
            channel.setType("Vocal");
            channel.setDescription("Canal vocal pour le meeting: " + meetingTitle);
            channel.setStatut("Actif");
            channel.setMaxParticipants(50);
            channel.setLocked(false);
            
            return channelDAO.create(channel);
        } catch (DAOException e) {
            logger.error("Error creating vocal channel for meeting: {}", meetingTitle, e);
            throw new ServiceException("Failed to create vocal channel for meeting", e);
        }
    }
    
    @Override
    public List<Channel> getAvailableChannels() throws ServiceException {
        logger.debug("Retrieving available channels");
        
        try {
            return channelDAO.findChannelsWithCapacity();
        } catch (DAOException e) {
            logger.error("Error retrieving available channels", e);
            throw new ServiceException("Failed to retrieve available channels", e);
        }
    }
    
    // Validation methods
    
    private void validateChannelForCreation(Channel channel) throws ServiceException {
        if (channel == null) {
            throw new ServiceException("Channel cannot be null");
        }
        
        if (channel.getNom() == null || channel.getNom().trim().isEmpty()) {
            throw new ServiceException("Channel name is required");
        }
        
        validateChannelName(channel.getNom());
        
        if (channel.getType() == null || channel.getType().trim().isEmpty()) {
            throw new ServiceException("Channel type is required");
        }
        
        validateType(channel.getType());
        
        if (channel.getStatut() == null || channel.getStatut().trim().isEmpty()) {
            channel.setStatut("Actif");
        }
        
        validateStatus(channel.getStatut());
        
        if (channel.getMaxParticipants() != null && channel.getMaxParticipants() <= 0) {
            throw new ServiceException("Max participants must be positive if specified");
        }
    }
    
    private void validateChannelForUpdate(Channel channel) throws ServiceException {
        if (channel == null) {
            throw new ServiceException("Channel cannot be null");
        }
        
        if (channel.getIdChannel() <= 0) {
            throw new ServiceException("Valid channel ID is required for update");
        }
        
        validateChannelForCreation(channel);
    }
    
    private void validateChannelForDeletion(int id) throws ServiceException {
        if (id <= 0) {
            throw new ServiceException("Valid channel ID is required for deletion");
        }
        
        try {
            Optional<Channel> channelOpt = channelDAO.findById(id);
            if (channelOpt.isEmpty()) {
                throw new ServiceException("Channel not found with ID: " + id);
            }
            
            Channel channel = channelOpt.get();
            if (!channel.isLocked()) {
                throw new ServiceException("Cannot delete an unlocked channel. Lock it first.");
            }
        } catch (DAOException e) {
            throw new ServiceException("Error validating channel for deletion", e);
        }
    }
    
    private void validateChannelForLocking(int id) throws ServiceException {
        if (id <= 0) {
            throw new ServiceException("Valid channel ID is required for locking");
        }
        
        try {
            Optional<Channel> channelOpt = channelDAO.findById(id);
            if (channelOpt.isEmpty()) {
                throw new ServiceException("Channel not found with ID: " + id);
            }
            
            Channel channel = channelOpt.get();
            if (channel.isLocked()) {
                throw new ServiceException("Channel is already locked");
            }
        } catch (DAOException e) {
            throw new ServiceException("Error validating channel for locking", e);
        }
    }
    
    private void validateChannelName(String name) throws ServiceException {
        if (name.length() > 100) {
            throw new ServiceException("Channel name cannot exceed 100 characters");
        }
        
        try {
            List<Channel> existingChannels = channelDAO.findByName(name);
            if (!existingChannels.isEmpty()) {
                throw new ServiceException("Channel with name '" + name + "' already exists");
            }
        } catch (DAOException e) {
            throw new ServiceException("Error checking channel name uniqueness", e);
        }
    }
    
    private void validateType(String type) throws ServiceException {
        List<String> validTypes = List.of("Message", "Vocal");
        if (!validTypes.contains(type)) {
            throw new ServiceException("Invalid type: " + type + ". Valid types are: " + validTypes);
        }
    }
    
    private void validateStatus(String status) throws ServiceException {
        List<String> validStatuses = List.of("Actif", "Inactif", "Suspendu");
        if (!validStatuses.contains(status)) {
            throw new ServiceException("Invalid status: " + status + ". Valid statuses are: " + validStatuses);
        }
    }
    
    private void validateMeetingTitle(String meetingTitle) throws ServiceException {
        if (meetingTitle == null || meetingTitle.trim().isEmpty()) {
            throw new ServiceException("Meeting title is required");
        }
        
        if (meetingTitle.length() > 150) {
            throw new ServiceException("Meeting title cannot exceed 150 characters");
        }
    }
}
