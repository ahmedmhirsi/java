package com.smartnexus.dao;

import com.smartnexus.dao.impl.ChannelDAOImpl;
import com.smartnexus.entity.Channel;
import com.smartnexus.util.DatabaseConnection;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ChannelDAO implementation.
 * Uses TestContainers for integration testing with MySQL.
 */
@Testcontainers
class ChannelDAOTest {
    
    @Container
    private static final MySQLContainer<?> mysql = new MySQLContainer<>(DockerImageName.parse("mysql:8.0"))
            .withDatabaseName("smartnexus_test")
            .withUsername("test")
            .withPassword("test");
    
    private ChannelDAO channelDAO;
    private DatabaseConnection dbConnection;
    
    @BeforeAll
    static void setupDatabase() {
        System.out.println("MySQL test container started at: " + mysql.getJdbcUrl());
    }
    
    @BeforeEach
    void setUp() throws Exception {
        System.setProperty("db.url", mysql.getJdbcUrl());
        System.setProperty("db.username", mysql.getUsername());
        System.setProperty("db.password", mysql.getPassword());
        
        dbConnection = DatabaseConnection.getInstance();
        channelDAO = new ChannelDAOImpl();
        
        createTestTable();
    }
    
    @AfterEach
    void tearDown() throws Exception {
        cleanupTestData();
    }
    
    private void createTestTable() throws Exception {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS channel (
                id_channel INT AUTO_INCREMENT PRIMARY KEY,
                nom VARCHAR(100) NOT NULL,
                type VARCHAR(20) NOT NULL,
                description LONGTEXT,
                statut VARCHAR(20) NOT NULL,
                max_participants INT,
                is_locked TINYINT(4) NOT NULL
            )
            """;
        
        try (var connection = dbConnection.getConnection();
             var statement = connection.createStatement()) {
            statement.execute(createTableSQL);
        }
    }
    
    private void cleanupTestData() throws Exception {
        String cleanupSQL = "DELETE FROM channel";
        try (var connection = dbConnection.getConnection();
             var statement = connection.createStatement()) {
            statement.execute(cleanupSQL);
        }
    }
    
    @Test
    void testCreateChannel() throws DAOException {
        // Arrange
        Channel channel = createTestChannel("Test Channel", "Message");
        
        // Act
        Channel createdChannel = channelDAO.create(channel);
        
        // Assert
        assertNotNull(createdChannel);
        assertTrue(createdChannel.getIdChannel() > 0);
        assertEquals(channel.getNom(), createdChannel.getNom());
        assertEquals(channel.getType(), createdChannel.getType());
        assertEquals(channel.getStatut(), createdChannel.getStatut());
        assertEquals(channel.isLocked(), createdChannel.isLocked());
    }
    
    @Test
    void testFindById() throws DAOException {
        // Arrange
        Channel channel = createTestChannel("Find Test Channel", "Message");
        Channel createdChannel = channelDAO.create(channel);
        
        // Act
        Optional<Channel> foundChannel = channelDAO.findById(createdChannel.getIdChannel());
        
        // Assert
        assertTrue(foundChannel.isPresent());
        assertEquals(createdChannel.getIdChannel(), foundChannel.get().getIdChannel());
        assertEquals(createdChannel.getNom(), foundChannel.get().getNom());
    }
    
    @Test
    void testFindByIdNotFound() throws DAOException {
        // Act
        Optional<Channel> foundChannel = channelDAO.findById(99999);
        
        // Assert
        assertFalse(foundChannel.isPresent());
    }
    
    @Test
    void testFindAll() throws DAOException {
        // Arrange
        channelDAO.create(createTestChannel("Channel 1", "Message"));
        channelDAO.create(createTestChannel("Channel 2", "Vocal"));
        channelDAO.create(createTestChannel("Channel 3", "Message"));
        
        // Act
        List<Channel> channels = channelDAO.findAll();
        
        // Assert
        assertEquals(3, channels.size());
        assertTrue(channels.stream().anyMatch(c -> "Channel 1".equals(c.getNom())));
        assertTrue(channels.stream().anyMatch(c -> "Channel 2".equals(c.getNom())));
        assertTrue(channels.stream().anyMatch(c -> "Channel 3".equals(c.getNom())));
    }
    
    @Test
    void testUpdateChannel() throws DAOException {
        // Arrange
        Channel channel = createTestChannel("Original Channel", "Message");
        Channel createdChannel = channelDAO.create(channel);
        
        // Act
        createdChannel.setNom("Updated Channel");
        createdChannel.setDescription("Updated description");
        createdChannel.setMaxParticipants(100);
        boolean updateResult = channelDAO.update(createdChannel);
        
        // Assert
        assertTrue(updateResult);
        
        Optional<Channel> updatedChannel = channelDAO.findById(createdChannel.getIdChannel());
        assertTrue(updatedChannel.isPresent());
        assertEquals("Updated Channel", updatedChannel.get().getNom());
        assertEquals("Updated description", updatedChannel.get().getDescription());
        assertEquals(100, updatedChannel.get().getMaxParticipants().intValue());
    }
    
    @Test
    void testUpdateChannelNotFound() throws DAOException {
        // Arrange
        Channel channel = createTestChannel("Non-existent Channel", "Message");
        channel.setIdChannel(99999);
        
        // Act
        boolean updateResult = channelDAO.update(channel);
        
        // Assert
        assertFalse(updateResult);
    }
    
    @Test
    void testDeleteChannel() throws DAOException {
        // Arrange
        Channel channel = createTestChannel("Channel to Delete", "Message");
        Channel createdChannel = channelDAO.create(channel);
        
        // Act
        boolean deleteResult = channelDAO.delete(createdChannel.getIdChannel());
        
        // Assert
        assertTrue(deleteResult);
        
        Optional<Channel> deletedChannel = channelDAO.findById(createdChannel.getIdChannel());
        assertFalse(deletedChannel.isPresent());
    }
    
    @Test
    void testDeleteChannelNotFound() throws DAOException {
        // Act
        boolean deleteResult = channelDAO.delete(99999);
        
        // Assert
        assertFalse(deleteResult);
    }
    
    @Test
    void testFindByType() throws DAOException {
        // Arrange
        channelDAO.create(createTestChannel("Message Channel 1", "Message"));
        channelDAO.create(createTestChannel("Vocal Channel 1", "Vocal"));
        channelDAO.create(createTestChannel("Message Channel 2", "Message"));
        
        // Act
        List<Channel> messageChannels = channelDAO.findByType("Message");
        List<Channel> vocalChannels = channelDAO.findByType("Vocal");
        
        // Assert
        assertEquals(2, messageChannels.size());
        assertEquals(1, vocalChannels.size());
        assertTrue(messageChannels.stream().allMatch(c -> "Message".equals(c.getType())));
        assertTrue(vocalChannels.stream().allMatch(c -> "Vocal".equals(c.getType())));
    }
    
    @Test
    void testFindByStatus() throws DAOException {
        // Arrange
        Channel channel1 = createTestChannel("Active Channel 1", "Message");
        channel1.setStatut("Actif");
        channelDAO.create(channel1);
        
        Channel channel2 = createTestChannel("Inactive Channel", "Vocal");
        channel2.setStatut("Inactif");
        channelDAO.create(channel2);
        
        Channel channel3 = createTestChannel("Active Channel 2", "Message");
        channel3.setStatut("Actif");
        channelDAO.create(channel3);
        
        // Act
        List<Channel> activeChannels = channelDAO.findByStatus("Actif");
        List<Channel> inactiveChannels = channelDAO.findByStatus("Inactif");
        
        // Assert
        assertEquals(2, activeChannels.size());
        assertEquals(1, inactiveChannels.size());
        assertTrue(activeChannels.stream().allMatch(c -> "Actif".equals(c.getStatut())));
        assertTrue(inactiveChannels.stream().allMatch(c -> "Inactif".equals(c.getStatut())));
    }
    
    @Test
    void testFindByName() throws DAOException {
        // Arrange
        channelDAO.create(createTestChannel("General Discussion", "Message"));
        channelDAO.create(createTestChannel("Team Meeting", "Vocal"));
        channelDAO.create(createTestChannel("General Updates", "Message"));
        
        // Act
        List<Channel> generalChannels = channelDAO.findByName("General");
        List<Channel> teamChannels = channelDAO.findByName("Team");
        
        // Assert
        assertEquals(2, generalChannels.size());
        assertEquals(1, teamChannels.size());
        assertTrue(generalChannels.stream().allMatch(c -> c.getNom().toLowerCase().contains("general")));
        assertTrue(teamChannels.stream().allMatch(c -> c.getNom().toLowerCase().contains("team")));
    }
    
    @Test
    void testFindUnlockedChannels() throws DAOException {
        // Arrange
        Channel unlockedChannel1 = createTestChannel("Unlocked Channel 1", "Message");
        unlockedChannel1.setLocked(false);
        channelDAO.create(unlockedChannel1);
        
        Channel lockedChannel = createTestChannel("Locked Channel", "Vocal");
        lockedChannel.setLocked(true);
        channelDAO.create(lockedChannel);
        
        Channel unlockedChannel2 = createTestChannel("Unlocked Channel 2", "Message");
        unlockedChannel2.setLocked(false);
        channelDAO.create(unlockedChannel2);
        
        // Act
        List<Channel> unlockedChannels = channelDAO.findUnlockedChannels();
        
        // Assert
        assertEquals(2, unlockedChannels.size());
        assertTrue(unlockedChannels.stream().allMatch(c -> !c.isLocked()));
    }
    
    @Test
    void testUpdateLockStatus() throws DAOException {
        // Arrange
        Channel channel = createTestChannel("Channel to Lock", "Message");
        channel.setLocked(false);
        Channel createdChannel = channelDAO.create(channel);
        
        // Act - Lock the channel
        boolean lockResult = channelDAO.updateLockStatus(createdChannel.getIdChannel(), true);
        
        // Assert
        assertTrue(lockResult);
        
        Optional<Channel> lockedChannel = channelDAO.findById(createdChannel.getIdChannel());
        assertTrue(lockedChannel.isPresent());
        assertTrue(lockedChannel.get().isLocked());
        
        // Act - Unlock the channel
        boolean unlockResult = channelDAO.updateLockStatus(createdChannel.getIdChannel(), false);
        
        // Assert
        assertTrue(unlockResult);
        
        Optional<Channel> unlockedChannel = channelDAO.findById(createdChannel.getIdChannel());
        assertTrue(unlockedChannel.isPresent());
        assertFalse(unlockedChannel.get().isLocked());
    }
    
    @Test
    void testUpdateLockStatusNotFound() throws DAOException {
        // Act
        boolean lockResult = channelDAO.updateLockStatus(99999, true);
        boolean unlockResult = channelDAO.updateLockStatus(99999, false);
        
        // Assert
        assertFalse(lockResult);
        assertFalse(unlockResult);
    }
    
    @Test
    void testCreateChannelWithNullOptionalFields() throws DAOException {
        // Arrange
        Channel channel = new Channel();
        channel.setNom("Channel with null fields");
        channel.setType("Message");
        channel.setStatut("Actif");
        channel.setLocked(false);
        // description and max_participants are null
        
        // Act
        Channel createdChannel = channelDAO.create(channel);
        
        // Assert
        assertNotNull(createdChannel);
        assertTrue(createdChannel.getIdChannel() > 0);
        assertNull(createdChannel.getDescription());
        assertNull(createdChannel.getMaxParticipants());
    }
    
    @Test
    void testCreateChannelWithMaxParticipants() throws DAOException {
        // Arrange
        Channel channel = createTestChannel("Channel with capacity", "Message");
        channel.setMaxParticipants(50);
        
        // Act
        Channel createdChannel = channelDAO.create(channel);
        
        // Assert
        assertNotNull(createdChannel);
        assertTrue(createdChannel.getIdChannel() > 0);
        assertEquals(50, createdChannel.getMaxParticipants().intValue());
    }
    
    @Test
    void testCreateVocalChannel() throws DAOException {
        // Arrange
        Channel channel = createTestChannel("Voice Room", "Vocal");
        channel.setMaxParticipants(10);
        channel.setDescription("Voice channel for team discussions");
        
        // Act
        Channel createdChannel = channelDAO.create(channel);
        
        // Assert
        assertNotNull(createdChannel);
        assertTrue(createdChannel.getIdChannel() > 0);
        assertEquals("Vocal", createdChannel.getType());
        assertEquals(10, createdChannel.getMaxParticipants().intValue());
        assertEquals("Voice channel for team discussions", createdChannel.getDescription());
    }
    
    @Test
    void testFindChannelsWithCapacity() throws DAOException {
        // Arrange
        Channel channel1 = createTestChannel("Channel 1", "Message");
        channel1.setMaxParticipants(100);
        channelDAO.create(channel1);
        
        Channel channel2 = createTestChannel("Channel 2", "Message");
        channel2.setMaxParticipants(null); // No limit
        channelDAO.create(channel2);
        
        Channel channel3 = createTestChannel("Channel 3", "Vocal");
        channel3.setMaxParticipants(50);
        channelDAO.create(channel3);
        
        // Act
        List<Channel> channelsWithCapacity = channelDAO.findChannelsWithCapacity();
        
        // Assert
        // All channels should have capacity since no messages are in the system yet
        assertEquals(3, channelsWithCapacity.size());
    }
    
    @Test
    void testCaseInsensitiveNameSearch() throws DAOException {
        // Arrange
        channelDAO.create(createTestChannel("Test Channel", "Message"));
        channelDAO.create(createTestChannel("test channel 2", "Vocal"));
        channelDAO.create(createTestChannel("TEST CHANNEL 3", "Message"));
        
        // Act
        List<Channel> lowerCaseSearch = channelDAO.findByName("test");
        List<Channel> upperCaseSearch = channelDAO.findByName("TEST");
        List<Channel> mixedCaseSearch = channelDAO.findByName("Test");
        
        // Assert
        assertEquals(3, lowerCaseSearch.size());
        assertEquals(3, upperCaseSearch.size());
        assertEquals(3, mixedCaseSearch.size());
    }
    
    // Helper method to create test channels
    private Channel createTestChannel(String name, String type) {
        Channel channel = new Channel();
        channel.setNom(name);
        channel.setType(type);
        channel.setDescription("Test description for " + name);
        channel.setStatut("Actif");
        channel.setMaxParticipants(50);
        channel.setLocked(false);
        return channel;
    }
}
