package com.smartnexus.dao;

import com.smartnexus.entity.Channel;

import java.util.List;
import java.util.Optional;

/**
 * Data Access Object interface for Channel entities.
 * Provides CRUD operations for the channel table.
 */
public interface ChannelDAO {
    
    /**
     * Creates a new channel in the database.
     * @param channel the channel to create
     * @return the created channel with generated ID
     * @throws DAOException if database operation fails
     */
    Channel create(Channel channel) throws DAOException;
    
    /**
     * Retrieves a channel by its ID.
     * @param id the channel ID
     * @return Optional containing the channel if found, empty otherwise
     * @throws DAOException if database operation fails
     */
    Optional<Channel> findById(int id) throws DAOException;
    
    /**
     * Retrieves all channels from the database.
     * @return list of all channels
     * @throws DAOException if database operation fails
     */
    List<Channel> findAll() throws DAOException;
    
    /**
     * Updates an existing channel.
     * @param channel the channel to update
     * @return true if update was successful, false otherwise
     * @throws DAOException if database operation fails
     */
    boolean update(Channel channel) throws DAOException;
    
    /**
     * Deletes a channel by its ID.
     * @param id the channel ID
     * @return true if deletion was successful, false otherwise
     * @throws DAOException if database operation fails
     */
    boolean delete(int id) throws DAOException;
    
    /**
     * Finds channels by type.
     * @param type the channel type (e.g., "Message", "Vocal")
     * @return list of channels with the specified type
     * @throws DAOException if database operation fails
     */
    List<Channel> findByType(String type) throws DAOException;
    
    /**
     * Finds channels by status.
     * @param status the channel status
     * @return list of channels with the specified status
     * @throws DAOException if database operation fails
     */
    List<Channel> findByStatus(String status) throws DAOException;
    
    /**
     * Finds channels by name (case-insensitive search).
     * @param name the channel name or part of name
     * @return list of channels matching the name criteria
     * @throws DAOException if database operation fails
     */
    List<Channel> findByName(String name) throws DAOException;
    
    /**
     * Finds unlocked channels.
     * @return list of channels that are not locked
     * @throws DAOException if database operation fails
     */
    List<Channel> findUnlockedChannels() throws DAOException;
    
    /**
     * Finds channels with available capacity.
     * @return list of channels that have not reached max participants
     * @throws DAOException if database operation fails
     */
    List<Channel> findChannelsWithCapacity() throws DAOException;
    
    /**
     * Locks or unlocks a channel.
     * @param id the channel ID
     * @param locked true to lock, false to unlock
     * @return true if operation was successful, false otherwise
     * @throws DAOException if database operation fails
     */
    boolean updateLockStatus(int id, boolean locked) throws DAOException;
}
