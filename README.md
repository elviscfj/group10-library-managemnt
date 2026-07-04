# Library Management System

A RESTful API for managing a library's book catalogue. It supports creating, retrieving, updating, and deleting book records. Read operations are public, while write operations (create, update, delete) require authentication.

## Tech Stack

- **Java 21**
- **Spring Boot 3.5.16** (Spring Web)
- **Maven** (via the `./mvnw` wrapper)
- **JUnit 5** + Spring MockMvc for testing

## Getting Started

### Prerequisites
- JDK 21 or newer

### Run the application
```bash
./mvnw spring-boot:run
```
The API starts on <http://localhost:8080>.

### Run the tests
```bash
./mvnw test
```

### Build a runnable JAR
```bash
./mvnw clean package
java -jar target/library-management-0.0.1-SNAPSHOT.jar
```

## API Endpoints

| Method | Endpoint | Description | Auth |
|---|---|---|---|
| GET | `/` | Service health / info | Public |
| GET | `/api/books` | Retrieve all books | Public |
| POST | `/api/books` | Create a new book | Required |
| PUT | `/api/books/{id}` | Update a book | Required |
| DELETE | `/api/books/{id}` | Delete a book | Required |

Example:
```bash
curl http://localhost:8080/api/books
```

## Project Structure
```
src/
├── main/
│   ├── java/com/group10/
│   │   ├── Application.java        # Spring Boot entry point
│   │   └── HomeController.java     # REST endpoints
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/group10/
        ├── ApplicationTests.java
        └── HomeControllerTest.java
```
