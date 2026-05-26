# ReleaseTrack - Release Management System

ReleaseTrack is a lightweight, robust release tracking and coordination platform. It enables development teams to manage application release cycles, assign tasks, log database backups, and display aggregated health metrics on an interactive dashboard.

---

## 🛠️ Technology Stack

*   **Language**: Java 17
*   **Framework**: Spring Boot 3.x / 4.x
*   **Data Access**: Spring Data JPA & Hibernate
*   **Database**: MySQL (Database: `releasetrack_db`)
*   **Validation**: Jakarta Bean Validation
*   **Utilities**: Lombok

---

## ✨ Features

*   **User Management**: Role-based tracking (Admin, Developer, QA) with simple plain-text authentication.
*   **Release Management**: Complete CRUD operations for releases, tracking version numbers, descriptions, targets, and dates. Includes name searching.
*   **Task Management**: Assign development checklist items to specific releases with status (TODO, IN_PROGRESS, COMPLETED) and priority levels (LOW, MEDIUM, HIGH).
*   **Backup Logging**: Keep track of success/failure states of database backup tasks linked to releases.
*   **Metrics Dashboard**: Consolidate live analytical KPIs (release status, task breakdowns, backup success rates) and display the 5 most recent backups.
*   **Global CORS Policy**: Out-of-the-box support for frontend connections via any host origin.
*   **Robust Exception Interceptor**: Centralized `@RestControllerAdvice` mapping internal failures to structured JSON error responses.

---

## 📂 Package Architecture

```text
com.priyanshu.releasetrack
├── ReleasetrackApplication.java   # Main entry point
├── entity                         # JPA Database Entities (User, Release, Task, BackupLog)
├── repository                     # Spring Data JPA repositories 
├── dto                            # Payload Data Transfer Objects 
├── service                        # Business logic interfaces & implementation layers
├── controller                     # Rest Controllers mapping API routes
└── exception                      # Structured custom exceptions & GlobalExceptionHandler
```

---

## 📋 API Endpoints

### 1. User Module (`/api/users`)
*   `POST /api/users/register` - Registers a new user.
*   `POST /api/users/login` - Authenticates user credentials.
*   `GET /api/users` - Fetches all registered users.

### 2. Release Module (`/api/releases`)
*   `POST /api/releases` - Creates a new release cycle.
*   `GET /api/releases` - Retrieves all releases.
*   `GET /api/releases/{id}` - Gets a release by its ID.
*   `PUT /api/releases/{id}` - Updates a release by its ID.
*   `DELETE /api/releases/{id}` - Deletes a release (cascades task and backup deletion).
*   `GET /api/releases/search?name={name}` - Searches releases containing the name query.

### 3. Task Module (`/api/tasks`)
*   `POST /api/tasks/release/{releaseId}` - Appends a task to a release.
*   `GET /api/tasks/release/{releaseId}` - Gets all tasks under a release.
*   `PUT /api/tasks/{taskId}/status?status={status}` - Updates the status of a task.
*   `DELETE /api/tasks/{taskId}` - Deletes a task by its ID.

### 4. Backup Log Module (`/api/backups`)
*   `POST /api/backups/release/{releaseId}` - Creates a backup log for a release.
*   `GET /api/backups/release/{releaseId}` - Gets all backup logs for a release.

### 5. Dashboard Module (`/api/dashboard`)
*   `GET /api/dashboard` - Fetches live aggregate metrics for dashboard displays.

---

## ⚙️ How to Run the Project

### Step 1: Create Database
Start your local MySQL Server and create the designated database:
```sql
CREATE DATABASE releasetrack_db;
```

### Step 2: Configure Properties
Update your MySQL username and password in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/releasetrack_db
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### Step 3: Run the Application
Open a terminal in the project root and launch using the Maven wrapper:
```bash
# On Windows PowerShell
.\mvnw.cmd clean spring-boot:run

# On Linux/macOS
./mvnw clean spring-boot:run
```
The application will launch on port `8080` (`http://localhost:8080`).

---

## 🧪 Sample API Testing Steps Using Postman

To verify the endpoints step-by-step using Postman, follow these instructions:

### 1. Register a User
*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/users/register`
*   **Headers**: `Content-Type: application/json`
*   **Body** (raw JSON):
    ```json
    {
      "name": "Jane Doe",
      "email": "jane@example.com",
      "password": "securepassword",
      "role": "Admin"
    }
    ```
*   **Expected Response**: `201 Created` returning the user object (with the password omitted).

### 2. Log In
*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/users/login`
*   **Headers**: `Content-Type: application/json`
*   **Body** (raw JSON):
    ```json
    {
      "email": "jane@example.com",
      "password": "securepassword"
    }
    ```
*   **Expected Response**: `200 OK` showing authenticated user details.

### 3. Create a Release
*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/releases`
*   **Headers**: `Content-Type: application/json`
*   **Body** (raw JSON):
    ```json
    {
      "releaseName": "Beta Launch",
      "version": "v1.0.0-beta",
      "description": "Initial customer beta test release",
      "status": "ACTIVE",
      "targetDate": "2026-06-30"
    }
    ```
*   **Expected Response**: `201 Created` with the release ID (e.g., `1`), status, and target date.

### 4. Create a Task for a Release
*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/tasks/release/1` *(replace 1 with your release ID)*
*   **Headers**: `Content-Type: application/json`
*   **Body** (raw JSON):
    ```json
    {
      "title": "Set up Database Server",
      "description": "Deploy MySQL instances in staging environment",
      "status": "TODO",
      "priority": "HIGH"
    }
    ```
*   **Expected Response**: `201 Created` showing the created task linked to Release ID `1`.

### 5. Update Task Status
*   **Method**: `PUT`
*   **URL**: `http://localhost:8080/api/tasks/1/status?status=IN_PROGRESS` *(replace 1 with your task ID)*
*   **Expected Response**: `200 OK` with the task status updated to `IN_PROGRESS`.

### 6. Create a Backup Log
*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/backups/release/1`
*   **Headers**: `Content-Type: application/json`
*   **Body** (raw JSON):
    ```json
    {
      "backupName": "Pre-Beta Dump",
      "status": "SUCCESS"
    }
    ```
*   **Expected Response**: `201 Created` showing the log timestamp and status.

### 7. View Dashboard Stats
*   **Method**: `GET`
*   **URL**: `http://localhost:8080/api/dashboard`
*   **Expected Response**: `200 OK` returning live KPI aggregates and the recent backup history.

---

## 🔮 Future Improvements

1.  **Spring Security & JWT**: Secure all API paths with JSON Web Token (JWT) auth headers to prevent unauthorized access.
2.  **Role-Based Access Control (RBAC)**: Restrict delete/create privileges strictly to users holding the `Admin` role.
3.  **CI/CD Webhook Integrations**: Set up webhooks with platforms like GitHub Actions or Jenkins to automatically log new backups and target release builds.
4.  **Automatic Deadlines Alerts**: Introduce asynchronous cron schedules checking releases nearing their targetDate and sending notifications to assigned emails.
5.  **Audit Logs**: Keep persistent records of user operations (who modified which release/task) for higher accountability.
