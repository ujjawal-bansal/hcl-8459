# React state and employee data

This early HRMS exercise renders two components in [App.jsx](src/App.jsx).

- [SampleCode](src/component/SampleCode.jsx) demonstrates state changes with the **Count** and **Pointer** buttons.
- [UseFetchApi](src/component/UseFetchApi.jsx) requests `http://localhost:8080/getemp` on mount and displays the JSON response. Check the browser console if the request fails.

Run `npm ci` followed by `npm run dev` in this directory. The buttons work independently of the employee API. To see records, start a compatible local backend that serves `GET /getemp` on port 8080.

Use `npm run lint` for ESLint and `npm run build` for the Vite bundle. The [parent HRMS dashboard](../README.md) is a separate project.
