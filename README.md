# ior_spring

A simple library application: books, authors, readers and ratings. The user interface is in Polish.

**Tech stack:** Java 17, Spring Boot 3.4, Spring Data JPA, Thymeleaf, PostgreSQL.

## Requirements

- JDK 17
- Docker or a local PostgreSQL instance

## Getting started

1. Start the database:

   ```sh
   docker run -d --name ior-postgres -p 5432:5432 -e POSTGRES_USER=test -e POSTGRES_PASSWORD=test -e POSTGRES_DB=ior_spring postgres:17
   ```

2. Create the schema:

   ```sh
   docker exec ior-postgres psql -U test -d ior_spring -c "CREATE SCHEMA IF NOT EXISTS ior;"
   ```

3. Run the application:

   ```sh
   ./mvnw spring-boot:run
   ```

4. Open <http://localhost:8080/>

Tables are created automatically. The credentials in `application.properties` are for testing only.

## Limitations

This is a demo project: there is no authentication or CSRF protection, and deletion is done via `GET`. Do not expose it to the public internet.
