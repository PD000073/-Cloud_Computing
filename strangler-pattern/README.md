# Strangler Pattern

This folder documents that the code in this project is implementing the Strangler Pattern.

What this means:

- The Strangler Pattern is an approach to gradually replace parts of a legacy system by building a new system alongside it and incrementally routing traffic/features to the new implementation until the old system can be removed.

In this project:

- The Java/Gradle application in the repository demonstrates applying the Strangler Pattern (incremental replacement) for parts of the application.
- Use this folder to add any migration notes, diagrams, or instructions specific to the Strangler Pattern work.

Author note: added to a branch named `strangler-pattern` so `main` remains unchanged.
