# Todo API

A REST API for managing todos, built with Java and Spring Boot. It is a practice project that will grow into a team task manager.

## Features

- Create, read, update, delete and toggle todos
- Separate request and response DTOs
- Input validation
- Global exception handling with `ProblemDetail` responses

## Tech stack

Java, Spring Boot (Web, Data JPA, Validation), Lombok

## Running the app

With Maven:

```bash
./mvnw spring-boot:run
```

With Gradle:

```bash
./gradlew bootRun
```

The API runs at `http://localhost:8080` by default.

## Endpoints

| Method | Path | Description | Success |
|---|---|---|---|
| GET | `/api/todos` | List all todos | 200 |
| GET | `/api/todos/{id}` | Get one todo | 200 |
| POST | `/api/todos` | Create a todo | 201 |
| PUT | `/api/todos/{id}` | Update a todo | 200 |
| PATCH | `/api/todos/{id}` | Toggle completed | 200 |
| DELETE | `/api/todos/{id}` | Delete a todo | 204 |

## Request bodies

Create (new todos start as not completed):

```json
{
  "title": "Write tests",
  "description": "Service layer first"
}
```

Update:

```json
{
  "title": "Write tests",
  "description": "Service and controller",
  "completed": true
}
```

| Field | Rules |
|---|---|
| `title` | Required, not blank, up to 100 characters |
| `description` | Required, up to 255 characters |
| `completed` | Required on update |

## Errors

A missing todo returns 404. Invalid input returns 400, with field messages for failed body validation:

```json
{
  "status": 400,
  "title": "Bad Request",
  "detail": "Validation failed",
  "errors": {
    "title": "must not be blank"
  }
}
```

## Roadmap

- [x] DTOs and validation
- [x] Exception handling
- [ ] Service and controller tests
- [ ] Pagination, filtering and sorting
- [ ] PostgreSQL and Flyway
- [ ] Users and JWT authentication
- [ ] Projects, roles and task assignment
- [ ] Rate limiting, API docs, Docker and CI
