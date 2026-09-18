# SmartNexus

SmartNexus is a Java collaboration platform for managing meetings, channels, messages, polls, and shared team activity. The project provides both a JavaFX desktop application and a Spring Boot web interface backed by MySQL through JDBC.

## Features

- Meeting management with scheduling, agendas, statuses, and channel associations.
- Channel management for message and voice collaboration spaces.
- Message management with moderation, visibility, attachments, and soft deletion support.
- Poll and calendar views in the web interface.
- Layered architecture with entities, DAOs, services, and UI/web controllers.
- JavaFX desktop interface with FXML views and themed CSS.
- Spring Boot and Thymeleaf web interface.
- Unit and database integration tests using JUnit 5 and Testcontainers.

## Technology Stack

- Java 17
- Maven
- JavaFX 17
- Spring Boot 3.2
- Thymeleaf
- MySQL 8
- JDBC
- JUnit 5
- Testcontainers
- SLF4J and Logback

## Project Structure

```text
src/
├── main/
│   ├── java/com/smartnexus/
│   │   ├── dao/             # Data access interfaces and implementations
│   │   ├── entity/          # Domain entities
│   │   ├── service/         # Business services and implementations
│   │   ├── ui/              # JavaFX application and controllers
│   │   ├── util/            # JDBC and database utilities
│   │   └── web/             # Spring Boot application and web controllers
│   └── resources/
│       ├── views/            # JavaFX FXML views
│       ├── styles/           # JavaFX stylesheets
│       ├── templates/        # Thymeleaf pages
│       ├── static/           # Web CSS and JavaScript assets
│       ├── schema/           # Database helper SQL scripts
│       ├── database.properties
│       └── application.properties
└── test/
    └── java/com/smartnexus/  # DAO and integration tests
```

## Main Entry Points

### Desktop application

The JavaFX application starts from:

```text
com.smartnexus.ui.SmartNexusApp
```

Run it with:

```bash
mvn javafx:run
```

### Web application

The Spring Boot application starts from:

```text
com.smartnexus.web.SmartNexusWebApplication
```

Run it with:

```bash
mvn spring-boot:run
```

The default web server port is `8085`, configured in `src/main/resources/application.properties`.

Available web pages include:

| Route | Description |
|---|---|
| `/` | Dashboard |
| `/dashboard` | Dashboard |
| `/calendar` | Calendar |
| `/channels` | Channel list |
| `/meetings` | Meeting list |
| `/polls` | Poll list |

## Prerequisites

- JDK 17 or later
- Maven 3.6 or later
- MySQL 8.0 or later
- Docker Desktop, required for Testcontainers integration tests

## Database Setup

1. Create a MySQL database named `smartnexus`.
2. Import the provided `smartnexus (1).sql` dump, or apply the helper script at `src/main/resources/schema/tables_check.sql` when only the core meeting, message, and channel tables are required.
3. Update `src/main/resources/database.properties` with your local credentials:

```properties
db.url=jdbc:mysql://localhost:3306/smartnexus?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.username=root
db.password=
db.driver=com.mysql.cj.jdbc.Driver
```

Do not commit production credentials. Use a local configuration or environment-specific secret management for deployed environments.

## Build and Test

Compile the application:

```bash
mvn clean compile
```

Run the test suite:

```bash
mvn test
```

The DAO integration tests use a MySQL 8 Testcontainer, so Docker must be running before executing them.

## Configuration Files

- `pom.xml`: Maven dependencies, Java version, JavaFX plugin, and build configuration.
- `src/main/resources/database.properties`: JDBC connection settings.
- `src/main/resources/application.properties`: Spring Boot web configuration.
- `src/main/resources/application-web.properties`: Optional web-specific configuration.

## Architecture

The application follows a layered design:

- **Entities** model the domain objects.
- **DAOs** encapsulate JDBC queries and persistence operations.
- **Services** contain business rules and coordinate data access.
- **JavaFX UI** provides the desktop experience through FXML controllers.
- **Web controllers** expose server-rendered Thymeleaf pages.

## Development

1. Clone the repository.
2. Configure MySQL and `database.properties`.
3. Run `mvn clean compile`.
4. Start either the desktop application with `mvn javafx:run` or the web application with `mvn spring-boot:run`.
5. Run `mvn test` before submitting changes.

## License

This project is developed for educational and collaborative application development purposes.
