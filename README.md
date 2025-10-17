# Event Registration Application

This repository contains a small Java-based event registration example consisting of a client application and two microservices. The project is organized as a multi-module Gradle workspace and demonstrates simple REST microservices, a token generator service, and a Swing/JavaFX-like client (depending on the included client code).

## What I implemented

- Event microservice that exposes event and employee-related endpoints (see `EventMicroservice/src/de/tum/in/ase/eist/eventmicroservice`).
- Token generator microservice that provides token generation endpoints (see `TokenGeneratorMicroservice/src/de/tum/in/ase/eist/tokengeneratormicroservice`).
- Client application which interacts with the microservices (see `Client/src/main/java/de/tum/in/ase/eist`).
- Shared example code and convenience classes in the top-level `src/de/tum/in/ase/eist` package (e.g. `EventClient`, `EventFacade`, `TokenGeneratorClient`).
- Domain models: `Event` and `Employee` appear in multiple modules for simplicity.

## Project structure (top-level folders)

- `Client/` — UI client and controller code.
- `EventMicroservice/` — Spring Boot microservice exposing event endpoints.
- `TokenGeneratorMicroservice/` — Spring Boot microservice exposing token generation endpoints.
- `gradle/`, `gradlew`, etc. — Gradle wrapper and root build files.

## How to build and run (Windows PowerShell)

These steps assume you have JDK 11+ and Git installed.

1. Build the whole project using the Gradle wrapper from the repository root:

```powershell
./gradlew build
```

2. Start the microservices (each in its own terminal) from their module folder. Example:

```powershell
cd EventMicroservice
./gradlew bootRun

# in a second terminal
cd ..\TokenGeneratorMicroservice
./gradlew bootRun

# in a third terminal (optional) start the Client module if it has a runnable main
cd ..\Client
./gradlew run
```

3. Run the client or use curl/postman to hit the microservice endpoints.

Notes:
- Depending on how the UI client is implemented, you might run a Java `Main` class directly from an IDE (see `Client/src/main/java/de/tum/in/ase/eist/ClientMain.java`).
- The microservices are simple examples and may use in-memory storage.
