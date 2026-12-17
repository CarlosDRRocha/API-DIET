# Diet API

REST API for user management, built with Java 21, Spring Boot 3.4,
Spring Data JPA, Spring Security (BCrypt) and PostgreSQL.

## Running locally

1. Copy `.env.example` to `.env` and fill in your local database credentials
   (the `.env` file is git-ignored — never commit real secrets).
2. Start PostgreSQL and create the database from `DB_URL`.
3. Run:

```bash
./mvnw spring-boot:run   # http://localhost:8081
./mvnw test
```

## Notes

- Passwords are hashed with BCrypt; plain passwords are never stored or logged.
- This repository previously contained a committed `.env` and unresolved merge
  conflicts; both were removed. Rotate any credential that was ever committed.
