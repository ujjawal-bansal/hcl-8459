# Microservices learning examples

The existing folder layout is preserved. Each backend folder is an independent Maven project.

| Folder | Concepts practised |
| --- | --- |
| `backend/hrms` | Initial Spring Boot application scaffold |
| `backend/hrms_eureka_server` | Eureka service registry and discovery |
| `backend/hrms_gateway` | Spring Cloud Gateway, discovery and load-balanced routes |
| `backend/hrmsdatabase` | Employee and attendance APIs, JPA relationships and monthly attendance totals |
| `backend/hrmspayroll` | Salary structures, attendance-based deductions, validation and decimal calculations |
| `frontend` | Employee, attendance and payroll screens connected to service APIs |
| `backend/testingbasics` | 8 December 2026: JUnit `@Test` and `assertEquals` with a calculator |

Microservices source files were worked on around 3–4 December; frontend files were updated on 7–8 December. These are file timestamps, not verified lesson dates.

## Local configuration

Create the MySQL databases configured in the attendance and payroll applications. Set `DB_PASSWORD` in the environment of both applications; passwords are not stored in the repository. Configure the database URL and username through `SPRING_DATASOURCE_URL` and `SPRING_DATASOURCE_USERNAME` if needed.

Start Eureka, the attendance/payroll services, then the gateway using each project's Maven wrapper (`./mvnw spring-boot:run`). Inspect each `application.properties` for ports and routes. Start the frontend with `npm ci` and `npm run dev` in `frontend`.

Run the calculator tests from `backend/testingbasics` with `./mvnw test`.
