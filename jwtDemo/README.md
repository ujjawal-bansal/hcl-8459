# JWT demo with MySQL and React

This training example is based on [dhanesh-abes/jwtDemo](https://github.com/dhanesh-abes/jwtDemo). It combines a Java 25 Spring Boot API, Spring Security, JWT Bearer authentication, a React frontend and MySQL. For the earlier H2 version, see [Module 3](../Module%203/JWTDemo/README.md).

## Run locally

Use JDK 25, Docker Compose, Node.js and npm. From this directory, set `DB_PASSWORD` in the shell that runs Compose and the backend. Set `JWT_SECRET` for Spring Boot. Keep both values out of source control.

1. Run `docker compose -f docker-compose.dev.yml up -d`. This starts only MySQL 8.4, creates the `jwtdemo` database on a fresh volume and maps host port 3307 to container port 3306.
2. Once MySQL is ready, run `cd backend` and `./mvnw spring-boot:run` in the same shell. Use `mvnw.cmd` on Windows.
3. In another terminal, follow the [frontend instructions](frontend/README.md). The [Axios client](frontend/src/api.js) targets `http://localhost:8080/api/v1`.
4. After stopping the frontend and backend, run `docker compose -f docker-compose.dev.yml down` from this directory to stop MySQL while keeping its named volume.

## Container files

- The [development Compose file](docker-compose.dev.yml) runs MySQL. The separate [docker-compose.yml](docker-compose.yml) is empty.
- The [backend Dockerfile](backend/Dockerfile) builds the JAR with Maven and runs it on a Java 25 runtime.
- The [frontend Dockerfile](frontend/Dockerfile) builds the React app and serves its output with Nginx.
- The [Nginx configuration](frontend/nginx.conf) targets `backend:8080` for `/api/`. The browser client currently calls an absolute localhost URL. The SPA fallback also references `$url` where Nginx normally uses `$uri`. Review both settings before deploying the containers.
