package com.smartnexus.dao.impl;

import com.smartnexus.dao.DAOException;
import com.smartnexus.dao.MeetingDAO;
import com.smartnexus.entity.Meeting;
import com.smartnexus.util.DatabaseConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of MeetingDAO interface.
 * Provides CRUD operations for Meeting entities using JDBC.
 */
public class MeetingDAOImpl implements MeetingDAO {
    
    private static final Logger logger = LoggerFactory.getLogger(MeetingDAOImpl.class);
    private final DatabaseConnection dbConnection;
    
    // SQL queries
    private static final String INSERT_MEETING = 
        "INSERT INTO meeting (titre, date_debut, duree, agenda, statut, google_meet_link, id_channel_vocal, id_channel_message) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    
    private static final String SELECT_MEETING_BY_ID = 
        "SELECT * FROM meeting WHERE id_meeting = ?";
    
    private static final String SELECT_ALL_MEETINGS = 
        "SELECT * FROM meeting ORDER BY date_debut DESC";
    
    private static final String UPDATE_MEETING = 
        "UPDATE meeting SET titre = ?, date_debut = ?, duree = ?, agenda = ?, statut = ?, google_meet_link = ?, id_channel_vocal = ?, id_channel_message = ? WHERE id_meeting = ?";
    
    private static final String DELETE_MEETING = 
        "DELETE FROM meeting WHERE id_meeting = ?";
    
    private static final String SELECT_MEETINGS_BY_STATUS = 
        "SELECT * FROM meeting WHERE statut = ? ORDER BY date_debut DESC";
    
    private static final String SELECT_MEETINGS_BY_DATE_RANGE = 
        "SELECT * FROM meeting WHERE date_debut BETWEEN ? AND ? ORDER BY date_debut DESC";
    
    private static final String SELECT_MEETINGS_BY_VOCAL_CHANNEL = 
        "SELECT * FROM meeting WHERE id_channel_vocal = ? ORDER BY date_debut DESC";
    
    private static final String SELECT_MEETINGS_BY_MESSAGE_CHANNEL = 
        "SELECT * FROM meeting WHERE id_channel_message = ? ORDER BY date_debut DESC";
    
    public MeetingDAOImpl() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    @Override
    public Meeting create(Meeting meeting) throws DAOException {
        logger.debug("Creating new meeting: {}", meeting.getTitre());
        
        String sql = INSERT_MEETING;
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            statement.setString(1, meeting.getTitre());
            statement.setTimestamp(2, Timestamp.valueOf(meeting.getDateDebut()));
            statement.setInt(3, meeting.getDuree());
            statement.setString(4, meeting.getAgenda());
            statement.setString(5, meeting.getStatut());
            statement.setString(6, meeting.getGoogleMeetLink());
            
            if (meeting.getIdChannelVocal() != null) {
                statement.setInt(7, meeting.getIdChannelVocal());
            } else {
                statement.setNull(7, Types.INTEGER);
            }
            
            if (meeting.getIdChannelMessage() != null) {
                statement.setInt(8, meeting.getIdChannelMessage());
            } else {
                statement.setNull(8, Types.INTEGER);
            }
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows == 0) {
                throw new DAOException("Creating meeting failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    meeting.setIdMeeting(generatedKeys.getInt(1));
                    logger.info("Meeting created successfully with ID: {}", meeting.getIdMeeting());
                    return meeting;
                } else {
                    throw new DAOException("Creating meeting failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            logger.error("Error creating meeting", e);
            throw new DAOException("Error creating meeting", e);
        }
    }
    
    @Override
    public Optional<Meeting> findById(int id) throws DAOException {
        logger.debug("Finding meeting by ID: {}", id);
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MEETING_BY_ID)) {
            
            statement.setInt(1, id);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Meeting meeting = mapResultSetToMeeting(resultSet);
                    logger.debug("Meeting found: {}", meeting.getTitre());
                    return Optional.of(meeting);
                } else {
                    logger.debug("No meeting found with ID: {}", id);
                    return Optional.empty();
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding meeting by ID: {}", id, e);
            throw new DAOException("Error finding meeting by ID", e);
        }
    }
    
    @Override
    public List<Meeting> findAll() throws DAOException {
        logger.debug("Finding all meetings");
        
        List<Meeting> meetings = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_MEETINGS);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                meetings.add(mapResultSetToMeeting(resultSet));
            }
            
            logger.debug("Found {} meetings", meetings.size());
            return meetings;
        } catch (SQLException e) {
            logger.error("Error finding all meetings", e);
            throw new DAOException("Error finding all meetings", e);
        }
    }
    
    @Override
    public boolean update(Meeting meeting) throws DAOException {
        logger.debug("Updating meeting: {}", meeting.getIdMeeting());
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_MEETING)) {
            
            statement.setString(1, meeting.getTitre());
            statement.setTimestamp(2, Timestamp.valueOf(meeting.getDateDebut()));
            statement.setInt(3, meeting.getDuree());
            statement.setString(4, meeting.getAgenda());
            statement.setString(5, meeting.getStatut());
            statement.setString(6, meeting.getGoogleMeetLink());
            
            if (meeting.getIdChannelVocal() != null) {
                statement.setInt(7, meeting.getIdChannelVocal());
            } else {
                statement.setNull(7, Types.INTEGER);
            }
            
            if (meeting.getIdChannelMessage() != null) {
                statement.setInt(8, meeting.getIdChannelMessage());
            } else {
                statement.setNull(8, Types.INTEGER);
            }
            
            statement.setInt(9, meeting.getIdMeeting());
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows > 0) {
                logger.info("Meeting updated successfully: {}", meeting.getIdMeeting());
                return true;
            } else {
                logger.warn("No meeting found to update with ID: {}", meeting.getIdMeeting());
                return false;
            }
        } catch (SQLException e) {
            logger.error("Error updating meeting: {}", meeting.getIdMeeting(), e);
            throw new DAOException("Error updating meeting", e);
        }
    }
    
    @Override
    public boolean delete(int id) throws DAOException {
        logger.debug("Deleting meeting with ID: {}", id);
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_MEETING)) {
            
            statement.setInt(1, id);
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows > 0) {
                logger.info("Meeting deleted successfully: {}", id);
                return true;
            } else {
                logger.warn("No meeting found to delete with ID: {}", id);
                return false;
            }
        } catch (SQLException e) {
            logger.error("Error deleting meeting: {}", id, e);
            throw new DAOException("Error deleting meeting", e);
        }
    }
    
    @Override
    public List<Meeting> findByStatus(String status) throws DAOException {
        logger.debug("Finding meetings by status: {}", status);
        
        List<Meeting> meetings = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MEETINGS_BY_STATUS)) {
            
            statement.setString(1, status);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    meetings.add(mapResultSetToMeeting(resultSet));
                }
            }
            
            logger.debug("Found {} meetings with status: {}", meetings.size(), status);
            return meetings;
        } catch (SQLException e) {
            logger.error("Error finding meetings by status: {}", status, e);
            throw new DAOException("Error finding meetings by status", e);
        }
    }
    
    @Override
    public List<Meeting> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) throws DAOException {
        logger.debug("Finding meetings between {} and {}", startDate, endDate);
        
        List<Meeting> meetings = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MEETINGS_BY_DATE_RANGE)) {
            
            statement.setTimestamp(1, Timestamp.valueOf(startDate));
            statement.setTimestamp(2, Timestamp.valueOf(endDate));
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    meetings.add(mapResultSetToMeeting(resultSet));
                }
            }
            
            logger.debug("Found {} meetings in date range", meetings.size());
            return meetings;
        } catch (SQLException e) {
            logger.error("Error finding meetings by date range", e);
            throw new DAOException("Error finding meetings by date range", e);
        }
    }
    
    @Override
    public List<Meeting> findByVocalChannel(int channelId) throws DAOException {
        logger.debug("Finding meetings by vocal channel: {}", channelId);
        
        List<Meeting> meetings = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MEETINGS_BY_VOCAL_CHANNEL)) {
            
            statement.setInt(1, channelId);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    meetings.add(mapResultSetToMeeting(resultSet));
                }
            }
            
            logger.debug("Found {} meetings for vocal channel: {}", meetings.size(), channelId);
            return meetings;
        } catch (SQLException e) {
            logger.error("Error finding meetings by vocal channel: {}", channelId, e);
            throw new DAOException("Error finding meetings by vocal channel", e);
        }
    }
    
    @Override
    public List<Meeting> findByMessageChannel(int channelId) throws DAOException {
        logger.debug("Finding meetings by message channel: {}", channelId);
        
        List<Meeting> meetings = new ArrayList<>();
        
        try (Connection connection = dbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_MEETINGS_BY_MESSAGE_CHANNEL)) {
            
            statement.setInt(1, channelId);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    meetings.add(mapResultSetToMeeting(resultSet));
                }
            }
            
            logger.debug("Found {} meetings for message channel: {}", meetings.size(), channelId);
            return meetings;
        } catch (SQLException e) {
            logger.error("Error finding meetings by message channel: {}", channelId, e);
            throw new DAOException("Error finding meetings by message channel", e);
        }
    }
    
    /**
     * Maps a ResultSet row to a Meeting object.
     * @param resultSet the ResultSet to map
     * @return Meeting object
     * @throws SQLException if database access error occurs
     */
    private Meeting mapResultSetToMeeting(ResultSet resultSet) throws SQLException {
        Meeting meeting = new Meeting();
        meeting.setIdMeeting(resultSet.getInt("id_meeting"));
        meeting.setTitre(resultSet.getString("titre"));
        meeting.setDateDebut(resultSet.getTimestamp("date_debut").toLocalDateTime());
        meeting.setDuree(resultSet.getInt("duree"));
        meeting.setAgenda(resultSet.getString("agenda"));
        meeting.setStatut(resultSet.getString("statut"));
        meeting.setGoogleMeetLink(resultSet.getString("google_meet_link"));
        
        int vocalChannel = resultSet.getInt("id_channel_vocal");
        if (!resultSet.wasNull()) {
            meeting.setIdChannelVocal(vocalChannel);
        }
        
        int messageChannel = resultSet.getInt("id_channel_message");
        if (!resultSet.wasNull()) {
            meeting.setIdChannelMessage(messageChannel);
        }
        
        return meeting;
    }
}
