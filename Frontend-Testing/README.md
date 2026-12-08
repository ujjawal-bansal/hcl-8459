# Node.js Testing Basics

Practice using Node's built-in `node:test` and `node:assert` modules; no test framework installation is needed.

Run `npm test` to check English/Hindi greeting functions and order processing. The order test injects a `mock.fn` payment function, checks its result, and verifies that it was called once with the expected amount.

Files:

- `app.js`: functions under test and a simulated payment implementation.
- `node-test/test/app.test.js`: grouped tests, assertions and mocking.
- `node-test/readme.md`: original practice notes.
