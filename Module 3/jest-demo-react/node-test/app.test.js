import test from 'node:test'
import assert from 'node:assert/strict'
import { greet } from './app.js'

test('greets a person by name', () => {
  assert.equal(greet('World'), 'Hello, World')
})
