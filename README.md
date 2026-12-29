# ior_spring

Prosta aplikacja biblioteczna: książki, autorzy, czytelnicy i oceny.

**Technologie:** Java 17, Spring Boot 3.4, Spring Data JPA, Thymeleaf, PostgreSQL.

## Wymagania

- JDK 17
- Docker lub lokalny PostgreSQL

## Uruchomienie

1. Uruchom bazę danych:

   ```sh
   docker run -d --name ior-postgres -p 5432:5432 -e POSTGRES_USER=test -e POSTGRES_PASSWORD=test -e POSTGRES_DB=ior_spring postgres:17
   ```

2. Utwórz schemat:

   ```sh
   docker exec ior-postgres psql -U test -d ior_spring -c "CREATE SCHEMA IF NOT EXISTS ior;"
   ```

3. Uruchom aplikację:

   ```sh
   ./mvnw spring-boot:run
   ```

4. Otwórz http://localhost:8080/

Tabele tworzą się automatycznie. Dane dostępowe w `application.properties` są wyłącznie testowe.

## Ograniczenia

Projekt demonstracyjny: nie ma logowania ani ochrony CSRF, a usuwanie działa przez `GET`. Nie należy wystawiać go publicznie w internecie.
