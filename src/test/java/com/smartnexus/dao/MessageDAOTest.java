package com.smartnexus.dao;

import com.smartnexus.dao.impl.MessageDAOImpl;
import com.smartnexus.entity.Message;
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
 * Unit tests for MessageDAO implementation.
 * Uses TestContainers for integration testing with MySQL.
 */
@Testcontainers
class MessageDAOTest {
    
    @Container
    private static final MySQLContainer<?> mysql = new MySQLContainer<>(DockerImageName.parse("mysql:8.0"))
            .withDatabaseName("smartnexus_test")
            .withUsername("test")
            .withPassword("test");
    
    private MessageDAO messageDAO;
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
        messageDAO = new MessageDAOImpl();
        
        createTestTable();
    }
    
    @AfterEach
    void tearDown() throws Exception {
        cleanupTestData();
    }
    
    private void createTestTable() throws Exception {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS message (
                id_message INT AUTO_INCREMENT PRIMARY KEY,
                contenu LONGTEXT NOT NULL,
                date_envoi DATETIME NOT NULL,
                statut VARCHAR(20) NOT NULL,
                visibility VARCHAR(20) NOT NULL,
                attachment VARCHAR(255),
                attachment_type VARCHAR(50),
                id_channel INT NOT NULL,
                deleted_at DATETIME,
                is_moderated TINYINT(4) NOT NULL,
                author_name VARCHAR(100),
                type VARCHAR(20) NOT NULL DEFAULT 'user'
            )
            """;
        
        try (var connection = dbConnection.getConnection();
             var statement = connection.createStatement()) {
            statement.execute(createTableSQL);
        }
    }
    
    private void cleanupTestData() throws Exception {
        String cleanupSQL = "DELETE FROM message";
        try (var connection = dbConnection.getConnection();
             var statement = connection.createStatement()) {
            statement.execute(cleanupSQL);
        }
    }
    
    @Test
    void testCreateMessage() throws DAOException {
        // Arrange
        Message message = createTestMessage("Test message", "Test Author");
        
        // Act
        Message createdMessage = messageDAO.create(message);
        
        // Assert
        assertNotNull(createdMessage);
        assertTrue(createdMessage.getIdMessage() > 0);
        assertEquals(message.getContenu(), createdMessage.getContenu());
        assertEquals(message.getAuthorName(), createdMessage.getAuthorName());
        assertEquals(message.getIdChannel(), createdMessage.getIdChannel());
        assertEquals(message.getType(), createdMessage.getType());
    }
    
    @Test
    void testFindById() throws DAOException {
        // Arrange
        Message message = createTestMessage("Find test message", "Find Author");
        Message createdMessage = messageDAO.create(message);
        
        // Act
        Optional<Message> foundMessage = messageDAO.findById(createdMessage.getIdMessage());
        
        // Assert
        assertTrue(foundMessage.isPresent());
        assertEquals(createdMessage.getIdMessage(), foundMessage.get().getIdMessage());
        assertEquals(createdMessage.getContenu(), foundMessage.get().getContenu());
    }
    
    @Test
    void testFindByIdNotFound() throws DAOException {
        // Act
        Optional<Message> foundMessage = messageDAO.findById(99999);
        
        // Assert
        assertFalse(foundMessage.isPresent());
    }
    
    @Test
    void testFindAll() throws DAOException {
        // Arrange
        messageDAO.create(createTestMessage("Message 1", "Author 1"));
        messageDAO.create(createTestMessage("Message 2", "Author 2"));
        messageDAO.create(createTestMessage("Message 3", "Author 3"));
        
        // Act
        List<Message> messages = messageDAO.findAll();
        
        // Assert
        assertEquals(3, messages.size());
        assertTrue(messages.stream().anyMatch(m -> "Message 1".equals(m.getContenu())));
        assertTrue(messages.stream().anyMatch(m -> "Message 2".equals(m.getContenu())));
        assertTrue(messages.stream().anyMatch(m -> "Message 3".equals(m.getContenu())));
    }
    
    @Test
    void testUpdateMessage() throws DAOException {
        // Arrange
        Message message = createTestMessage("Original message", "Original Author");
        Message createdMessage = messageDAO.create(message);
        
        // Act
        createdMessage.setContenu("Updated message content");
        createdMessage.setStatut("Hidden");
        boolean updateResult = messageDAO.update(createdMessage);
        
        // Assert
        assertTrue(updateResult);
        
        Optional<Message> updatedMessage = messageDAO.findById(createdMessage.getIdMessage());
        assertTrue(updatedMessage.isPresent());
        assertEquals("Updated message content", updatedMessage.get().getContenu());
        assertEquals("Hidden", updatedMessage.get().getStatut());
    }
    
    @Test
    void testUpdateMessageNotFound() throws DAOException {
        // Arrange
        Message message = createTestMessage("Non-existent message", "Non-existent Author");
        message.setIdMessage(99999);
        
        // Act
        boolean updateResult = messageDAO.update(message);
        
        // Assert
        assertFalse(updateResult);
    }
    
    @Test
    void testDeleteMessage() throws DAOException {
        // Arrange
        Message message = createTestMessage("Message to delete", "Delete Author");
        Message createdMessage = messageDAO.create(message);
        
        // Act
        boolean deleteResult = messageDAO.delete(createdMessage.getIdMessage());
        
        // Assert
        assertTrue(deleteResult);
        
        Optional<Message> deletedMessage = messageDAO.findById(createdMessage.getIdMessage());
        assertFalse(deletedMessage.isPresent());
    }
    
    @Test
    void testDeleteMessageNotFound() throws DAOException {
        // Act
        boolean deleteResult = messageDAO.delete(99999);
        
        // Assert
        assertFalse(deleteResult);
    }
    
    @Test
    void testFindByChannel() throws DAOException {
        // Arrange
        messageDAO.create(createTestMessage("Channel 1 Message 1", "Author 1", 1));
        messageDAO.create(createTestMessage("Channel 1 Message 2", "Author 2", 1));
        messageDAO.create(createTestMessage("Channel 2 Message", "Author 3", 2));
        
        // Act
        List<Message> channel1Messages = messageDAO.findByChannel(1);
        List<Message> channel2Messages = messageDAO.findByChannel(2);
        
        // Assert
        assertEquals(2, channel1Messages.size());
        assertEquals(1, channel2Messages.size());
        assertTrue(channel1Messages.stream().allMatch(m -> m.getIdChannel() == 1));
        assertTrue(channel2Messages.stream().allMatch(m -> m.getIdChannel() == 2));
    }
    
    @Test
    void testFindByAuthor() throws DAOException {
        // Arrange
        messageDAO.create(createTestMessage("Author 1 Message 1", "John Doe"));
        messageDAO.create(createTestMessage("Author 1 Message 2", "John Doe"));
        messageDAO.create(createTestMessage("Author 2 Message", "Jane Smith"));
        
        // Act
        List<Message> johnDoeMessages = messageDAO.findByAuthor("John Doe");
        List<Message> janeSmithMessages = messageDAO.findByAuthor("Jane Smith");
        
        // Assert
        assertEquals(2, johnDoeMessages.size());
        assertEquals(1, janeSmithMessages.size());
        assertTrue(johnDoeMessages.stream().allMatch(m -> "John Doe".equals(m.getAuthorName())));
        assertTrue(janeSmithMessages.stream().allMatch(m -> "Jane Smith".equals(m.getAuthorName())));
    }
    
    @Test
    void testFindByStatus() throws DAOException {
        // Arrange
        Message message1 = createTestMessage("Visible message", "Author 1");
        message1.setStatut("Visible");
        messageDAO.create(message1);
        
        Message message2 = createTestMessage("Hidden message", "Author 2");
        message2.setStatut("Hidden");
        messageDAO.create(message2);
        
        Message message3 = createTestMessage("Another visible message", "Author 3");
        message3.setStatut("Visible");
        messageDAO.create(message3);
        
        // Act
        List<Message> visibleMessages = messageDAO.findByStatus("Visible");
        List<Message> hiddenMessages = messageDAO.findByStatus("Hidden");
        
        // Assert
        assertEquals(2, visibleMessages.size());
        assertEquals(1, hiddenMessages.size());
        assertTrue(visibleMessages.stream().allMatch(m -> "Visible".equals(m.getStatut())));
        assertTrue(hiddenMessages.stream().allMatch(m -> "Hidden".equals(m.getStatut())));
    }
    
    @Test
    void testFindByVisibility() throws DAOException {
        // Arrange
        Message message1 = createTestMessage("Public message", "Author 1");
        message1.setVisibility("public");
        messageDAO.create(message1);
        
        Message message2 = createTestMessage("Private message", "Author 2");
        message2.setVisibility("private");
        messageDAO.create(message2);
        
        // Act
        List<Message> publicMessages = messageDAO.findByVisibility("public");
        List<Message> privateMessages = messageDAO.findByVisibility("private");
        
        // Assert
        assertEquals(1, publicMessages.size());
        assertEquals(1, privateMessages.size());
        assertTrue(publicMessages.stream().allMatch(m -> "public".equals(m.getVisibility())));
        assertTrue(privateMessages.stream().allMatch(m -> "private".equals(m.getVisibility())));
    }
    
    @Test
    void testFindByDateRange() throws DAOException {
        // Arrange
        LocalDateTime baseDate = LocalDateTime.now();
        
        Message message1 = createTestMessage("Early message", "Author 1");
        message1.setDateEnvoi(baseDate.minusDays(2));
        messageDAO.create(message1);
        
        Message message2 = createTestMessage("Today message", "Author 2");
        message2.setDateEnvoi(baseDate);
        messageDAO.create(message2);
        
        Message message3 = createTestMessage("Future message", "Author 3");
        message3.setDateEnvoi(baseDate.plusDays(2));
        messageDAO.create(message3);
        
        // Act
        List<Message> messagesInRange = messageDAO.findByDateRange(
            baseDate.minusDays(1), baseDate.plusDays(1)
        );
        
        // Assert
        assertEquals(1, messagesInRange.size());
        assertEquals("Today message", messagesInRange.get(0).getContenu());
    }
    
    @Test
    void testFindModeratedMessages() throws DAOException {
        // Arrange
        Message message1 = createTestMessage("Moderated message", "Author 1");
        message1.setModerated(true);
        messageDAO.create(message1);
        
        Message message2 = createTestMessage("Normal message", "Author 2");
        message2.setModerated(false);
        messageDAO.create(message2);
        
        Message message3 = createTestMessage("Another moderated message", "Author 3");
        message3.setModerated(true);
        messageDAO.create(message3);
        
        // Act
        List<Message> moderatedMessages = messageDAO.findModeratedMessages();
        
        // Assert
        assertEquals(2, moderatedMessages.size());
        assertTrue(moderatedMessages.stream().allMatch(Message::isModerated));
    }
    
    @Test
    void testSoftDelete() throws DAOException {
        // Arrange
        Message message = createTestMessage("Message to soft delete", "Delete Author");
        Message createdMessage = messageDAO.create(message);
        
        // Act
        boolean softDeleteResult = messageDAO.softDelete(createdMessage.getIdMessage());
        
        // Assert
        assertTrue(softDeleteResult);
        
        Optional<Message> softDeletedMessage = messageDAO.findById(createdMessage.getIdMessage());
        assertTrue(softDeletedMessage.isPresent());
        assertNotNull(softDeletedMessage.get().getDeletedAt());
    }
    
    @Test
    void testSoftDeleteNotFound() throws DAOException {
        // Act
        boolean softDeleteResult = messageDAO.softDelete(99999);
        
        // Assert
        assertFalse(softDeleteResult);
    }
    
    @Test
    void testCreateMessageWithAttachments() throws DAOException {
        // Arrange
        Message message = createTestMessage("Message with attachment", "Attachment Author");
        message.setAttachment("document.pdf");
        message.setAttachmentType("application/pdf");
        
        // Act
        Message createdMessage = messageDAO.create(message);
        
        // Assert
        assertNotNull(createdMessage);
        assertTrue(createdMessage.getIdMessage() > 0);
        assertEquals("document.pdf", createdMessage.getAttachment());
        assertEquals("application/pdf", createdMessage.getAttachmentType());
    }
    
    @Test
    void testCreateMessageWithNullOptionalFields() throws DAOException {
        // Arrange
        Message message = new Message();
        message.setContenu("Message with null optional fields");
        message.setDateEnvoi(LocalDateTime.now());
        message.setStatut("Visible");
        message.setVisibility("public");
        message.setIdChannel(1);
        message.setDeletedAt(null);
        message.setModerated(false);
        message.setAuthorName("Test Author");
        message.setType("user");
        // attachment and attachment_type are null
        
        // Act
        Message createdMessage = messageDAO.create(message);
        
        // Assert
        assertNotNull(createdMessage);
        assertTrue(createdMessage.getIdMessage() > 0);
        assertNull(createdMessage.getAttachment());
        assertNull(createdMessage.getAttachmentType());
        assertNull(createdMessage.getDeletedAt());
    }
    
    // Helper method to create test messages
    private Message createTestMessage(String content, String authorName) {
        return createTestMessage(content, authorName, 1);
    }
    
    private Message createTestMessage(String content, String authorName, int channelId) {
        Message message = new Message();
        message.setContenu(content);
        message.setDateEnvoi(LocalDateTime.now());
        message.setStatut("Visible");
        message.setVisibility("public");
        message.setIdChannel(channelId);
        message.setDeletedAt(null);
        message.setModerated(false);
        message.setAuthorName(authorName);
        message.setType("user");
        return message;
    }
}
