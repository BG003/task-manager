# 📋 Task Management System

A **production-style REST API** built with **Java 17 + Spring Boot 3 + MySQL**.  
This project demonstrates clean layered architecture, proper REST design, Bean Validation, centralised exception handling, and JUnit 5 unit tests.

---

## 🏗️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Build Tool | Maven |
| ORM | Spring Data JPA / Hibernate |
| Database | MySQL 8+ |
| Validation | Jakarta Bean Validation |
| Mapping | Manual mapper (MapStruct-ready) |
| Testing | JUnit 5 + Mockito + MockMvc |
| Logging | SLF4J + Logback |

---

## 📁 Project Structure

```
task-management-system/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/taskmanager/
    │   │   ├── TaskManagementSystemApplication.java   ← Entry point
    │   │   ├── config/
    │   │   │   └── WebConfig.java                     ← CORS config
    │   │   ├── controller/
    │   │   │   └── TaskController.java                ← HTTP layer
    │   │   ├── service/
    │   │   │   ├── TaskService.java                   ← Interface
    │   │   │   └── impl/
    │   │   │       └── TaskServiceImpl.java           ← Business logic
    │   │   ├── repository/
    │   │   │   └── TaskRepository.java                ← Data access
    │   │   ├── entity/
    │   │   │   └── Task.java                          ← JPA entity
    │   │   ├── dto/
    │   │   │   ├── request/
    │   │   │   │   ├── CreateTaskRequest.java
    │   │   │   │   └── UpdateTaskRequest.java
    │   │   │   └── response/
    │   │   │       ├── TaskResponse.java
    │   │   │       └── ApiResponse.java               ← Generic wrapper
    │   │   ├── mapper/
    │   │   │   └── TaskMapper.java                    ← Entity ↔ DTO
    │   │   ├── exception/
    │   │   │   ├── GlobalExceptionHandler.java        ← @RestControllerAdvice
    │   │   │   ├── TaskNotFoundException.java
    │   │   │   ├── InvalidTaskOperationException.java
    │   │   │   └── ErrorResponse.java
    │   │   └── enums/
    │   │       ├── TaskStatus.java                    ← PENDING, IN_PROGRESS, COMPLETED
    │   │       └── TaskPriority.java                  ← LOW, MEDIUM, HIGH
    │   └── resources/
    │       ├── application.properties
    │       ├── application-test.properties
    │       └── schema.sql                             ← MySQL setup script
    └── test/
        └── java/com/taskmanager/
            ├── service/TaskServiceTest.java           ← Unit tests
            └── controller/TaskControllerTest.java     ← Web layer tests
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8+

### 1. Set up the database
```sql
-- Run schema.sql in MySQL Workbench or terminal
mysql -u root -p < src/main/resources/schema.sql
```

### 2. Configure credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/task_management_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```
Or set environment variables:
```bash
export DB_USERNAME=root
export DB_PASSWORD=secret
```

### 3. Run the application
```bash
mvn spring-boot:run
```
The server starts at `http://localhost:8080/api`

### 4. Run tests
```bash
mvn test
```

---

## 📡 API Endpoints

Base URL: `http://localhost:8080/api`

| Method | Endpoint | Description | Status |
|--------|----------|-------------|--------|
| `POST` | `/tasks` | Create a task | 201 |
| `GET` | `/tasks` | Get all tasks | 200 |
| `GET` | `/tasks?status=PENDING` | Filter by status | 200 |
| `GET` | `/tasks?priority=HIGH` | Filter by priority | 200 |
| `GET` | `/tasks?status=PENDING&priority=HIGH` | Filter by both | 200 |
| `GET` | `/tasks/{id}` | Get task by ID | 200 |
| `PUT` | `/tasks/{id}` | Update task | 200 |
| `DELETE` | `/tasks/{id}` | Delete task | 204 |
| `PATCH` | `/tasks/{id}/complete` | Mark as completed | 200 |
| `PATCH` | `/tasks/{id}/priority?priority=HIGH` | Set priority | 200 |

---

## 📦 Example Requests & Responses

### ✅ Create a Task — `POST /api/tasks`

**Request:**
```json
{
  "title": "Implement login feature",
  "description": "JWT-based authentication for the API",
  "priority": "HIGH",
  "dueDate": "2025-03-01"
}
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "Task created successfully",
  "data": {
    "id": 1,
    "title": "Implement login feature",
    "description": "JWT-based authentication for the API",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2025-03-01",
    "createdAt": "2025-01-15T10:30:00",
    "updatedAt": "2025-01-15T10:30:00"
  },
  "timestamp": "2025-01-15T10:30:00"
}
```

---

### 📋 Get All Tasks — `GET /api/tasks`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Tasks retrieved successfully",
  "data": [
    {
      "id": 1,
      "title": "Implement login feature",
      "status": "PENDING",
      "priority": "HIGH",
      "dueDate": "2025-03-01"
    },
    {
      "id": 2,
      "title": "Write unit tests",
      "status": "IN_PROGRESS",
      "priority": "MEDIUM",
      "dueDate": "2025-03-10"
    }
  ],
  "timestamp": "2025-01-15T10:30:00"
}
```

---

### ✏️ Update a Task — `PUT /api/tasks/1`

**Request:**
```json
{
  "title": "Implement login + refresh token",
  "status": "IN_PROGRESS",
  "priority": "HIGH"
}
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Task updated successfully",
  "data": {
    "id": 1,
    "title": "Implement login + refresh token",
    "status": "IN_PROGRESS",
    "priority": "HIGH",
    "updatedAt": "2025-01-16T09:00:00"
  }
}
```

---

### ✔️ Mark as Completed — `PATCH /api/tasks/1/complete`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Task marked as completed",
  "data": {
    "id": 1,
    "title": "Implement login feature",
    "status": "COMPLETED",
    "updatedAt": "2025-01-16T11:00:00"
  }
}
```

---

### ❌ Task Not Found — `GET /api/tasks/999`

**Response (404 Not Found):**
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Task not found with id: 999",
  "path": "/api/tasks/999",
  "timestamp": "2025-01-15T10:30:00"
}
```

---

### ⚠️ Validation Error — `POST /api/tasks` (empty title)

**Response (400 Bad Request):**
```json
{
  "status": 400,
  "error": "Validation Failed",
  "message": "Input validation failed. Check 'validationErrors' for details.",
  "validationErrors": {
    "title": "Title is required"
  },
  "timestamp": "2025-01-15T10:30:00"
}
```

---

## 🧱 Architecture Overview

```
HTTP Request
     │
     ▼
┌─────────────────────┐
│   TaskController    │  ← Receives request, validates, delegates
│   (@RestController) │
└────────┬────────────┘
         │ calls
         ▼
┌─────────────────────┐
│   TaskService       │  ← Business rules and logic live here
│   (Interface + Impl)│
└────────┬────────────┘
         │ calls
         ▼
┌─────────────────────┐
│  TaskRepository     │  ← Spring Data JPA — talks to MySQL
│  (JpaRepository)    │
└────────┬────────────┘
         │ reads/writes
         ▼
┌─────────────────────┐
│    MySQL Database   │  ← tasks table
└─────────────────────┘

Cross-cutting:
  TaskMapper             ← Entity ↔ DTO conversion
  GlobalExceptionHandler ← Catches all exceptions → clean JSON errors
```

---

## 🔒 Business Rules

| Rule | Enforced in |
|------|-------------|
| Task title is required (min 3, max 255 chars) | `CreateTaskRequest` validation |
| Due date must be in the future | `@Future` annotation |
| Cannot update a COMPLETED task | `TaskServiceImpl.updateTask()` |
| Cannot mark an already COMPLETED task | `TaskServiceImpl.markAsCompleted()` |
| Default status = PENDING on creation | `Task` entity `@Builder.Default` |
| Default priority = MEDIUM on creation | `Task` entity `@Builder.Default` |

---

## 🧪 Running Tests

```bash
# All tests
mvn test

# Only unit tests
mvn test -Dtest="TaskServiceTest"

# Only controller tests
mvn test -Dtest="TaskControllerTest"

# With test coverage report
mvn test jacoco:report
```

---

## 📈 Potential Enhancements

- [ ] Spring Security + JWT authentication
- [ ] Pagination (`Pageable`) for large task lists
- [ ] Flyway/Liquibase for database migrations
- [ ] Swagger / OpenAPI documentation (`springdoc-openapi`)
- [ ] Redis caching for read-heavy endpoints
- [ ] Docker + Docker Compose setup
- [ ] GitHub Actions CI/CD pipeline
- [ ] User management (assign tasks to users)

---

## 👨‍💻 Author

Built as a production-style Spring Boot learning project.  
Feel free to fork, extend, and improve!
