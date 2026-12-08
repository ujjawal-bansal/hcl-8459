# React Testing with Jest

This example tests the welcome heading and a counter interaction with Jest, React Testing Library and user-event.

| Command | Purpose |
| --- | --- |
| `npm ci` | Install locked dependencies |
| `npm test` | Run React tests |
| `npm run test:node` | Run the separate Node greeting test |
| `npm run test:watch` | Watch React tests |
| `npm run test:coverage` | Generate coverage locally |
| `npm run build` | Build the Vite application |

`src/utils/math.js` contains arithmetic practice functions, including divide-by-zero handling; these helpers do not yet have dedicated tests. Generated coverage is ignored by Git.

## Original Vite template notes

# React + Vite

This template provides a minimal setup to get React working in Vite with HMR and some ESLint rules.

Currently, two official plugins are available:

- [@vitejs/plugin-react](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react) uses [Oxc](https://oxc.rs)
- [@vitejs/plugin-react-swc](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react-swc) uses [SWC](https://swc.rs/)

## React Compiler

The React Compiler is not enabled on this template because of its impact on dev & build performances. To add it, see [this documentation](https://react.dev/learn/react-compiler/installation).

## Expanding the ESLint configuration

If you are developing a production application, we recommend using TypeScript with type-aware lint rules enabled. Check out the [TS template](https://github.com/vitejs/vite/tree/main/packages/create-vite/template-react-ts) for information on how to integrate TypeScript and [`typescript-eslint`](https://typescript-eslint.io) in your project.
