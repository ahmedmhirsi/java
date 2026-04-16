package com.smartnexus.dao.impl;

import com.smartnexus.dao.DAOException;
import com.smartnexus.dao.MessageDAO;
import com.smartnexus.entity.Message;
import com.smartnexus.util.DatabaseConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of MessageDAO interface.
 * Provides CRUD operations for Message entities using JDBC.
 */
public class MessageDAOImpl implements MessageDAO {
    
    private static final Logger logger = LoggerFactory.getLogger(MessageDAOImpl.class);
    private final DatabaseConnection dbConnection;
    
    // SQL queries
    private static final String INSERT_MESSAGE = 
        "INSERT INTO message (contenu, date_envoi, statut, visibility, attachment, attachment_type, id_channel, deleted_at, is_moderated, author_name, type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    
    private static final String SELECT_MESSAGE_BY_ID = 
        "SELECT * FROM message WHERE id_message = ?";
    
    private static final String SELECT_ALL_MESSAGES = 
        "SELECT * FROM message ORDER BY date_envoi DESC";
    
    private static final String UPDATE_MESSAGE = 
        "UPDATE message SET contenu = ?, date_envoi = ?, statut = ?, visibility = ?, attachment = ?, attachment_type = ?, id_channel = ?, deleted_at = ?, is_moderated = ?, author_name = ?, type = ? WHERE id_message = ?";
    
    private static final String DELETE_MESSAGE = 
        "DELETE FROM message WHERE id_message = ?";
    
    private static final String SELECT_MESSAGES_BY_CHANNEL = 
        "SELECT * FROM message WHERE id_channel = ? ORDER BY date_envoi DESC";
    
    private static final String SELECT_MESSAGES_BY_AUTHOR = 
        "SELECT * FROM message WHERE author_name = ? ORDER BY date_envoi DESC";
    
    private static final String SELECT_MESSAGES_BY_STATUS = 
        "SELECT * FROM message WHERE statut = ? ORDER BY date_envoi DESC";
    
    private static final String SELECT_MESSAGES_BY_VISIBILITY = 
        "SELECT * FROM message WHERE visibility = ? ORDER BY date_envoi DESC";
    
    private static final String SELECT_MESSAGES_BY_DATE_RANGE = 
        "SELECT * FROM message WHERE date_envoi BETWEEN ? AND ? ORDER BY date_envoi DESC";
    
    private static final String SELECT_MODERATED_MESSAGES = 
        "SELECT * FROM message WHERE is_moderated = 1 ORDER BY date_envoi DESC";
    
    private static final String SOFT_DELETE_MESSAGE = 
        "UPDATE message SET deleted_at = ? WHERE id_message = ?";
    
    public MessageDAOImpl() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    @Override
    public Message create(Message message) throws DAOException {
        logger.debug("Creating new message from author: {}", message.getAuthorName());
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_MESSAGE, Statement.RETURN_GENERATED_KEYS)) {
            
            statement.setString(1, message.getContenu());
            statement.setTimestamp(2, Timestamp.valueOf(message.getDateEnvoi()));
            statement.setString(3, message.getStatut());
            statement.setString(4, message.getVisibility());
            statement.setString(5, message.getAttachment());
            statement.setString(6, message.getAttachmentType());
            statement.setInt(7, message.getIdChannel());
            statement.setTimestamp(8, message.getDeletedAt() != null ? Timestamp.valueOf(message.getDeletedAt()) : null);
            statement.setBoolean(9, message.isModerated());
            statement.setString(10, message.getAuthorName());
            statement.setString(11, message.getType());
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows == 0) {
                throw new DAOException("Creating message failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    message.setIdMessage(generatedKeys.getInt(1));
                    logger.info("Message created successfully with ID: {}", message.getIdMessage());
                    return message;
                } else {
                    throw new DAOException("Creating message failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            logger.error("Error creating message", e);
            throw new DAOException("Error creating message", e);
        }
    }
    
    @Override
    public Optional<Message> findById(int id) throws DAOException {
        logger.debug("Finding message by ID: {}", id);
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MESSAGE_BY_ID)) {
            
            statement.setInt(1, id);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Message message = mapResultSetToMessage(resultSet);
                    logger.debug("Message found from author: {}", message.getAuthorName());
                    return Optional.of(message);
                } else {
                    logger.debug("No message found with ID: {}", id);
                    return Optional.empty();
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding message by ID: {}", id, e);
            throw new DAOException("Error finding message by ID", e);
        }
    }
    
    @Override
    public List<Message> findAll() throws DAOException {
        logger.debug("Finding all messages");
        
        List<Message> messages = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_MESSAGES);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                messages.add(mapResultSetToMessage(resultSet));
            }
            
            logger.debug("Found {} messages", messages.size());
            return messages;
        } catch (SQLException e) {
            logger.error("Error finding all messages", e);
            throw new DAOException("Error finding all messages", e);
        }
    }
    
    @Override
    public boolean update(Message message) throws DAOException {
        logger.debug("Updating message: {}", message.getIdMessage());
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_MESSAGE)) {
            
            statement.setString(1, message.getContenu());
            statement.setTimestamp(2, Timestamp.valueOf(message.getDateEnvoi()));
            statement.setString(3, message.getStatut());
            statement.setString(4, message.getVisibility());
            statement.setString(5, message.getAttachment());
            statement.setString(6, message.getAttachmentType());
            statement.setInt(7, message.getIdChannel());
            statement.setTimestamp(8, message.getDeletedAt() != null ? Timestamp.valueOf(message.getDeletedAt()) : null);
            statement.setBoolean(9, message.isModerated());
            statement.setString(10, message.getAuthorName());
            statement.setString(11, message.getType());
            statement.setInt(12, message.getIdMessage());
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows > 0) {
                logger.info("Message updated successfully: {}", message.getIdMessage());
                return true;
            } else {
                logger.warn("No message found to update with ID: {}", message.getIdMessage());
                return false;
            }
        } catch (SQLException e) {
            logger.error("Error updating message: {}", message.getIdMessage(), e);
            throw new DAOException("Error updating message", e);
        }
    }
    
    @Override
    public boolean delete(int id) throws DAOException {
        logger.debug("Deleting message with ID: {}", id);
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_MESSAGE)) {
            
            statement.setInt(1, id);
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows > 0) {
                logger.info("Message deleted successfully: {}", id);
                return true;
            } else {
                logger.warn("No message found to delete with ID: {}", id);
                return false;
            }
        } catch (SQLException e) {
            logger.error("Error deleting message: {}", id, e);
            throw new DAOException("Error deleting message", e);
        }
    }
    
    @Override
    public List<Message> findByChannel(int channelId) throws DAOException {
        logger.debug("Finding messages by channel: {}", channelId);
        
        List<Message> messages = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MESSAGES_BY_CHANNEL)) {
            
            statement.setInt(1, channelId);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    messages.add(mapResultSetToMessage(resultSet));
                }
            }
            
            logger.debug("Found {} messages for channel: {}", messages.size(), channelId);
            return messages;
        } catch (SQLException e) {
            logger.error("Error finding messages by channel: {}", channelId, e);
            throw new DAOException("Error finding messages by channel", e);
        }
    }
    
    @Override
    public List<Message> findByAuthor(String authorName) throws DAOException {
        logger.debug("Finding messages by author: {}", authorName);
        
        List<Message> messages = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MESSAGES_BY_AUTHOR)) {
            
            statement.setString(1, authorName);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    messages.add(mapResultSetToMessage(resultSet));
                }
            }
            
            logger.debug("Found {} messages by author: {}", messages.size(), authorName);
            return messages;
        } catch (SQLException e) {
            logger.error("Error finding messages by author: {}", authorName, e);
            throw new DAOException("Error finding messages by author", e);
        }
    }
    
    @Override
    public List<Message> findByStatus(String status) throws DAOException {
        logger.debug("Finding messages by status: {}", status);
        
        List<Message> messages = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MESSAGES_BY_STATUS)) {
            
            statement.setString(1, status);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    messages.add(mapResultSetToMessage(resultSet));
                }
            }
            
            logger.debug("Found {} messages with status: {}", messages.size(), status);
            return messages;
        } catch (SQLException e) {
            logger.error("Error finding messages by status: {}", status, e);
            throw new DAOException("Error finding messages by status", e);
        }
    }
    
    @Override
    public List<Message> findByVisibility(String visibility) throws DAOException {
        logger.debug("Finding messages by visibility: {}", visibility);
        
        List<Message> messages = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MESSAGES_BY_VISIBILITY)) {
            
            statement.setString(1, visibility);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    messages.add(mapResultSetToMessage(resultSet));
                }
            }
            
            logger.debug("Found {} messages with visibility: {}", messages.size(), visibility);
            return messages;
        } catch (SQLException e) {
            logger.error("Error finding messages by visibility: {}", visibility, e);
            throw new DAOException("Error finding messages by visibility", e);
        }
    }
    
    @Override
    public List<Message> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) throws DAOException {
        logger.debug("Finding messages between {} and {}", startDate, endDate);
        
        List<Message> messages = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MESSAGES_BY_DATE_RANGE)) {
            
            statement.setTimestamp(1, Timestamp.valueOf(startDate));
            statement.setTimestamp(2, Timestamp.valueOf(endDate));
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    messages.add(mapResultSetToMessage(resultSet));
                }
            }
            
            logger.debug("Found {} messages in date range", messages.size());
            return messages;
        } catch (SQLException e) {
            logger.error("Error finding messages by date range", e);
            throw new DAOException("Error finding messages by date range", e);
        }
    }
    
    @Override
    public List<Message> findModeratedMessages() throws DAOException {
        logger.debug("Finding moderated messages");
        
        List<Message> messages = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MODERATED_MESSAGES);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                messages.add(mapResultSetToMessage(resultSet));
            }
            
            logger.debug("Found {} moderated messages", messages.size());
            return messages;
        } catch (SQLException e) {
            logger.error("Error finding moderated messages", e);
            throw new DAOException("Error finding moderated messages", e);
        }
    }
    
    @Override
    public boolean softDelete(int id) throws DAOException {
        logger.debug("Soft deleting message with ID: {}", id);
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SOFT_DELETE_MESSAGE)) {
            
            statement.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            statement.setInt(2, id);
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows > 0) {
                logger.info("Message soft deleted successfully: {}", id);
                return true;
            } else {
                logger.warn("No message found to soft delete with ID: {}", id);
                return false;
            }
        } catch (SQLException e) {
            logger.error("Error soft deleting message: {}", id, e);
            throw new DAOException("Error soft deleting message", e);
        }
    }
    
    /**
     * Maps a ResultSet row to a Message object.
     * @param resultSet the ResultSet to map
     * @return Message object
     * @throws SQLException if database access error occurs
     */
    private Message mapResultSetToMessage(ResultSet resultSet) throws SQLException {
        Message message = new Message();
        message.setIdMessage(resultSet.getInt("id_message"));
        message.setContenu(resultSet.getString("contenu"));
        message.setDateEnvoi(resultSet.getTimestamp("date_envoi").toLocalDateTime());
        message.setStatut(resultSet.getString("statut"));
        message.setVisibility(resultSet.getString("visibility"));
        message.setAttachment(resultSet.getString("attachment"));
        message.setAttachmentType(resultSet.getString("attachment_type"));
        message.setIdChannel(resultSet.getInt("id_channel"));
        
        Timestamp deletedAt = resultSet.getTimestamp("deleted_at");
        if (deletedAt != null) {
            message.setDeletedAt(deletedAt.toLocalDateTime());
        }
        
        message.setModerated(resultSet.getBoolean("is_moderated"));
        message.setAuthorName(resultSet.getString("author_name"));
        message.setType(resultSet.getString("type"));
        
        return message;
    }
}
