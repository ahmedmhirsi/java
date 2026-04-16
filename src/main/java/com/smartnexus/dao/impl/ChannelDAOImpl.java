package com.smartnexus.dao.impl;

import com.smartnexus.dao.DAOException;
import com.smartnexus.dao.ChannelDAO;
import com.smartnexus.entity.Channel;
import com.smartnexus.util.DatabaseConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of ChannelDAO interface.
 * Provides CRUD operations for Channel entities using JDBC.
 */
public class ChannelDAOImpl implements ChannelDAO {
    
    private static final Logger logger = LoggerFactory.getLogger(ChannelDAOImpl.class);
    private final DatabaseConnection dbConnection;
    
    // SQL queries
    private static final String INSERT_CHANNEL = 
        "INSERT INTO channel (nom, type, description, statut, max_participants, is_locked) VALUES (?, ?, ?, ?, ?, ?)";
    
    private static final String SELECT_CHANNEL_BY_ID = 
        "SELECT * FROM channel WHERE id_channel = ?";
    
    private static final String SELECT_ALL_CHANNELS = 
        "SELECT * FROM channel ORDER BY nom";
    
    private static final String UPDATE_CHANNEL = 
        "UPDATE channel SET nom = ?, type = ?, description = ?, statut = ?, max_participants = ?, is_locked = ? WHERE id_channel = ?";
    
    private static final String DELETE_CHANNEL = 
        "DELETE FROM channel WHERE id_channel = ?";
    
    private static final String SELECT_CHANNELS_BY_TYPE = 
        "SELECT * FROM channel WHERE type = ? ORDER BY nom";
    
    private static final String SELECT_CHANNELS_BY_STATUS = 
        "SELECT * FROM channel WHERE statut = ? ORDER BY nom";
    
    private static final String SELECT_CHANNELS_BY_NAME = 
        "SELECT * FROM channel WHERE LOWER(nom) LIKE LOWER(?) ORDER BY nom";
    
    private static final String SELECT_UNLOCKED_CHANNELS = 
        "SELECT * FROM channel WHERE is_locked = 0 ORDER BY nom";
    
    private static final String SELECT_CHANNELS_WITH_CAPACITY = 
        "SELECT * FROM channel WHERE max_participants IS NULL OR (SELECT COUNT(*) FROM message WHERE id_channel = channel.id_channel) < max_participants ORDER BY nom";
    
    private static final String UPDATE_LOCK_STATUS = 
        "UPDATE channel SET is_locked = ? WHERE id_channel = ?";
    
    public ChannelDAOImpl() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    @Override
    public Channel create(Channel channel) throws DAOException {
        logger.debug("Creating new channel: {}", channel.getNom());
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_CHANNEL, Statement.RETURN_GENERATED_KEYS)) {
            
            statement.setString(1, channel.getNom());
            statement.setString(2, channel.getType());
            statement.setString(3, channel.getDescription());
            statement.setString(4, channel.getStatut());
            
            if (channel.getMaxParticipants() != null) {
                statement.setInt(5, channel.getMaxParticipants());
            } else {
                statement.setNull(5, Types.INTEGER);
            }
            
            statement.setBoolean(6, channel.isLocked());
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows == 0) {
                throw new DAOException("Creating channel failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    channel.setIdChannel(generatedKeys.getInt(1));
                    logger.info("Channel created successfully with ID: {}", channel.getIdChannel());
                    return channel;
                } else {
                    throw new DAOException("Creating channel failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            logger.error("Error creating channel", e);
            throw new DAOException("Error creating channel", e);
        }
    }
    
    @Override
    public Optional<Channel> findById(int id) throws DAOException {
        logger.debug("Finding channel by ID: {}", id);
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_CHANNEL_BY_ID)) {
            
            statement.setInt(1, id);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Channel channel = mapResultSetToChannel(resultSet);
                    logger.debug("Channel found: {}", channel.getNom());
                    return Optional.of(channel);
                } else {
                    logger.debug("No channel found with ID: {}", id);
                    return Optional.empty();
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding channel by ID: {}", id, e);
            throw new DAOException("Error finding channel by ID", e);
        }
    }
    
    @Override
    public List<Channel> findAll() throws DAOException {
        logger.debug("Finding all channels");
        
        List<Channel> channels = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_CHANNELS);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                channels.add(mapResultSetToChannel(resultSet));
            }
            
            logger.debug("Found {} channels", channels.size());
            return channels;
        } catch (SQLException e) {
            logger.error("Error finding all channels", e);
            throw new DAOException("Error finding all channels", e);
        }
    }
    
    @Override
    public boolean update(Channel channel) throws DAOException {
        logger.debug("Updating channel: {}", channel.getIdChannel());
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_CHANNEL)) {
            
            statement.setString(1, channel.getNom());
            statement.setString(2, channel.getType());
            statement.setString(3, channel.getDescription());
            statement.setString(4, channel.getStatut());
            
            if (channel.getMaxParticipants() != null) {
                statement.setInt(5, channel.getMaxParticipants());
            } else {
                statement.setNull(5, Types.INTEGER);
            }
            
            statement.setBoolean(6, channel.isLocked());
            statement.setInt(7, channel.getIdChannel());
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows > 0) {
                logger.info("Channel updated successfully: {}", channel.getIdChannel());
                return true;
            } else {
                logger.warn("No channel found to update with ID: {}", channel.getIdChannel());
                return false;
            }
        } catch (SQLException e) {
            logger.error("Error updating channel: {}", channel.getIdChannel(), e);
            throw new DAOException("Error updating channel", e);
        }
    }
    
    @Override
    public boolean delete(int id) throws DAOException {
        logger.debug("Deleting channel with ID: {}", id);
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_CHANNEL)) {
            
            statement.setInt(1, id);
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows > 0) {
                logger.info("Channel deleted successfully: {}", id);
                return true;
            } else {
                logger.warn("No channel found to delete with ID: {}", id);
                return false;
            }
        } catch (SQLException e) {
            logger.error("Error deleting channel: {}", id, e);
            throw new DAOException("Error deleting channel", e);
        }
    }
    
    @Override
    public List<Channel> findByType(String type) throws DAOException {
        logger.debug("Finding channels by type: {}", type);
        
        List<Channel> channels = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_CHANNELS_BY_TYPE)) {
            
            statement.setString(1, type);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    channels.add(mapResultSetToChannel(resultSet));
                }
            }
            
            logger.debug("Found {} channels with type: {}", channels.size(), type);
            return channels;
        } catch (SQLException e) {
            logger.error("Error finding channels by type: {}", type, e);
            throw new DAOException("Error finding channels by type", e);
        }
    }
    
    @Override
    public List<Channel> findByStatus(String status) throws DAOException {
        logger.debug("Finding channels by status: {}", status);
        
        List<Channel> channels = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_CHANNELS_BY_STATUS)) {
            
            statement.setString(1, status);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    channels.add(mapResultSetToChannel(resultSet));
                }
            }
            
            logger.debug("Found {} channels with status: {}", channels.size(), status);
            return channels;
        } catch (SQLException e) {
            logger.error("Error finding channels by status: {}", status, e);
            throw new DAOException("Error finding channels by status", e);
        }
    }
    
    @Override
    public List<Channel> findByName(String name) throws DAOException {
        logger.debug("Finding channels by name: {}", name);
        
        List<Channel> channels = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_CHANNELS_BY_NAME)) {
            
            statement.setString(1, "%" + name + "%");
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    channels.add(mapResultSetToChannel(resultSet));
                }
            }
            
            logger.debug("Found {} channels matching name: {}", channels.size(), name);
            return channels;
        } catch (SQLException e) {
            logger.error("Error finding channels by name: {}", name, e);
            throw new DAOException("Error finding channels by name", e);
        }
    }
    
    @Override
    public List<Channel> findUnlockedChannels() throws DAOException {
        logger.debug("Finding unlocked channels");
        
        List<Channel> channels = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_UNLOCKED_CHANNELS);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                channels.add(mapResultSetToChannel(resultSet));
            }
            
            logger.debug("Found {} unlocked channels", channels.size());
            return channels;
        } catch (SQLException e) {
            logger.error("Error finding unlocked channels", e);
            throw new DAOException("Error finding unlocked channels", e);
        }
    }
    
    @Override
    public List<Channel> findChannelsWithCapacity() throws DAOException {
        logger.debug("Finding channels with available capacity");
        
        List<Channel> channels = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_CHANNELS_WITH_CAPACITY);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                channels.add(mapResultSetToChannel(resultSet));
            }
            
            logger.debug("Found {} channels with capacity", channels.size());
            return channels;
        } catch (SQLException e) {
            logger.error("Error finding channels with capacity", e);
            throw new DAOException("Error finding channels with capacity", e);
        }
    }
    
    @Override
    public boolean updateLockStatus(int id, boolean locked) throws DAOException {
        logger.debug("Updating lock status for channel {}: {}", id, locked);
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_LOCK_STATUS)) {
            
            statement.setBoolean(1, locked);
            statement.setInt(2, id);
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows > 0) {
                logger.info("Channel lock status updated successfully: {} -> {}", id, locked);
                return true;
            } else {
                logger.warn("No channel found to update lock status with ID: {}", id);
                return false;
            }
        } catch (SQLException e) {
            logger.error("Error updating channel lock status: {}", id, e);
            throw new DAOException("Error updating channel lock status", e);
        }
    }
    
    /**
     * Maps a ResultSet row to a Channel object.
     * @param resultSet the ResultSet to map
     * @return Channel object
     * @throws SQLException if database access error occurs
     */
    private Channel mapResultSetToChannel(ResultSet resultSet) throws SQLException {
        Channel channel = new Channel();
        channel.setIdChannel(resultSet.getInt("id_channel"));
        channel.setNom(resultSet.getString("nom"));
        channel.setType(resultSet.getString("type"));
        channel.setDescription(resultSet.getString("description"));
        channel.setStatut(resultSet.getString("statut"));
        
        int maxParticipants = resultSet.getInt("max_participants");
        if (!resultSet.wasNull()) {
            channel.setMaxParticipants(maxParticipants);
        }
        
        channel.setLocked(resultSet.getBoolean("is_locked"));
        
        return channel;
    }
}
