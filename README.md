# HCL 8459 — Java & Full-Stack Learning

Java exercises, Spring Boot projects, React examples and testing practice from HCL training. Choose a project folder before running any build commands.

## Learning path

| Stage | Folder | Topics |
| --- | --- | --- |
| Core Java | [Module1](Module1/) | OOP, inheritance, collections, functional interfaces, generics, exceptions, streams, records, sealed classes, Optional and switch expressions |
| Spring foundations | [Module 2](Module%202/) | Singleton pattern, constructor/setter/field injection and layered application design |
| Early backend practice | [hrms](hrms/) | MVC routes and a calculation service for the arithmetic demo |
| Database-backed CRUD | [HCLHRMS](HCLHRMS/) | REST endpoints, Spring Data JPA and MySQL persistence |
| Attendance backend | [HRMS Database](HRMS%20Database/) | Employee-attendance relationship, check-in/check-out and duplicate checks |
| React frontend | [HRMS Frontend](HRMS%20Frontend/) | Routing, demo login/register, employee dashboard and API calls |
| Security | [Module 3/JWTDemo](Module%203/JWTDemo/) | Spring Security, BCrypt and JWT authentication through an account service |
| Deployment | [jwtDemo](jwtDemo/) | Full-stack JWT reference, Docker builds, Nginx and a MySQL-only development Compose file |
| Microservices | [HRMS using Microservices](HRMS%20using%20Microservices/) | Eureka, API Gateway, attendance/payroll services and integrated frontend |
| JavaScript testing | [Frontend-Testing](Frontend-Testing/) | Node test runner, assertions, mocking and dependency injection |
| React testing | [Module 3/jest-demo-react](Module%203/jest-demo-react/) | Jest, React Testing Library, Node tests and coverage |
| JUnit basics | [testingbasics](HRMS%20using%20Microservices/backend/testingbasics/) | Calculator unit tests and assertions — 8 December 2026 |
| Mockito | [mokitobasics](mokitobasics/) | Mocking repositories, stubbing and service verification — 8 December 2026 |

Earlier learning versions are preserved in [HRMSDatabase](HRMSDatabase/) (H2 and OpenAPI CRUD) and [HRMS Frontend/my-react-app](HRMS%20Frontend/my-react-app/) (React state, effects and an initial API fetch). These are separate examples, not the current attendance backend or frontend.

Additional material: [Assessments](Assessment/), [Certifications](Certifications/), and [scratch Java practice](sample/).

## Project structure

The folder names and existing project layouts are retained so earlier exercises remain accessible. The complete microservices application is grouped under `HRMS using Microservices/`, with independent services in `backend/` and the UI in `frontend/`.

The attendance controllers translate service results into HTTP status codes and messages. Each attendance service checks employees and records times through Spring Data repositories.

The HRMS projects represent different learning stages. Their endpoints, models and database settings differ; choose the backend documented by a frontend instead of assuming they are interchangeable. The nested JWT reference and the top-level JWT deployment example are both retained, with source attribution in their READMEs.

## Running examples

- **Java and Spring** — Check the Java version in the project’s `pom.xml`. Where a wrapper is present, use `./mvnw test` or `./mvnw spring-boot:run` from that directory. On Windows use `mvnw.cmd`. The Day8 and Day9 projects in [Module 2](Module%202/) use an installed Maven, for example `mvn test`.
- **React/Vite:** run `npm ci` and `npm run dev` from the selected frontend folder. Use `npm run build` where that script exists.
- **Testing:** run `npm test` in `Frontend-Testing` or, after `npm ci`, in `Module 3/jest-demo-react`. The Jest project also provides `npm run test:node` and `npm run test:coverage`.
- **Configuration:** MySQL-backed examples require `DB_PASSWORD`; JWT examples require `JWT_SECRET`. Set these in the application process or IDE run configuration. Spring does not automatically load a `.env` file.
- **Generated files:** dependencies, Maven targets, frontend builds, coverage reports and IDE settings are ignored by Git.

## Learning history

See the [Module 2 learning log](Module%202/LEARNING_LOG.md) and the concept-focused Git commits. Historical lesson dates are recorded only where supported; file modification dates are not treated as proof of a lesson date.
