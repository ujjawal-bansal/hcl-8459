# HRMS Database — Attendance Practice

This independent Spring Boot project extends employee CRUD with an attendance entity, a many-to-one employee relationship, daily duplicate checks and check-in/check-out timestamps.

Create the MySQL database `HRMS_Database`, set `DB_PASSWORD` in the process environment and run `./mvnw spring-boot:run`. The configured HTTP port is 8081. Database URL and username can be overridden with `SPRING_DATASOURCE_URL` and `SPRING_DATASOURCE_USERNAME`.

The existing configuration registers with Eureka at `http://localhost:8762/eureka/`. For standalone practice, set `EUREKA_CLIENT_ENABLED=false`, or supply the appropriate registry address.

This project's controllers have a different API contract from `HCLHRMS`. The later integrated attendance/payroll application is in [HRMS using Microservices](../HRMS%20using%20Microservices/).
