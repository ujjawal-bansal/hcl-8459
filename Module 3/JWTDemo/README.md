# JWT learning examples

Choose one Spring Boot backend at a time. Both use an in-memory H2 database, require `JWT_SECRET` in the process environment and default to port 8080.

| Project | Java | What to explore |
| --- | --- | --- |
| [Spring Security backend](backend/) | 21 | Registration, login, BCrypt, JWT creation and the Bearer-token filter |
| [Full-stack reference backend](backend/jwtDemo/backend/) | 25 | The API used by the [React client](backend/jwtDemo/frontend/README.md) |

## Running an example

From your chosen backend directory, run `sh mvnw spring-boot:run` on macOS or Linux. The wrapper scripts in these two projects lack the executable bit. On Windows use `mvnw.cmd spring-boot:run`.

The outer backend also includes a [Compose file](backend/docker-compose.yml). With `JWT_SECRET` set, run `docker compose up --build` from `backend/` to use Docker.

The nested project preserves the earlier full-stack example from [dhanesh-abes/jwtDemo](https://github.com/dhanesh-abes/jwtDemo). The [later Docker and MySQL version](../../jwtDemo/README.md) has separate setup instructions.
