# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build
./gradlew build

# Run the application
./gradlew bootRun

# Run all tests
./gradlew test

# Run a single test class
./gradlew test --tests "com.example.shiplog.ShiplogApplicationTests"

# Run a single test method
./gradlew test --tests "com.example.shiplog.ShiplogApplicationTests.contextLoads"

# Clean build artifacts
./gradlew clean
```

## Tech Stack

- **Java 21**, **Spring Boot 4.0.3**, **Gradle**
- **Spring Web MVC** – REST API layer
- **Spring Data JPA** – persistence layer
- **Bean Validation** – request validation
- **H2** – in-memory database (runtime only; no external DB required)

## Architecture

This is a standard layered Spring Boot application under `com.example.shiplog`. The project is in early scaffolding state — only `ShiplogApplication.java` (entry point) exists so far.

The intended structure follows Spring Boot conventions:
- Controllers handle HTTP requests
- Services contain business logic
- Repositories (JPA) handle persistence via H2 in-memory database

No persistence configuration beyond the default H2 auto-configuration is present yet; `application.properties` only sets `spring.application.name=shiplog`.
