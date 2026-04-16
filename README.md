# SmartNexus - Java Collaboration Platform

A comprehensive Java application for managing meetings, messages, and channels following the structures outlined in the JDBC, JavaFX, and Unit Testing workshops.

## Project Structure

This project follows standard Maven structure with layered architecture:

```
src/
|-- main/
|   |-- java/
|   |   `-- com/smartnexus/
|   |       |-- entity/          # JPA-like entities
|   |       |-- dao/             # Data Access Objects
|   |       |-- dao/impl/        # DAO implementations
|   |       |-- service/         # Business logic layer
|   |       |-- service/impl/    # Service implementations
|   |       |-- ui/              # JavaFX UI components
|   |       `-- util/            # Utility classes
|   `-- resources/
|       |-- views/               # FXML view files
|       |-- styles/              # CSS stylesheets
|       `-- database.properties  # Database configuration
`-- test/
    `-- java/
        `-- com/smartnexus/
            |-- dao/             # DAO unit tests
            `-- service/         # Service unit tests
```

## Database Schema

The project implements CRUD operations for three main entities based on the provided database schema:

### Meeting Entity
- **Table**: `meeting`
- **Key Fields**: `id_meeting`, `titre`, `date_debut`, `duree`, `agenda`, `statut`, `google_meet_link`, `id_channel_vocal`, `id_channel_message`

### Message Entity
- **Table**: `message`
- **Key Fields**: `id_message`, `contenu`, `date_envoi`, `statut`, `visibility`, `attachment`, `attachment_type`, `id_channel`, `deleted_at`, `is_moderated`, `author_name`, `type`

### Channel Entity
- **Table**: `channel`
- **Key Fields**: `id_channel`, `nom`, `type`, `description`, `statut`, `max_participants`, `is_locked`

## Features

### DAO Layer
- **MeetingDAO**: Full CRUD operations with filtering by status, date range, and channel associations
- **MessageDAO**: Full CRUD operations with soft delete, moderation, and content filtering
- **ChannelDAO**: Full CRUD operations with type/status filtering and lock management

### Service Layer
- **MeetingService**: Business logic for meeting management, scheduling, and status updates
- **MessageService**: Business logic for message creation, moderation, and channel communication
- **ChannelService**: Business logic for channel management, locking, and capacity control

### JavaFX UI
- **Main Application**: Modern GUI with navigation sidebar and content area
- **Responsive Design**: Professional styling with CSS themes
- **Modular Views**: Separate views for meetings, messages, and channels

### Testing
- **Unit Tests**: Comprehensive test coverage for all DAO operations
- **Integration Tests**: TestContainers for database integration testing
- **Test Coverage**: CRUD operations, business validation, and edge cases

## Technology Stack

- **Java 17**: Modern Java features and syntax
- **JavaFX 17**: Rich client application framework
- **MySQL 8.0**: Database server with JDBC driver
- **Maven**: Build and dependency management
- **JUnit 5**: Unit testing framework
- **TestContainers**: Integration testing with Docker containers
- **SLF4J + Logback**: Logging framework

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher
- Docker (for running tests)

### Database Setup
1. Create a MySQL database named `smartnexus`
2. Import the provided SQL schema: `smartnexus (1).sql`
3. Update database credentials in `src/main/resources/database.properties`

### Building the Application
```bash
mvn clean compile
```

### Running Tests
```bash
mvn test
```

### Running the Application
```bash
mvn javafx:run
```

## Configuration

### Database Configuration
Edit `src/main/resources/database.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/smartnexus?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.username=your_username
db.password=your_password
db.driver=com.mysql.cj.jdbc.Driver
```

## Usage Examples

### Creating a Meeting
```java
MeetingService meetingService = new MeetingServiceImpl(new MeetingDAOImpl());
Meeting meeting = new Meeting();
meeting.setTitre("Team Standup");
meeting.setDateDebut(LocalDateTime.now().plusDays(1));
meeting.setDuree(30);
meeting.setStatut("Planifié");

Meeting createdMeeting = meetingService.createMeeting(meeting);
```

### Sending a Message
```java
MessageService messageService = new MessageServiceImpl(new MessageDAOImpl());
Message message = messageService.sendMessageToChannel(
    1, 
    "Hello team!", 
    "John Doe"
);
```

### Creating a Channel
```java
ChannelService channelService = new ChannelServiceImpl(new ChannelDAOImpl());
Channel channel = channelService.createMessageChannelForMeeting("Team Standup");
```

## Architecture Patterns

### Data Access Object (DAO) Pattern
- Separates data access logic from business logic
- Provides clean interface for database operations
- Supports multiple database implementations

### Service Layer Pattern
- Encapsulates business logic and validation
- Manages transactions and error handling
- Provides high-level operations for UI layer

### Dependency Injection
- Services receive DAO implementations through constructor
- Promotes loose coupling and testability
- Supports easy mocking for unit tests

## Testing Strategy

### Unit Testing
- Test all CRUD operations for each entity
- Validate business logic and error handling
- Use mocking for isolated testing

### Integration Testing
- TestContainers provides real MySQL instances
- Validates SQL queries and database interactions
- Ensures compatibility with target database

### Test Coverage
- DAO layer: 100% method coverage
- Service layer: Business logic validation
- Edge cases and error conditions

## Development Guidelines

### Code Quality
- Follow Java naming conventions
- Use meaningful variable and method names
- Add comprehensive Javadoc comments
- Implement proper exception handling

### Database Best Practices
- Use prepared statements to prevent SQL injection
- Implement proper connection management
- Handle NULL values appropriately
- Use transactions for data consistency

### UI Design
- Follow JavaFX best practices
- Implement responsive layouts
- Provide user feedback for operations
- Handle user input validation

## Future Enhancements

### Planned Features
- Real-time messaging with WebSocket
- File attachment support
- Meeting recording capabilities
- Advanced search and filtering
- User authentication and authorization
- REST API for external integration

### Technical Improvements
- Spring Boot integration
- Microservices architecture
- NoSQL database support
- Cloud deployment options
- Performance optimization
- Caching mechanisms

## Troubleshooting

### Common Issues
1. **Database Connection**: Ensure MySQL is running and credentials are correct
2. **JavaFX Setup**: Verify JavaFX modules are properly configured
3. **Test Failures**: Check Docker is running for TestContainers
4. **Build Errors**: Verify Maven dependencies and Java version

### Debug Tips
- Check application logs for detailed error messages
- Use database logs to verify SQL operations
- Enable debug logging for troubleshooting
- Run tests individually to isolate issues

## Contributing

1. Fork the repository
2. Create a feature branch
3. Implement changes with tests
4. Ensure all tests pass
5. Submit a pull request

## License

This project is for educational purposes following the workshop materials.
