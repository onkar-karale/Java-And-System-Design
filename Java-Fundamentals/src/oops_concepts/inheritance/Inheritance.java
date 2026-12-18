package oops_concepts.inheritance;

// =====================================================================
// TOPIC 10: JAVA INHERITANCE
// - Allows one class to inherit attributes and methods from another class.
// - Terminology:
//   - Superclass (parent): The class being inherited from.
//   - Subclass (child)   : The class that inherits using 'extends'.
// - 'protected' modifier: Allows subclasses to access parent fields directly.
// - 'final' class: Prevents any other class from extending it.
// - Why use it? Code reusability—write shared fields/methods once in parent.
// - Note: Java supports single class inheritance (a class can only extend
//   ONE parent class). For multiple inheritance, use Interfaces.
// =====================================================================

public class Inheritance {

    // Superclass (Parent)
    static class Vehicle {
        protected String brand = "Ford"; // Accessible to subclasses

        public void honk() {
            IO.println("Tuut, tuut!");
        }
    }

    // Subclass (Child) inherits brand and honk() from Vehicle
    static class Car extends Vehicle {
        private String modelName = "Mustang";

        public String getModelName() {
            return modelName;
        }
    }

    // Final class cannot be inherited
    static final class SealedTruck {
        String info = "Cannot be extended by any subclass.";
    }
    // static class MiniTruck extends SealedTruck {} // Compilation error!

    static class Calculator {
        public int add(int a, int b) {
            return a + b;
        }
        public int subtract(int a, int b) {
            return a - b;
        }
    }

    static class Advcalculator extends Calculator {
        public int multiply(int a, int b) {
            return a * b;
        }
        public int divide(int a, int b) {
            if (b == 0) {
                throw new IllegalArgumentException("Cannot divide by zero.");
            }
            return a / b;
        }
    }

    void main() {
        Car myCar = new Car();
//        Calculator calc = new Calculator();
        Advcalculator advCalc = new Advcalculator();

        // Calling method inherited from Vehicle superclass
        myCar.honk();
        int add = advCalc.add(5, 3);
        int subtract = advCalc.subtract(5, 3);
        int multiply = advCalc.multiply(5, 3);
        int divide = advCalc.divide(5, 3);

        // Accessing inherited 'brand' field + Car's own 'modelName'
        IO.println(myCar.brand + " " + myCar.getModelName());
        IO.println("Addition: " + add);
        IO.println("Subtraction: " + subtract);
        IO.println("Multiplication: " + multiply);
        IO.println("Division: " + divide);

        Point P = new Point(1, 2);
        P.display();
        ThreedPoint Q = new ThreedPoint(1, 2, 3);
        Q.display();

        // Polymorphism: a Point reference holding a ThreedPoint
        Point ref = new ThreedPoint(4, 5, 6); // Upcasting: ThreedPoint object referenced by Point type
        ref.display(); // Calls ThreedPoint's display() due to dynamic method dispatch
    }
}

// SUMMARY:
// - Use 'class Child extends Parent' to inherit fields and methods.
// - Use 'protected' for fields meant to be shared with subclasses.
// - Mark a class 'final' to block inheritance.
