# Task Manager REST API

A secure REST API built with Spring Boot featuring JWT authentication, role-based access control, and full task management capabilities.

## Tech Stack

- **Java 21**
- **Spring Boot 4.0.3**
- **Spring Security** — JWT-based stateless authentication
- **Spring Data JPA** — ORM with PostgreSQL
- **jjwt 0.12.6** — JWT generation and validation
- **Lombok** — boilerplate reduction
- **PostgreSQL** — relational database

## Features

- User registration with password validation (min 8 chars, uppercase, lowercase, number, special character)
- JWT authentication with access tokens
- Refresh token support (7-day expiry, stored in DB, rotation on use)
- Role-based access control (`ROLE_USER`, `ROLE_ADMIN`)
- Full task CRUD with ownership enforcement
- Task status management via dedicated PATCH endpoint
- Global exception handling with structured error responses

## API Endpoints

### Auth — `/auth`

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/auth/register` | Register a new user | Public |
| POST | `/auth/login` | Login and receive tokens | Public |
| POST | `/auth/refresh` | Get new access token using refresh token | Public |

### Tasks — `/tasks`

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | `/tasks` | Get all tasks of logged-in user | User |
| GET | `/tasks/{id}` | Get task by ID | User |
| POST | `/tasks` | Create a new task | User |
| PUT | `/tasks/{id}` | Update task details | User |
| PATCH | `/tasks/{id}/status` | Update task status | User |
| DELETE | `/tasks/{id}` | Delete a task | User |

### Admin — `/admin`

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | `/admin/users` | Get all users | Admin |
| DELETE | `/admin/users/{id}` | Delete a user (cascades to tasks) | Admin |
| POST | `/admin/register` | Register a new admin | Admin |

## Task Status Values

```
PENDING | IN_PROGRESS | COMPLETED
```

## Getting Started

### Prerequisites
- Java 21
- PostgreSQL
- Maven

### Setup

1. Clone the repository
```bash
git clone https://github.com/your-username/task-manager.git
cd task-manager
```

2. Create a PostgreSQL database
```sql
CREATE DATABASE taskmanager;
```

3. Configure `application.properties`
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/taskmanager
spring.datasource.username=your_username
spring.datasource.password=your_password

jwt.secret=your-super-secret-key-that-is-long-enough-for-hmac-sha256
jwt.expiration=900000
```

4. Run the application
```bash
mvn spring-boot:run
```

## Request Examples

### Register
```http
POST /auth/register
Content-Type: application/json

{
  "username": "ayush",
  "password": "Ayush@123"
}
```

### Login
```http
POST /auth/login
Content-Type: application/json

{
  "username": "ayush",
  "password": "Ayush@123"
}
```

### Create Task
```http
POST /tasks
Authorization: Bearer <access_token>
Content-Type: application/json

{
  "title": "My Task",
  "description": "Task description",
  "dueDate": "2026-12-31"
}
```

### Update Status
```http
PATCH /tasks/1/status?status=COMPLETED
Authorization: Bearer <access_token>
```

## Error Response Format

```json
{
  "statusCode": 400,
  "message": "Validation Failed",
  "time": "2026-03-26T10:00:00",
  "path": "/auth/register",
  "errors": {
    "password": "password must contain 1 lowercase, 1 uppercase, 1 numeric, 1 special character and minimum length must be 8"
  }
}
```

## Security

- Passwords are hashed using BCrypt
- JWT access tokens are stateless and short-lived
- Refresh tokens are stored in DB and can be invalidated
- Ownership is enforced on all task operations — users can only access their own tasks
- Admin endpoints are restricted to `ROLE_ADMIN` only
