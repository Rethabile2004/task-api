# Task Manager API

A REST API for managing personal tasks, built with Java and Spring Boot. It is growing into a team task manager with projects and roles.

## Features

- User registration and login with BCrypt password hashing
- JWT authentication
- Each user can only access their own tasks
- Create, read, update, delete and toggle tasks
- Pagination, filtering and sorting
- Input validation and `ProblemDetail` error responses

## Tech stack

Java, Spring Boot (Web MVC, Security, OAuth2 Resource Server, Data JPA, Validation), H2, Lombok, Maven

## Running the app

1. Set the `JWT_SECRET` environment variable to a random string of at least 32 characters.
2. Start the app:

```bash
./mvnw spring-boot:run      # macOS / Linux
.\mvnw spring-boot:run      # Windows
```

The API runs at `http://localhost:8080`. Data is saved to a local H2 database in `data/`.

## Authentication

Register, then log in (both use the same body):

```json
{
  "email": "lerato@example.com",
  "password": "a-long-password"
}
```

Passwords must be 8 to 72 characters. Login returns a `token` that expires after one hour. Send it with every task request:

```
Authorization: Bearer <token>
```

## Endpoints

| Method | Path | Description | Success |
|---|---|---|---|
| POST | `/api/auth/register` | Create an account | 201 |
| POST | `/api/auth/login` | Log in | 200 |
| GET | `/api/tasks` | List your tasks | 200 |
| GET | `/api/tasks/{id}` | Get a task | 200 |
| POST | `/api/tasks` | Create a task | 201 |
| PUT | `/api/tasks/{id}` | Update a task | 200 |
| PATCH | `/api/tasks/{id}` | Toggle completed | 200 |
| DELETE | `/api/tasks/{id}` | Delete a task | 204 |

### Listing options

| Parameter | Default | Notes |
|---|---|---|
| `completed` | all | `true` or `false` |
| `pageNumber` | `0` | |
| `pageSize` | `10` | 1 to 20 |
| `sortBy` | `id` | `id`, `title`, `description` or `completed` |
| `sortDir` | `desc` | `asc` or `desc` |

## Task fields

```json
{
  "title": "Build projects",
  "description": "Entity, service and controller",
  "completed": false
}
```

| Field | Rules |
|---|---|
| `title` | Required, not blank, up to 100 characters |
| `description` | Required, up to 255 characters |
| `completed` | Required on update; new tasks start as `false` |

## Common errors

| Status | Meaning |
|---|---|
| 400 | Invalid input |
| 401 | Missing or invalid token, or wrong login details |
| 404 | Task not found, or it belongs to someone else |
| 409 | Email already registered |

## Roadmap

- [x] DTOs, validation and exception handling
- [x] Pagination, filtering and sorting
- [x] Registration, JWT login and task ownership
- [ ] Projects, members, roles and task assignment
- [ ] Comments
- [ ] PostgreSQL and Flyway
- [ ] Rate limiting, API docs, logging and health checks
- [ ] Docker, CI and deployment
- [ ] Tests
