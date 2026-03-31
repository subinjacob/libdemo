# LibDemo - Library Management System

A Spring Boot REST API for managing books and authors in a library system. This application demonstrates best practices in building RESTful APIs with Spring Boot, including validation, exception handling, and comprehensive unit testing.

## 📋 Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Running Tests](#running-tests)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Sample Data](#sample-data)

## ✨ Features

- **Book Management**: Create, retrieve, and search books
- **Author Management**: Books are associated with authors
- **REST API**: Fully RESTful API with proper HTTP status codes
- **Input Validation**: Request validation with meaningful error messages
- **Exception Handling**: Global exception handler for consistent error responses
- **Unit Tests**: Comprehensive JUnit 5 and Mockito tests
- **H2 Database**: In-memory database for easy development and testing
- **Spring Data JPA**: Object-relational mapping with Hibernate

## 🛠 Tech Stack

- **Framework**: Spring Boot 3.5.13
- **Language**: Java 17
- **Build Tool**: Maven
- **Database**: H2 (In-Memory)
- **ORM**: Spring Data JPA / Hibernate
- **Testing**: JUnit 5, Mockito
- **Validation**: Jakarta Bean Validation
- **Utilities**: Lombok

### Dependencies

```xml
- Spring Boot Starter Data JPA
- Spring Boot Starter Validation
- Spring Boot Starter Web
- Spring Boot Starter Test
- H2 Database
- Lombok
```

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 17 or higher**: [Download Java](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.6.0 or higher**: [Download Maven](https://maven.apache.org/download.cgi)
- **Git** (optional): For cloning the repository

### Check Versions

```bash
java -version
mvn -version
```

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd libdemo
```

### 2. Install Dependencies

```bash
mvn clean install
```

This command will:
- Download all project dependencies
- Compile the source code
- Run tests
- Package the application

## ▶️ Running the Application

### Using Maven

```bash
mvn spring-boot:run
```

### Using Maven Wrapper (Windows)

```bash
mvnw.cmd spring-boot:run
```

### Using Maven Wrapper (Linux/macOS)

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

### Access H2 Console (Optional)

For debugging database issues, access the H2 console at:

```
http://localhost:8080/h2-console
```

**Credentials:**
- Driver Class: `org.h2.Driver`
- JDBC URL: `jdbc:h2:mem:testdb`
- User Name: `sa`
- Password: (leave empty)

## 📡 API Endpoints

### Base URL

```
http://localhost:8080/api/v1/books
```

### 1. Create a Book

**POST** `/api/v1/books`

Create a new book in the library.

**Request:**
```json
{
  "title": "The Great Gatsby",
  "author_id": 1
}
```

**Response:** `201 Created`
```json
{
  "book_id": 8,
  "title": "The Great Gatsby",
  "author": {
    "author_id": 1,
    "name": "J.K. Rowling"
  }
}
```

**Validation Errors:**
- `title` is required and cannot be blank
- `author_id` is required and cannot be null

### 2. Get Book by ID

**GET** `/api/v1/books/{id}`

Retrieve a specific book by its ID.

**Example Request:**
```
GET /api/v1/books/1
```

**Response:** `200 OK`
```json
{
  "book_id": 1,
  "title": "Harry Potter and the Philosophers Stone",
  "author": {
    "author_id": 1,
    "name": "J.K. Rowling"
  }
}
```

**Error Response:** `404 Not Found`
```json
{
  "timestamp": "2024-03-31T10:30:00",
  "status": 404,
  "message": "Book not found with id: 99"
}
```

### 3. Get All Books by Author

**GET** `/api/v1/books/{author_id}/author`

Retrieve all books written by a specific author.

**Example Request:**
```
GET /api/v1/books/1/author
```

**Response:** `200 OK`
```json
[
  {
    "book_id": 1,
    "title": "Harry Potter and the Philosophers Stone",
    "author": {
      "author_id": 1,
      "name": "J.K. Rowling"
    }
  },
  {
    "book_id": 2,
    "title": "Harry Potter and the Chamber of Secrets",
    "author": {
      "author_id": 1,
      "name": "J.K. Rowling"
    }
  }
]
```

## 🧪 Running Tests

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=BookControllerTest
```

### Run Tests with Coverage Report

```bash
mvn clean test jacoco:report
```

### Test Files

- **BookControllerTest**: Unit tests for the REST controller with MockMvc
- **LibdemoApplicationTests**: Spring Boot application context tests

#### Test Coverage

The `BookControllerTest` class includes tests for:

1. **testCreateBook**: Validates successful book creation with HTTP 201 status
2. **testGetBookById**: Retrieves a book and validates response structure
3. **testGetAllBooksByAuthorId**: Gets all books for an author and validates list
4. **testCreateBookWithInvalidData**: Tests validation error handling with HTTP 400 status

## 📂 Project Structure

```
libdemo/
├── src/
│   ├── main/
│   │   ├── java/com/libdemo/libdemo/
│   │   │   ├── LibdemoApplication.java          # Main Spring Boot class
│   │   │   ├── controller/
│   │   │   │   └── BookController.java          # REST endpoints
│   │   │   ├── service/
│   │   │   │   └── BookService.java             # Business logic
│   │   │   ├── repository/
│   │   │   │   ├── BookRepository.java          # Book data access
│   │   │   │   └── AuthorRepository.java        # Author data access
│   │   │   ├── model/
│   │   │   │   ├── Book.java                    # Book entity
│   │   │   │   └── Author.java                  # Author entity
│   │   │   ├── dto/
│   │   │   │   ├── BookRequestDto.java          # Request payload
│   │   │   │   ├── BookResponseDto.java         # Response payload
│   │   │   │   └── ErrorResponse.java           # Error response
│   │   │   └── exception/
│   │   │       ├── GlobalExceptionHandler.java  # Global exception handling
│   │   │       └── ResourceNotFoundException.java
│   │   └── resources/
│   │       ├── application.properties           # Configuration
│   │       └── data.sql                         # Sample data
│   └── test/
│       └── java/com/libdemo/libdemo/
│           ├── controller/
│           │   └── BookControllerTest.java      # Controller unit tests
│           └── LibdemoApplicationTests.java
├── pom.xml                                      # Maven configuration
├── README.md                                    # This file
└── mvnw / mvnw.cmd                             # Maven wrapper scripts
```

## ⚙️ Configuration

### Application Properties

Located in `src/main/resources/application.properties`

```properties
# Application Name
spring.application.name=libdemo

# H2 Database
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Server
server.port=8080
```

### Key Configuration Options

| Property | Value | Description |
|----------|-------|-------------|
| `spring.jpa.hibernate.ddl-auto` | `create-drop` | Automatically create/drop tables on startup/shutdown |
| `spring.jpa.show-sql` | `true` | Log SQL statements to console |
| `spring.h2.console.enabled` | `true` | Enable H2 web console for debugging |
| `server.port` | `8080` | Server port |

## 📊 Sample Data

The application includes pre-loaded sample data with:

### Authors

| ID | Name |
|----|------|
| 1 | J.K. Rowling |
| 2 | George R.R. Martin |
| 3 | J.R.R. Tolkien |

### Books

| ID | Title | Author ID |
|----|-------|-----------|
| 1 | Harry Potter and the Philosophers Stone | 1 |
| 2 | Harry Potter and the Chamber of Secrets | 1 |
| 3 | Harry Potter and the Prisoner of Azkaban | 1 |
| 4 | A Game of Thrones | 2 |
| 5 | A Clash of Kings | 2 |
| 6 | The Hobbit | 3 |
| 7 | The Fellowship of the Ring | 3 |

Data is loaded from `src/main/resources/data.sql` on application startup.

## 📝 Example Usage

### Using cURL

```bash
# Create a new book
curl -X POST http://localhost:8080/api/v1/books \
  -H "Content-Type: application/json" \
  -d '{"title": "New Book", "author_id": 1}'

# Get a book by ID
curl http://localhost:8080/api/v1/books/1

# Get all books by author
curl http://localhost:8080/api/v1/books/1/author
```

### Using Postman

1. Import the API endpoints into Postman
2. Use the provided cURL examples as reference
3. Test each endpoint with different payloads

### Using VS Code REST Client

Create a `requests.http` file:

```http
### Get Book by ID
GET http://localhost:8080/api/v1/books/1

### Create Book
POST http://localhost:8080/api/v1/books
Content-Type: application/json

{
  "title": "New Book",
  "author_id": 1
}

### Get Books by Author
GET http://localhost:8080/api/v1/books/1/author
```

## 🐛 Troubleshooting

### Port Already in Use

If port 8080 is already in use, change it in `application.properties`:

```properties
server.port=8081
```

### Database Connection Issues

- Ensure H2 driver is in the classpath
- Check `application.properties` database configuration
- Verify JDBC URL and credentials

### Test Failures

- Run `mvn clean test` to ensure clean test environment
- Check test logs for detailed error messages
- Verify all dependencies are installed: `mvn dependency:resolve`

## 📚 Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Guide](https://spring.io/projects/spring-data-jpa)
- [JUnit 5 Documentation](https://junit.org/junit5/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Write/update tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Author

- **Project**: LibDemo Library Management System
- **Version**: 0.0.1-SNAPSHOT

---

**Last Updated**: March 31, 2024

For questions or support, please open an issue in the repository.

