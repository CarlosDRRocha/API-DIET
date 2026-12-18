# Diet API

[![CI](https://github.com/CarlosDRRocha/API-DIET/actions/workflows/ci.yml/badge.svg)](https://github.com/CarlosDRRocha/API-DIET/actions/workflows/ci.yml)

REST API for user registration and authentication, built with **Java 21**,
**Spring Boot 3.4**, Spring Data JPA, Spring Security (BCrypt) and
**PostgreSQL**, documented with **OpenAPI/Swagger**.

## Endpoints

| Method | Path | Description |
|---|---|---|
| `POST` | `/api/users/register` | Register a user (password stored as BCrypt hash) |
| `POST` | `/api/users/login` | Check credentials |

Interactive documentation: `/swagger-ui.html` (spec at `/v3/api-docs`).
Disable in production with `SPRINGDOC_ENABLED=false`.

## Running locally

1. Copy `.env.example` to `.env` and fill in your local database credentials
   (the `.env` file is git-ignored — never commit real secrets).
2. Start PostgreSQL and create the database from `DB_URL`.
3. Run:

```bash
./mvnw spring-boot:run   # http://localhost:8081
./mvnw test
```

## Stack

Java 21 · Spring Boot 3.4 · Spring Security · Spring Data JPA ·
PostgreSQL · springdoc-openapi · Lombok · JUnit 5 · Mockito

## Author

Carlos Daniel Ribeiro Rocha — [GitHub](https://github.com/CarlosDRRocha) ·
[LinkedIn](https://www.linkedin.com/in/carlos-daniel-ribeiro-rocha-3a3791255/)
