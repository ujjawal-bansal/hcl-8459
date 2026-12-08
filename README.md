# HCL 8459 — Java & Full-Stack Learning

Java exercises, Spring Boot projects, React examples and testing practice from HCL training. Each project is independent; there is no single root build command.

## Learning path

| Stage | Folder | Topics |
| --- | --- | --- |
| Core Java | [Module1](Module1/) | OOP, inheritance, collections, functional interfaces, generics, exceptions, streams, records, sealed classes, Optional and switch expressions |
| Spring foundations | [Module 2](Module%202/) | Singleton pattern, constructor/setter/field injection and layered application design |
| Early backend practice | [hrms](hrms/) | Employee controller, model and in-memory repository |
| Database-backed CRUD | [HCLHRMS](HCLHRMS/) | REST endpoints, Spring Data JPA and MySQL persistence |
| Attendance backend | [HRMS Database](HRMS%20Database/) | Employee-attendance relationship, check-in/check-out and duplicate checks |
| React frontend | [HRMS Frontend](HRMS%20Frontend/) | Routing, demo login/register, employee dashboard and API calls |
| Security | [Module 3/JWTDemo](Module%203/JWTDemo/) | Spring Security, BCrypt and JWT authentication |
| Deployment | [jwtDemo](jwtDemo/) | Full-stack JWT reference, Docker builds, Nginx and MySQL Compose |
| Microservices | [HRMS using Microservices](HRMS%20using%20Microservices/) | Eureka, API Gateway, attendance/payroll services and integrated frontend |
| JavaScript testing | [Frontend-Testing](Frontend-Testing/) | Node test runner, assertions, mocking and dependency injection |
| React testing | [Module 3/jest-demo-react](Module%203/jest-demo-react/) | Jest, React Testing Library, Node tests and coverage |
| JUnit basics | [testingbasics](HRMS%20using%20Microservices/backend/testingbasics/) | Calculator unit tests and assertions — 8 December 2026 |
| Mockito | [mokitobasics](mokitobasics/) | Mocking repositories, stubbing and service verification — 8 December 2026 |

Earlier learning versions are preserved in [HRMSDatabase](HRMSDatabase/) (H2 and OpenAPI CRUD) and [HRMS Frontend/my-react-app](HRMS%20Frontend/my-react-app/) (React state, effects and an initial API fetch). These are separate examples, not the current attendance backend or frontend.

Additional material: [Assessments](Assessment/), [Certifications](Certifications/), and [scratch Java practice](sample/).

## Project structure

The folder names and existing project layouts are retained so earlier exercises remain accessible. The complete microservices application is grouped under `HRMS using Microservices/`, with independent services in `backend/` and the UI in `frontend/`.

The HRMS projects represent different learning stages. Their endpoints, models and database settings differ; choose the backend documented by a frontend instead of assuming they are interchangeable. The nested JWT reference and the top-level JWT deployment example are both retained, with source attribution in their READMEs.

## Running examples

- **Java/Spring:** inspect the project's `pom.xml` for its Java version, then use its Maven wrapper: `./mvnw test` or `./mvnw spring-boot:run`. On Windows use `mvnw.cmd`.
- **React/Vite:** run `npm ci` and `npm run dev` from the selected frontend folder. Use `npm run build` where that script exists.
- **Testing:** run `npm test` in `Frontend-Testing` or `Module 3/jest-demo-react`; the Jest project also provides `npm run test:node` and `npm run test:coverage`.
- **Configuration:** MySQL-backed examples require `DB_PASSWORD`; JWT examples require `JWT_SECRET`. Set these in the application process or IDE run configuration. Spring does not automatically load a `.env` file.
- **Generated files:** dependencies, Maven targets, frontend builds, coverage reports and IDE settings are ignored by Git.

## Learning history

See the [Module 2 learning log](Module%202/LEARNING_LOG.md) and the concept-focused Git commits. Historical lesson dates are recorded only where supported; file modification dates are not treated as proof of a lesson date.
