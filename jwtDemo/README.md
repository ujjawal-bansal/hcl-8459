# Deployment of SpringBoot App

# Folder Structure

- /backend/Dockerfile
- /backend/.dockerignore
- /frontend/Dockerfile
- /frontend/.dockerignore
- /frontend/nginx.conf
- root/docker-compose.yml
- root/.env
- root/.gitignore

### /backend/Dockerfile

```
# ---------- Build State ---------
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests -B

# ----- Run Stage ---------------
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT [ "java","-jar","app.jar" ]
```

### /backend/.dockerignore

```
target
.git
.idea
*.iml
```

### frontend/Docekerfile

```
# ------- Build Stage -----
FROM node:20-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
RUN npm run build

# ---- Serve Stage -----
FROM nginx:alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /app/dist /usr/share/nginx/html
EXPOSE 80

```

### frontend/nginx.conf

```
server{
    listen 80;
    root /usr/share/nginx/html;
    index index.html;
    # React single-page app
    location / {
        try_files $url /index.html;
    }
    # forward API Calls to the Springboot container
    location /api/ {
        proxy_pass http://backend:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    }

}
```


## Learning context and configuration

This full-stack JWT/Docker example comes from <https://github.com/dhanesh-abes/jwtDemo>; its upstream commits are reference history, not verified personal lesson dates. The existing backend/frontend layout is preserved.

Concepts: Spring Security, BCrypt, JWT Bearer authentication, DTOs, authenticated posts, React API integration, OpenAPI, multi-stage Docker builds, Nginx and a persistent MySQL container.

Set `DB_PASSWORD` and a strong `JWT_SECRET` in the backend process environment. Run `docker compose -f docker-compose.dev.yml up -d` to start the development MySQL database on port 3307; this Compose file starts only MySQL. The root `docker-compose.yml` is currently empty, so it is not a complete application deployment.

The frontend Nginx configuration expects a backend container named `backend` on the same Docker network. The current React API client points to `http://localhost:8080/api/v1`; change that configuration if deploying elsewhere.
