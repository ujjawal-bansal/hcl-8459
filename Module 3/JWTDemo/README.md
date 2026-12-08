# JWT learning examples

`backend/src` contains the Spring Security example: registration/login, BCrypt password hashing, JWT creation/verification, a Bearer-token filter and stateless authentication.

`backend/jwtDemo` preserves the earlier full-stack reference example, including its React frontend and Spring Boot backend. It came from <https://github.com/dhanesh-abes/jwtDemo>. The top-level `jwtDemo` folder in this training repository contains the later Docker/MySQL version. These folders are intentionally kept in their existing locations.

Set a strong `JWT_SECRET` in the environment of either backend before starting it. From the chosen backend directory, run `./mvnw spring-boot:run`. Each backend uses its own Maven project; run examples separately to avoid port conflicts.

The outer backend also has a Docker Compose example: set `JWT_SECRET`, then run `docker compose up --build` from `backend`.
