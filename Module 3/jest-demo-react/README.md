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

[App.test.jsx](src/App.test.jsx) checks the **Get started** heading, clicks **Count is 0** and verifies that the button changes to **Count is 1**. The [Node test](node-test/app.test.js) runs separately from Jest.
