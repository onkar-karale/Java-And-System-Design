package oops_concepts.abstract_classes;

public class Client {
    public static void main(String[] args) {
        // Employee e = new Employee(); // <-- COMPILE-TIME ERROR! Cannot instantiate an abstract class.

        // Polymorphism: Abstract reference pointing to a concrete SDE object
        Employee e1 = new SDE();
        e1.empid = 1;
        e1.name = "Sundar";
        e1.markAttendance(true); // Runs shared concrete method inherited from Employee
        e1.work();               // Runtime dispatch runs SDE's overridden work()

        // Polymorphism: Abstract reference pointing to a concrete HR object
        Employee e2 = new HR();
        e2.empid = 2;
        e2.name = "XYZ";
        e2.markAttendance(true); // Runs shared concrete method inherited from Employee
        e2.work();               // Runtime dispatch runs HR's overridden work()
    }
}

// SUMMARY:
// - Abstract classes ('extends') provide partial abstraction: shared instance state + concrete methods + abstract methods.
// - Cannot be instantiated directly, CAN have constructors (called via super()), and do NOT support multiple inheritance.
// - Choose Abstract Class for IS-A hierarchies with shared state/code; choose Interface for CAN-DO contracts & loose coupling.