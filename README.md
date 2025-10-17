## Spotify Metadata gRPC - Simplified Project

This repository is a simplified, educational version of a production use case: Spotify's Metadata Service implemented with gRPC in Java.

What I implemented
- A gRPC-based Metadata Service (simplified) with Java server and client code.
- Protocol buffer definition: `src/proto/spotify.proto` (service and messages).
- Server implementation:
  - `src/main/java/org/spotify/server/MetadataServer.java` — simple server bootstrap.
  - `src/main/java/org/spotify/server/MetadataServiceImpl.java` — service implementation (business logic).
- Client implementation:
  - `src/main/java/org/spotify/client/SpotifyClient.java` — a small example client to call the metadata service.
  - `src/main/java/org/spotify/client/SpotifyConnection.java` — manages gRPC connection.
  - `src/main/java/org/spotify/client/SpotifyClientException.java` — client-side exceptions.
- Local data layer:
  - `src/main/java/org/spotify/db/Database.java` — an in-memory/simple persistence helper used by the service.

Build and generated code
- This project uses Gradle. The generated gRPC/Protobuf Java sources are under `build/generated/source/proto/` after a build.

How to build
1. From the repository root, run a Gradle build (this will generate protobuf Java sources and compile everything):

   gradlew build

2. If you only need to generate sources, run the relevant Gradle task that invokes the protobuf plugin (if configured in the Gradle files).

How to run
- Server: run `MetadataServer` (for example via `gradlew run` if a run task is configured, or run the class from your IDE).
- Client: run `SpotifyClient` to connect to the server and call a sample RPC.

Notes, assumptions and limitations
- This is a simplified educational implementation meant to show how gRPC services are defined and wired in Java with Gradle.
- Authentication, production readiness, error-handling hardening, and advanced deployment are intentionally out of scope.
- The branch created for this README is named `spotify grpc` per request (note: it contains a space).

Files of interest
- `src/proto/spotify.proto` — protobuf service & messages.
- `src/main/java/org/spotify/server/*` — server-side code.
- `src/main/java/org/spotify/client/*` — client-side code.
- `src/main/java/org/spotify/db/Database.java` — backing store used by the service.

Next steps you might consider
- Add a small README section showing example RPC requests/responses (from the proto file) and command lines to run server and client directly.
- Add unit/integration tests for the service and client.
- Add a Gradle `run` task or small shell/batch scripts to simplify launching server and client.

Contact
If you want, I can also add example commands to run the server and client locally, or create a small integration test that starts the server and exercises the client.


