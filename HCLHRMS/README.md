# HCLHRMS — Employee CRUD with JPA

This project develops the original layered employee example into a MySQL-backed REST API. `Employee` is a JPA entity; `EmployeeRepo` extends `JpaRepository`; the service and controller use constructor injection.

Endpoints include `POST /addemp`, `GET /getemp`, `GET /getempbyid?empId=...`, `POST /addbulkemps`, `DELETE /deletebyid?empId=...` and `PUT /updatebyid?empId=...&updatedEmail=...`.

Create the MySQL database `HRMS_Database` and set `DB_PASSWORD` in the application environment. Override `SPRING_DATASOURCE_URL` and `SPRING_DATASOURCE_USERNAME` if needed. Run `./mvnw spring-boot:run`; the default HTTP port is 8080.

The [HRMS Frontend](../HRMS%20Frontend/) dashboard uses this API contract. Set `VITE_API_BASE_URL=http://localhost:8080` for that frontend, or configure this backend's `SERVER_PORT` to match the frontend.

`./mvnw -DskipTests package` checks compilation and packaging. Application-context tests require a configured database.
