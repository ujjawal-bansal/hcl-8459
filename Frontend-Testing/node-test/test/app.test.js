import { greet, greetingInHindi, processOrder } from '../../app.js';
import {test, describe, mock} from 'node:test';
import assert from 'node:assert';
// test and assert are built-in modules in Node.js, so you don't need to install them separately.
// they are used for writing and running tests in Node.js applications.

describe("order feature, ", () => {
    test("that it processes the order correctly", () => {
        // mock function is needed to test the processOrder 
        // function without actually calling the external payment gateway.
        // we are not calling the original function because it will make an 
        // actual API call to the payment gateway, 
        // which we don't want to do in a test environment because it can be slow,
        // unreliable, and may incur costs.
        const mockedProcessPayment = mock.fn((amount) => {
            return {id: 123, amount};
        });
        // mock.fn allows us to create a mock function 
        // that we can use in place of the original processPayment function.

        const expected = {id: 123, amount: 100};
    const actual = processOrder({amount: 100},{processPayment: mockedProcessPayment});
    // we have written processPayment: mockedProcessPayment as a dependency injection 
    // to the processOrder function.
    // which means that we are passing the mockedProcessPayment function 
    // as a dependency to the processOrder function.
    // if we don't do this, the processOrder function will call the original processPayment function
    assert.deepStrictEqual(actual, expected);
    assert.strictEqual(mockedProcessPayment.mock.callCount(), 1);
    assert.deepStrictEqual(mockedProcessPayment.mock.calls[0].arguments, [100]);
    });
    
});


describe ("greeting function, ", () => {
    //describe is a function that groups related tests together. 
    // It takes two arguments: a string that describes the group 
    // of tests, and a callback function that contains the actual test cases.
    // in simple words, it is used to group related tests together and 
    // provide a description for the group.
    test("greet return the greeting msg", () => {
    const expected = "Hello, Ujjawal!";
    const actual = greet("Ujjawal");
    
    assert.strictEqual(actual, expected);
    // this function checks if the actual output of the greet function matches the expected output.
});
});
test("greet return hindi greeting msg", () => {
    const expected = "Namaste, Duniya!";
    const actual = greetingInHindi("Duniya");
    
    assert.strictEqual(actual, expected);
    // this function checks if the actual output of the greet function matches the expected output.
});


