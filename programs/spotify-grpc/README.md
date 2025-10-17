# Spotify gRPC

This folder groups documentation for the simplified Spotify Metadata gRPC program implemented in this repository.

Location of sources:
- `src/main/java/org/spotify/server` — server implementation (MetadataServer, MetadataServiceImpl)
- `src/main/java/org/spotify/client` — client implementation and connection helpers
- `src/proto/spotify.proto` — protobuf service and messages

Purpose
- Educational/simplified implementation of Spotify's Metadata service using gRPC in Java. See the top-level `README.md` for a project overview.

How to run
- Build with Gradle: `gradlew build` (Windows) from the repo root.
- Run the server class `org.spotify.server.MetadataServer` and the client `org.spotify.client.SpotifyClient` from your IDE or through a Gradle run task if configured.

Notes
- This is one program among others in the repository. Use the top-level `PROJECTS.md` to navigate between programs.
