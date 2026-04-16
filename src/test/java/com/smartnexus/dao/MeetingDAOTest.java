package com.smartnexus.dao;

import com.smartnexus.dao.impl.MeetingDAOImpl;
import com.smartnexus.entity.Meeting;
import com.smartnexus.util.DatabaseConnection;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for MeetingDAO implementation.
 * Uses TestContainers for integration testing with MySQL.
 */
@Testcontainers
class MeetingDAOTest {
    
    @Container
    private static final MySQLContainer<?> mysql = new MySQLContainer<>(DockerImageName.parse("mysql:8.0"))
            .withDatabaseName("smartnexus_test")
            .withUsername("test")
            .withPassword("test");
    
    private MeetingDAO meetingDAO;
    private DatabaseConnection dbConnection;
    
    @BeforeAll
    static void setupDatabase() {
        // Testcontainers will automatically start the MySQL container
        System.out.println("MySQL test container started at: " + mysql.getJdbcUrl());
    }
    
    @BeforeEach
    void setUp() throws Exception {
        // Initialize database connection with test container
        System.setProperty("db.url", mysql.getJdbcUrl());
        System.setProperty("db.username", mysql.getUsername());
        System.setProperty("db.password", mysql.getPassword());
        
        dbConnection = DatabaseConnection.getInstance();
        meetingDAO = new MeetingDAOImpl();
        
        // Create test table
        createTestTable();
    }
    
    @AfterEach
    void tearDown() throws Exception {
        // Clean up test data
        cleanupTestData();
    }
    
    private void createTestTable() throws Exception {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS meeting (
                id_meeting INT AUTO_INCREMENT PRIMARY KEY,
                titre VARCHAR(150) NOT NULL,
                date_debut DATETIME NOT NULL,
                duree INT NOT NULL,
                agenda LONGTEXT,
                statut VARCHAR(20) NOT NULL,
                google_meet_link VARCHAR(255),
                id_channel_vocal INT,
                id_channel_message INT
            )
            """;
        
        try (var connection = dbConnection.getConnection();
             var statement = connection.createStatement()) {
            statement.execute(createTableSQL);
        }
    }
    
    private void cleanupTestData() throws Exception {
        String cleanupSQL = "DELETE FROM meeting";
        try (var connection = dbConnection.getConnection();
             var statement = connection.createStatement()) {
            statement.execute(cleanupSQL);
        }
    }
    
    @Test
    void testCreateMeeting() throws DAOException {
        // Arrange
        Meeting meeting = createTestMeeting("Test Meeting");
        
        // Act
        Meeting createdMeeting = meetingDAO.create(meeting);
        
        // Assert
        assertNotNull(createdMeeting);
        assertTrue(createdMeeting.getIdMeeting() > 0);
        assertEquals(meeting.getTitre(), createdMeeting.getTitre());
        assertEquals(meeting.getDateDebut(), createdMeeting.getDateDebut());
        assertEquals(meeting.getDuree(), createdMeeting.getDuree());
        assertEquals(meeting.getStatut(), createdMeeting.getStatut());
    }
    
    @Test
    void testFindById() throws DAOException {
        // Arrange
        Meeting meeting = createTestMeeting("Find Test Meeting");
        Meeting createdMeeting = meetingDAO.create(meeting);
        
        // Act
        Optional<Meeting> foundMeeting = meetingDAO.findById(createdMeeting.getIdMeeting());
        
        // Assert
        assertTrue(foundMeeting.isPresent());
        assertEquals(createdMeeting.getIdMeeting(), foundMeeting.get().getIdMeeting());
        assertEquals(createdMeeting.getTitre(), foundMeeting.get().getTitre());
    }
    
    @Test
    void testFindByIdNotFound() throws DAOException {
        // Act
        Optional<Meeting> foundMeeting = meetingDAO.findById(99999);
        
        // Assert
        assertFalse(foundMeeting.isPresent());
    }
    
    @Test
    void testFindAll() throws DAOException {
        // Arrange
        meetingDAO.create(createTestMeeting("Meeting 1"));
        meetingDAO.create(createTestMeeting("Meeting 2"));
        meetingDAO.create(createTestMeeting("Meeting 3"));
        
        // Act
        List<Meeting> meetings = meetingDAO.findAll();
        
        // Assert
        assertEquals(3, meetings.size());
        assertTrue(meetings.stream().anyMatch(m -> "Meeting 1".equals(m.getTitre())));
        assertTrue(meetings.stream().anyMatch(m -> "Meeting 2".equals(m.getTitre())));
        assertTrue(meetings.stream().anyMatch(m -> "Meeting 3".equals(m.getTitre())));
    }
    
    @Test
    void testUpdateMeeting() throws DAOException {
        // Arrange
        Meeting meeting = createTestMeeting("Original Meeting");
        Meeting createdMeeting = meetingDAO.create(meeting);
        
        // Act
        createdMeeting.setTitre("Updated Meeting");
        createdMeeting.setDuree(120);
        boolean updateResult = meetingDAO.update(createdMeeting);
        
        // Assert
        assertTrue(updateResult);
        
        Optional<Meeting> updatedMeeting = meetingDAO.findById(createdMeeting.getIdMeeting());
        assertTrue(updatedMeeting.isPresent());
        assertEquals("Updated Meeting", updatedMeeting.get().getTitre());
        assertEquals(120, updatedMeeting.get().getDuree());
    }
    
    @Test
    void testUpdateMeetingNotFound() throws DAOException {
        // Arrange
        Meeting meeting = createTestMeeting("Non-existent Meeting");
        meeting.setIdMeeting(99999);
        
        // Act
        boolean updateResult = meetingDAO.update(meeting);
        
        // Assert
        assertFalse(updateResult);
    }
    
    @Test
    void testDeleteMeeting() throws DAOException {
        // Arrange
        Meeting meeting = createTestMeeting("Meeting to Delete");
        Meeting createdMeeting = meetingDAO.create(meeting);
        
        // Act
        boolean deleteResult = meetingDAO.delete(createdMeeting.getIdMeeting());
        
        // Assert
        assertTrue(deleteResult);
        
        Optional<Meeting> deletedMeeting = meetingDAO.findById(createdMeeting.getIdMeeting());
        assertFalse(deletedMeeting.isPresent());
    }
    
    @Test
    void testDeleteMeetingNotFound() throws DAOException {
        // Act
        boolean deleteResult = meetingDAO.delete(99999);
        
        // Assert
        assertFalse(deleteResult);
    }
    
    @Test
    void testFindByStatus() throws DAOException {
        // Arrange
        Meeting meeting1 = createTestMeeting("Planned Meeting");
        meeting1.setStatut("Planifié");
        meetingDAO.create(meeting1);
        
        Meeting meeting2 = createTestMeeting("Completed Meeting");
        meeting2.setStatut("Terminé");
        meetingDAO.create(meeting2);
        
        Meeting meeting3 = createTestMeeting("Another Planned Meeting");
        meeting3.setStatut("Planifié");
        meetingDAO.create(meeting3);
        
        // Act
        List<Meeting> plannedMeetings = meetingDAO.findByStatus("Planifié");
        List<Meeting> completedMeetings = meetingDAO.findByStatus("Terminé");
        
        // Assert
        assertEquals(2, plannedMeetings.size());
        assertEquals(1, completedMeetings.size());
        assertTrue(plannedMeetings.stream().allMatch(m -> "Planifié".equals(m.getStatut())));
        assertTrue(completedMeetings.stream().allMatch(m -> "Terminé".equals(m.getStatut())));
    }
    
    @Test
    void testFindByDateRange() throws DAOException {
        // Arrange
        LocalDateTime baseDate = LocalDateTime.now();
        
        Meeting meeting1 = createTestMeeting("Early Meeting");
        meeting1.setDateDebut(baseDate.minusDays(2));
        meetingDAO.create(meeting1);
        
        Meeting meeting2 = createTestMeeting("Today Meeting");
        meeting2.setDateDebut(baseDate);
        meetingDAO.create(meeting2);
        
        Meeting meeting3 = createTestMeeting("Future Meeting");
        meeting3.setDateDebut(baseDate.plusDays(2));
        meetingDAO.create(meeting3);
        
        // Act
        List<Meeting> meetingsInRange = meetingDAO.findByDateRange(
            baseDate.minusDays(1), baseDate.plusDays(1)
        );
        
        // Assert
        assertEquals(1, meetingsInRange.size());
        assertEquals("Today Meeting", meetingsInRange.get(0).getTitre());
    }
    
    @Test
    void testFindByVocalChannel() throws DAOException {
        // Arrange
        Meeting meeting1 = createTestMeeting("Meeting with Vocal Channel");
        meeting1.setIdChannelVocal(1);
        meetingDAO.create(meeting1);
        
        Meeting meeting2 = createTestMeeting("Meeting without Vocal Channel");
        meetingDAO.create(meeting2);
        
        Meeting meeting3 = createTestMeeting("Another Meeting with Vocal Channel");
        meeting3.setIdChannelVocal(1);
        meetingDAO.create(meeting3);
        
        // Act
        List<Meeting> vocalChannelMeetings = meetingDAO.findByVocalChannel(1);
        
        // Assert
        assertEquals(2, vocalChannelMeetings.size());
        assertTrue(vocalChannelMeetings.stream().allMatch(m -> m.getIdChannelVocal() != null && m.getIdChannelVocal() == 1));
    }
    
    @Test
    void testFindByMessageChannel() throws DAOException {
        // Arrange
        Meeting meeting1 = createTestMeeting("Meeting with Message Channel");
        meeting1.setIdChannelMessage(2);
        meetingDAO.create(meeting1);
        
        Meeting meeting2 = createTestMeeting("Meeting without Message Channel");
        meetingDAO.create(meeting2);
        
        // Act
        List<Meeting> messageChannelMeetings = meetingDAO.findByMessageChannel(2);
        
        // Assert
        assertEquals(1, messageChannelMeetings.size());
        assertEquals("Meeting with Message Channel", messageChannelMeetings.get(0).getTitre());
        assertEquals(2, messageChannelMeetings.get(0).getIdChannelMessage().intValue());
    }
    
    @Test
    void testCreateMeetingWithNullFields() throws DAOException {
        // Arrange
        Meeting meeting = new Meeting();
        meeting.setTitre("Meeting with null fields");
        meeting.setDateDebut(LocalDateTime.now());
        meeting.setDuree(60);
        meeting.setStatut("Planifié");
        // agenda, googleMeetLink, idChannelVocal, idChannelMessage are null
        
        // Act
        Meeting createdMeeting = meetingDAO.create(meeting);
        
        // Assert
        assertNotNull(createdMeeting);
        assertTrue(createdMeeting.getIdMeeting() > 0);
        assertNull(createdMeeting.getAgenda());
        assertNull(createdMeeting.getGoogleMeetLink());
        assertNull(createdMeeting.getIdChannelVocal());
        assertNull(createdMeeting.getIdChannelMessage());
    }
    
    // Helper method to create test meetings
    private Meeting createTestMeeting(String title) {
        Meeting meeting = new Meeting();
        meeting.setTitre(title);
        meeting.setDateDebut(LocalDateTime.now().plusDays(1));
        meeting.setDuree(60);
        meeting.setAgenda("Test agenda for " + title);
        meeting.setStatut("Planifié");
        meeting.setGoogleMeetLink("https://meet.jit.si/test-" + System.currentTimeMillis());
        meeting.setIdChannelVocal(1);
        meeting.setIdChannelMessage(2);
        return meeting;
    }
}
