# Spring Boot Demo

This repository contains a Spring Boot demo application with JWT authentication and PostgreSQL persistence.

## Technologies used

- Java 26
- Spring Boot 4.1.0
- Spring MVC / Spring Web
- Spring Security
- Spring Data JPA
- PostgreSQL
- JWT (JSON Web Tokens)
- Maven
- Docker Compose

## Project structure

- `pom.xml` - Maven project definition and dependencies
- `docker-compose.yml` - PostgreSQL database service for local development
- `src/main/java` - application source code
- `src/main/resources/application.properties` - Spring Boot configuration

## How to run

### With Docker Compose

1. Start the PostgreSQL database:

```powershell
cd d:\auth-java\notification-java\demo
docker compose up -d db
```

2. Run the Spring Boot app:

```powershell
cd d:\auth-java\notification-java\demo
mvn spring-boot:run
```

### If PostgreSQL timezone causes an error

If you get a Postgres timezone error like `invalid value for parameter "TimeZone": "Asia/Calcutta"`, use:

```powershell
mvn -Duser.timezone=Asia/Kolkata spring-boot:run
```

Alternatively, add the following to `src/main/resources/application.properties`:

```properties
spring.jpa.properties.hibernate.jdbc.time_zone=UTC
spring.datasource.hikari.connection-init-sql=SET TIME ZONE 'UTC'
```

## Notes

- The active application configuration file is `src/main/resources/application.properties`.
- The app connects to a PostgreSQL database using JDBC.
- JWT properties are configured in `src/main/resources/application.properties`.

## Useful commands

```powershell
# Start database only
cd d:\auth-java\notification-java\demo
docker compose up -d db

# Start full app stack
cd d:\auth-java\notification-java\demo
docker compose up -d

# View database container logs
docker compose logs db --tail 50
```
