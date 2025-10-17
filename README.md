# Capability-Based Access Control Project

This repository contains a small Java project that implements a capability-based access control example. The code is organized as a Gradle/Java project with compiled classes in `bin/` and sources in `src/`.

## Overview

The project demonstrates a minimal capability-based access control model. Instead of role-based permissions, the project uses capability objects that represent the permission to access a resource or perform an operation. A capability can be granted to an application or user and then used to authorize access.

Key concepts:
- Capability: an object/token that grants permission to access or manipulate a resource.
- CapabilityManager: responsible for creating, storing, and revoking capabilities.
- FileAccessController: checks whether a provided capability authorizes an access to a resource (file) and enforces access.

## Project Structure

- `build.gradle`, `gradlew`, `gradlew.bat`, `settings.gradle` - Gradle build files and wrappers.
- `src/de/tum/in/ase/eist/` - Java source files used to build the project.
  - `Application.java` - small driver or entry-point used for demonstration/testing.
  - `Capability.java` - model for a capability token/credential.
  - `CapabilityManager.java` - manages the lifecycle of capabilities (issue, lookup, revoke).
  - `FileAccessController.java` - enforces access to file-based resources using capabilities.
  - `Permission.java` - enum/representation of permissions (read/write or similar).
- `bin/` - compiled `.class` files provided in the repository. This allows quick execution without requiring a build, but building from sources is preferred.

## What each file does (detailed)

- `Capability.java`
  - Represents a capability token. Typically contains:
    - an id or secret token (string/UUID),
    - the subject (who/what it's granted to),
    - the target resource or scope,
    - the associated permission(s), and
    - possible expiry or revocation flag.
  - Purpose: Keep authorization data attached to an object that can be presented to access code.

- `Permission.java`
  - An enum (or class) that defines available permissions, e.g. `READ`, `WRITE`, `EXECUTE`.
  - Purpose: Provide strongly-typed permission checks and avoid stringly-typed comparisons.

- `CapabilityManager.java`
  - Issues new capabilities for subjects/resources.
  - Maintains a registry or map of active capabilities.
  - Allows lookup of capabilities by id and supports revocation.
  - Purpose: Central authority for creating and managing capability tokens.

- `FileAccessController.java`
  - Uses `Capability` instances to authorize accesses to file paths.
  - Checks that the capability presented has the required `Permission` for the target resource.
  - Purpose: Example of how capability tokens would be checked by a guard before performing IO operations.

- `Application.java`
  - Small demo program that instantiates the `CapabilityManager`, creates a capability, and attempts to access a file via `FileAccessController`.
  - Purpose: Shows how the pieces interact in a complete flow.

## Build and run

This is a standard Gradle project (wrapper included). From the project root you can:

On Windows PowerShell:

```powershell
.
# Build (compile) the project using the Gradle wrapper
.\gradlew.bat build

# Or run the application using the compiled classes in bin/ (if applicable)
# Example (adjust package name/classname if needed):
java -cp bin;src\main\resources de.tum.in.ase.eist.Application
```

Notes:
- The repository already contains compiled classes in `bin/` so you can run the demo without building.
- If you make changes to `src/`, rebuild with `./gradlew.bat build`.

## How capability-based access is modeled here

1. A `Capability` object is created by `CapabilityManager` for a particular subject and resource, with a set of permissions attached.
2. The subject holds or presents the capability when attempting resource access.
3. `FileAccessController` receives the capability and the requested operation; it looks up and validates the capability via `CapabilityManager` (or directly reads fields on the capability) and decides allow/deny.
4. Revocation: `CapabilityManager` can remove or mark a capability as revoked so subsequent checks fail.

This pattern decouples identity from authority. A capability is proof of authority and can be transferred or bound as required by the policy.

## Tests and verification

- There are no unit tests included by default. To add tests, create JUnit tests under `src/test/java` and run `./gradlew test`.
- Manual smoke test: run the `Application` class (compiled in `bin/`) to see the demo flow.
