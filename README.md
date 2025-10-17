This project is an exercise in applying the Strangler Pattern to refactor a monolith into microservices.

Overview of this repository
- The code implements a small example split into three Spring Boot microservices under the root:
  - `follow-microservice`
  - `login-microservice`
  - `tweet-microservice`
- There is also a simple single-module example under `src/EIST24L03PB01` with a `Main` program and a lightweight client.
- Each microservice is a Gradle project and contains a Spring Boot application plus controllers and model classes.

What this project demonstrates
- The Strangler Pattern approach: incrementally extract functionality from a monolith into separate microservices while keeping the system working.
- A minimal set of services (login, tweet, follow) that represent typical domains in a social application.

