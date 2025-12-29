# EDU System

An example of an online education platform built with JPA/Hibernate, Spring Boot, and PostgreSQL.

## API
See [OpenAPI](openapi.yaml)

## Installation and Run Instructions

### Quick Start with embedded database
```bash
./gradlew bootRun --args='--spring.profiles.active=test'
```
Demo data will be filled.

### Start with Postgresql
```bash
sudo -u postgres psql -c 'CREATE DATABASE edu_system;'
./gradlew bootRun
```

### Start with Docker Compose
```bash
docker compose up --build
```
Service will be available on:
http://localhost:8080

## Tests
```bash
./gradlew test
```

## Project Structure
```
src/main/java/edu/edu_system/
├── bootstrap   — Demo / seed data
├── controller  — REST controllers
├── entity      — JPA entities
├── repository  — Repositories
└── service     — Service layer
```

## Core Entities

- **User** — system users
- **Profile** — user profile
- **Category** — course categories
- **Course** — educational courses
- **Enrollment** — student course enrollments
- **Module** — course modules
- **Lesson** — lessons within modules
- **Assignment** — assignments
- **Submission** — assignment submissions
- **Quiz** — quizzes
- **Question** — quiz questions
- **AnswerOption** — answer options
- **QuizSubmission** — quiz results
- **CourseReview** — course reviews
- **Tag** — course tags

All associations are implemented with lazy loading (`FetchType.LAZY`).
