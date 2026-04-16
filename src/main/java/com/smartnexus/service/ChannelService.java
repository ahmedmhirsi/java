package com.smartnexus.service;

import com.smartnexus.entity.Channel;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for Channel business operations.
 * Provides high-level business logic for channel management.
 */
public interface ChannelService {
    
    /**
     * Creates a new channel with business validation.
     * @param channel the channel to create
     * @return the created channel with generated ID
     * @throws ServiceException if business rules are violated or operation fails
     */
    Channel createChannel(Channel channel) throws ServiceException;
    
    /**
     * Retrieves a channel by its ID.
     * @param id the channel ID
     * @return Optional containing the channel if found, empty otherwise
     * @throws ServiceException if operation fails
     */
    Optional<Channel> getChannelById(int id) throws ServiceException;
    
    /**
     * Retrieves all channels.
     * @return list of all channels
     * @throws ServiceException if operation fails
     */
    List<Channel> getAllChannels() throws ServiceException;
    
    /**
     * Updates an existing channel with business validation.
     * @param channel the channel to update
     * @return true if update was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean updateChannel(Channel channel) throws ServiceException;
    
    /**
     * Deletes a channel by its ID with business validation.
     * @param id the channel ID
     * @return true if deletion was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean deleteChannel(int id) throws ServiceException;
    
    /**
     * Finds channels by type.
     * @param type the channel type (e.g., "Message", "Vocal")
     * @return list of channels with the specified type
     * @throws ServiceException if operation fails
     */
    List<Channel> getChannelsByType(String type) throws ServiceException;
    
    /**
     * Finds active channels.
     * @return list of active channels
     * @throws ServiceException if operation fails
     */
    List<Channel> getActiveChannels() throws ServiceException;
    
    /**
     * Finds channels by name (case-insensitive search).
     * @param name the channel name or part of name
     * @return list of channels matching the name criteria
     * @throws ServiceException if operation fails
     */
    List<Channel> findChannelsByName(String name) throws ServiceException;
    
    /**
     * Locks a channel.
     * @param id the channel ID
     * @return true if locking was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean lockChannel(int id) throws ServiceException;
    
    /**
     * Unlocks a channel.
     * @param id the channel ID
     * @return true if unlocking was successful, false otherwise
     * @throws ServiceException if business rules are violated or operation fails
     */
    boolean unlockChannel(int id) throws ServiceException;
    
    /**
     * Creates a message channel for a meeting.
     * @param meetingTitle the meeting title
     * @return the created message channel
     * @throws ServiceException if business rules are violated or operation fails
     */
    Channel createMessageChannelForMeeting(String meetingTitle) throws ServiceException;
    
    /**
     * Creates a vocal channel for a meeting.
     * @param meetingTitle the meeting title
     * @return the created vocal channel
     * @throws ServiceException if business rules are violated or operation fails
     */
    Channel createVocalChannelForMeeting(String meetingTitle) throws ServiceException;
    
    /**
     * Gets available channels for joining.
     * @return list of channels that are unlocked and have capacity
     * @throws ServiceException if operation fails
     */
    List<Channel> getAvailableChannels() throws ServiceException;
}
