# 📝 ToDo REST API

A production-ready RESTful API for task management, built with Spring Boot 4 and Java 21. The project follows Hexagonal Architecture principles, focusing on clean code, maintainability, and modern DevOps practices.

## 🚀 Features

- Full CRUD Operations: Create, read, update, and delete tasks.
- Pagination & Sorting: Built-in pagination with stable sorting (by createdAt and id).
- Dynamic Filtering: Filter tasks by status (e.g., ?status=TODO).
- Partial Updates (PATCH): Update specific fields without overwriting the whole entity.
- Global Exception Handling: Centralized error handling returning clear JSON responses.
- Data Validation: Request validation using @Valid.
- Database Migrations: Schema versioning managed by Flyway.
- Interactive API Docs: Self-documenting API via Swagger UI.
- Unit Tests: Core business logic covered with JUnit 5 and Mockito.
- Fully Containerized: Ready to run anywhere with Docker.

## 🛠 Tech Stack

- Language: Java 21
- Framework: Spring Boot 4 (Web, Data JPA, Validation)
- Database: PostgreSQL 16
- Migrations: Flyway
- Build Tool: Gradle (Kotlin DSL)
- Testing: JUnit 5, Mockito
- Documentation: Swagger / OpenAPI 3
- Containerization: Docker & Docker Compose

## 📂 Architecture

The project follows Hexagonal Architecture (Ports and Adapters):

- domain — Core business logic. Models (Task), service interfaces, and repository ports.
- datasource — Infrastructure layer. JPA entities (TaskEntity), Spring Data repositories, and mappers.
- web — API layer. REST Controllers (TaskController), DTOs, and web mappers.

## 🏃‍♂️ How to Run

### 1. Database & Application Setup (Docker)

The easiest way to run the full stack is using Docker Compose.

Create a .env file in the root of the project (next to compose.yml) to securely store your credentials:

POSTGRES_DB=postgres
POSTGRES_USER=postgres
POSTGRES_PASSWORD=your_secure_password

Start the application:

docker compose up -d --build

The API will be available at: http://localhost:8080
Swagger UI will be available at: http://localhost:8080/swagger-ui.html

### 2. Local Development (Without Docker for App)

If you want to run the app locally, start only the database container:

docker compose up -d db

Then create application-local.properties in src/main/resources/ and add:

- spring.datasource.url=jdbc:postgresql://localhost:5433/postgres
- spring.datasource.username=postgres
- spring.datasource.password=your_secure_password

Run the app: ./gradlew bootRun

## 📡 API Endpoints

### Tasks (/tasks)

- POST /tasks — Create a new task.
- GET /tasks — Get a paginated list of tasks (supports ?status=, ?page=, ?size=).
- GET /tasks/{id} — Get a task by its ID.
- PATCH /tasks/{id} — Partially update a task (title and/or description).
- PATCH /tasks/{id}/status — Update task status (useful for drag-and-drop UI).
- DELETE /tasks/{id} — Delete a task.

## 🧪 Testing

The project is covered with unit tests for the domain model and service layer using Mockito.

Run the tests: ./gradlew test