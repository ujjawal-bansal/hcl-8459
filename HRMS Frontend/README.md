# HRMS frontend

A React Router exercise with registration, demo login and an employee dashboard. Login state lives in React. The [dashboard](src/components/Dashboard.jsx) fetches records from [HCLHRMS](../HCLHRMS/README.md) and supports lookup by employee ID.

## Run locally

1. Start the HCLHRMS backend on port 8080.
2. In this folder, set `VITE_API_BASE_URL=http://localhost:8080` in `.env.local` before starting Vite. [The API configuration](src/api.js) falls back to port 8081.
3. Run `npm ci` and then `npm run dev`. Open the URL Vite prints and use the demo login to reach the dashboard.

The dashboard calls `GET /getemp` for the list and `GET /getempbyid?empId=...` for search. The separate attendance backend on port 8081 uses a different API contract.

Run `npm run build` to build the app and `npm run lint` to run Oxlint. The [useFetchApi hook](src/components/useFetchApi.js) is retained as a separate exercise. The [earlier React project](my-react-app/README.md) has its own package manifest and entry point.
