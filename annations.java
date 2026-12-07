
/**
 * This class is used to store a person's details.
 * @class
 */
class Person {

    /**
     * Create a new person.
     * @param {string} name - Person's name
     * @param {number} age - Person's age
     */
    constructor(name, age) {
        /** @type {string} */
        this.name = name;

        /** @type {number} */
        this.age = age;
    }

    greet() {
        console.log(`Hello, my name is ${this.name} and I am ${this.age} years old`);
    }
}


const person1 = new Person("Adhi", 21);

person1.greet();
