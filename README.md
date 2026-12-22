# Campus Club Membership Management System

Spring Boot 3 + Java 17 + Hibernate/JPA + MySQL + Thymeleaf application for managing students, campus clubs, and student memberships.

## Features

- BCrypt password hashing and session-based login/logout.
- Student registration, list, edit, update, and deletion.
- Club creation, listing, editing, capacity validation, and safe deletion.
- Multi-club selection stored temporarily in the HTTP session.
- Transactional membership confirmation with duplicate and capacity checks.
- My Clubs view scoped to the authenticated student.
- Authentication and request logging filters.
- Existing Campus Club UI, CSS, responsive layout, and interaction patterns preserved.

## Requirements

- Java 17+
- Maven 3.8+
- MySQL 8+

## Database setup

```sql
CREATE DATABASE campus_club CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Configure credentials using environment variables:

```bash
export DB_URL='jdbc:mysql://localhost:3306/campus_club'
export DB_USERNAME='root'
export DB_PASSWORD='your-local-password'
```

Hibernate creates or updates the tables during development. Do not commit real passwords.

## Run

```bash
mvn spring-boot:run
```

Open http://localhost:8080/.

Development seed data creates:

- `alex.morgan@campus.edu`
- Password: `campus123`

Change or remove seed behavior before deploying to a shared environment.

## Main API routes

| Method | Route | Purpose |
|---|---|---|
| POST | `/api/auth/login` | Authenticate a student |
| POST | `/api/auth/register` | Register a student |
| POST | `/api/auth/logout` | Invalidate the session |
| GET | `/api/auth/me` | Read the authenticated student |
| GET/POST | `/api/clubs` | List or create clubs |
| PUT/DELETE | `/api/clubs/{id}` | Update or safely delete a club |
| GET | `/api/students` | List students |
| PUT/DELETE | `/api/students/{id}` | Update or delete a student |
| GET/POST | `/api/membership/selection` | Read or replace session selection |
| POST | `/api/membership/confirm` | Confirm selected memberships |
| GET | `/api/membership/my-clubs` | Read the authenticated student's memberships |

All non-authentication API routes require a valid HTTP session. The server, not the browser, determines the authenticated student.

## Project structure

```text
src/main/java/com/campusclub/portal/
├── config
├── controller
├── dto
├── entity
├── filter
├── repository
└── service
src/main/resources/
├── static/css
├── static/js
└── templates
```

## Verification

```bash
mvn -q -DskipTests package
```

The application compiles into `target/campus-club-portal-0.0.1-SNAPSHOT.jar`.
