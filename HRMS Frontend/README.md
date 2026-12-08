# HRMS Frontend — React Attendance Portal

React Router practice with home, registration, demo login and protected dashboard screens. Login is local component state, not server-backed authentication. The dashboard lists and searches employees using the `HCLHRMS` API contract.

Run `npm ci`, then `npm run dev`. Set `VITE_API_BASE_URL=http://localhost:8080` to connect to the default HCLHRMS port; the current fallback is port 8081. `npm run build` creates a production build and `npm run lint` runs Oxlint.

The current application runs from this folder. The earlier `my-react-app/` project is preserved separately for its state/effect and initial API-fetch examples. The reusable `useFetchApi` hook is retained as a practice example; its current implementation produces a React set-state-in-effect lint warning.

## Original Vite template notes

# React + Vite

This template provides a minimal setup to get React working in Vite with HMR and some Oxlint rules.

Currently, two official plugins are available:

- [@vitejs/plugin-react](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react) uses [Oxc](https://oxc.rs)
- [@vitejs/plugin-react-swc](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react-swc) uses [SWC](https://swc.rs/)

## React Compiler

The React Compiler is not enabled on this template because of its impact on dev & build performances. To add it, see [this documentation](https://react.dev/learn/react-compiler/installation).

## Expanding the Oxlint configuration

If you are developing a production application, we recommend using TypeScript with type-aware lint rules enabled. Check out the [TS template](https://github.com/vitejs/vite/tree/main/packages/create-vite/template-react-ts) for information on how to integrate TypeScript and Oxlint's TypeScript related rules in your project.
