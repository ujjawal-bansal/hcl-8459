# Node.js unit tests

From [Frontend-Testing](../), run `npm test` with Node.js 24. The test script invokes the built-in `node --test` runner. No separate test framework is required.

[app.test.js](test/app.test.js) checks two greeting functions and injects a mock payment function into `processOrder`. It verifies the result and the payment call without contacting a payment provider.

Integration tests exercise multiple components together. End-to-end tests exercise a complete user flow. This folder contains unit tests.
