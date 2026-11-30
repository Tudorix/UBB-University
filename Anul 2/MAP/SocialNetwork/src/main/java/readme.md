# Social Network

A Java-based social network application developed for the Advanced Programming Methods (MAP) course at Babeș-Bolyai University.

## Features

- User management (add, edit, delete).
- Friendship management.
- Sending, accepting and rejecting friend requests.
- Prevention of duplicate friend requests.
- Paginated user and friendship tables.
- Automatic GUI updates using the Observer pattern.
- Persistent data storage using PostgreSQL.

## Architecture

The application follows a layered architecture:

- **Domain** – entities and data models.
- **Repository** – data persistence and database operations.
- **Service** – business logic.
- **Validator** – entity validation.
- **GUI** – JavaFX controllers and FXML views.

## Programming Concepts

- Object-Oriented Programming (OOP)
- SOLID principles
- Observer Pattern
- Factory Pattern
- Dependency Injection
- Generics
- Lambda Expressions and Streams
- Exception Handling
- Pagination

## Technologies

- Java 21
- JavaFX
- FXML
- PostgreSQL
- JDBC
- Gradle

## Running the Application

Configure the database connection in `config.properties`, initialize the PostgreSQL database using the SQL script and run the application through Gradle.

# JavaFX and Friend Requests

## Implemented Features

- Replaced the console UI with a JavaFX graphical interface.
- User management through paginated tables.
- Separate windows for adding and editing users.
- Paginated friendship list.
- Sending, accepting and rejecting friend requests.
- Prevention of duplicate requests and requests between existing friends.
- Automatic friendship creation upon request acceptance.
- Persistent friend request storage using PostgreSQL.

## Concepts Used

- JavaFX and FXML
- Observer Design Pattern
- ObservableList
- Event Handling
- Entity Validation
- JDBC Persistence
- Exception Handling

The existing layered architecture was preserved, keeping the graphical interface separate from business logic and data persistence.