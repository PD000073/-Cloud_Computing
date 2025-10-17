# Token Generation Prototype — Facade Pattern Implementation

This project is a small prototype that demonstrates a token generation and event registration capability using the Facade Pattern. The goal was to build a minimal capability system that manages token generation, event registration, and backend preference storage across two microservices: a Token Generator and an Event Service.

Note: the token hashing mechanism and the HTTP clients that communicate with the microservices were already provided. The work performed focuses on wiring them together via a Facade and implementing basic microservice endpoints to validate tokens and store preferences.

## High-level summary

- Implemented a Facade class (`EventFacade`) that encapsulates interactions between the client code, the `TokenGeneratorClient`, and the `EventClient`.
- Implemented microservice endpoints to generate tokens (`TokenGeneratorMicroservice`) and to register employees and record their event preferences (`EventMicroservice`).
- Ensured the token hashing uses a salted SHA-256 function (already present in microservices).

This prototype is intended to be small and clear so it can be integrated into a larger monorepo or used as a teaching example for the Facade Pattern and simple microservice interactions.

## What I changed / implemented

- EventFacade (src/.../EventFacade.java)
  - Uses `TokenGeneratorClient` to obtain a token for manager employees.
  - Uses `EventClient` to register employees and to submit preferences.
  - Implements `registerEvent(Employee)` and `sendPreferences(Employee, Event)` flows.

- Event microservice (EventMicroservice/src/.../EventController.java)
  - `POST /event/registerEvent` checks the token submitted by the client against a server-side hash using SHA-256 with the salt `EIST2023`. If it matches, the employee is added to the registered list.
  - `POST /event/recordPreferences` stores event preferences when provided.

- Token generator microservice (TokenGeneratorMicroservice/src/.../TokenGeneratorController.java)
  - `POST /tokenGenerator/getToken` generates a salted SHA-256 token for the given employee payload.

## Flow / How it works

1. Client code calls the `EventFacade.registerEvent(employee)`.
2. If the `employee` has role `MANAGER`, the facade calls `TokenGeneratorClient.generateToken(employee)` which POSTs to `http://localhost:8080/tokenGenerator/getToken` and returns the computed token.
3. The facade sets the token on the employee object and calls `EventClient.registerEvent(employee)` which POSTs to `http://localhost:8081/event/registerEvent`.
4. The Event microservice recomputes the token from `employee.getName() + employee.getId()` (with the same salt) and compares it to the supplied token. If equal, the employee is added to the registered list and the service returns success.
5. After registration, the facade can call `sendPreferences(employee, event)` which calls `EventClient.recordPreferences(employee)` and the Event microservice stores the event preferences.

## Files of interest

- `src/de/tum/in/ase/eist/EventFacade.java` — the Facade implementation connecting clients and microservices.
- `src/de/tum/in/ase/eist/EventClient.java` — HTTP client for the Event microservice (localhost:8081).
- `src/de/tum/in/ase/eist/TokenGeneratorClient.java` — HTTP client for the Token microservice (localhost:8080).
- `EventMicroservice/src/de/tum/in/ase/eist/eventmicroservice/EventController.java` — event endpoints and token verification.
- `TokenGeneratorMicroservice/src/de/tum/in/ase/eist/tokengeneratormicroservice/TokenGeneratorController.java` — token generation endpoint.

## How to run locally (quick)

Start both microservices (each runs as a Spring Boot app):

PowerShell examples (run each command in a separate terminal):

```powershell
cd .\TokenGeneratorMicroservice
.\gradlew.bat bootRun

# in a different terminal
cd ..\EventMicroservice
.\gradlew.bat bootRun
```

Notes:
- The Token Generator service listens on port 8080 and exposes `POST /tokenGenerator/getToken`.
- The Event service listens on port 8081 and exposes `POST /event/registerEvent` and `POST /event/recordPreferences`.

You can then run the client code from the main project or from the `Client` module in an IDE. The provided `EventFacade` and clients communicate with the two microservices using the endpoints above.

## How to test the scenario quickly

1. Start both microservices.
2. Create an `Employee` object with role `MANAGER` and a unique id and name.
3. Call `EventFacade.registerEvent(employee)` from the client.
4. Inspect console logs for the token generation call and the event registration response. The expected response when token is correct: "Registration is successful" and `employee.isRegistered` will be set to true.
5. Call `EventFacade.sendPreferences(employee, event)` to record preferences.

