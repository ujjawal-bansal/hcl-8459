export const greet= (name) => {
    return `Hello, ${name}!`;
}

export const greetingInHindi = (name) => {
    return `Namaste, ${name}!`;
};


export const processOrder = (order, dependencies = { processPayment }) => {
    //apply logic
    // call payment gateway
    const paymentInfo= dependencies.processPayment(order.amount);
    return paymentInfo; 
    
};

//Implementation
const processPayment = (amount) => {
    // API to call external payment gateway
    console.log("i am original processPayment");
    return {id: 123, amount};
}