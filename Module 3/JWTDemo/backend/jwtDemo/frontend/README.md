# JWT demo frontend

A React and Vite client for the [Spring Boot API](../backend/). This training example is based on [dhanesh-abes/jwtDemo](https://github.com/dhanesh-abes/jwtDemo).

## Run locally

1. Set `JWT_SECRET` for the backend beside this frontend. See the [JWT examples](../../../README.md) for the separate projects.
2. With JDK 25, run `sh mvnw spring-boot:run` from `../backend/` on macOS or Linux. On Windows use `mvnw.cmd spring-boot:run`. Use one backend at a time on port 8080.
3. In this frontend directory, run `npm ci` followed by `npm run dev`. Open the URL printed by Vite.
4. Register a test account, sign in and try creating a post. Run `npm run lint` and `npm run build` to check the frontend.

## How requests work

[AuthForm.jsx](src/AuthForm.jsx) handles registration and login. [The Axios client](src/api.js) targets `http://localhost:8080/api/v1` and reads the token from local storage for the Bearer header. [App.jsx](src/App.jsx) loads posts and clears the token and username at logout.
