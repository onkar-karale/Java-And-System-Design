package oops_concepts.abstract_classes.constructor;

public class Client {
    public static void main(String[] args) {
        // Employee e = new Employee(); // <-- COMPILE-TIME ERROR! Cannot instantiate an abstract class.

        Employee e1 = new SDE(1, "ABC", 8);
        e1.markAttendance(true); // Runs shared concrete method inherited from Employee
        e1.work();               // Runtime dispatch runs SDE's overridden work()

        Employee e2 = new HR(2, "XYZ", 6);
        e2.markAttendance(false); // Runs shared concrete method inherited from Employee
        e2.work();                // Runtime dispatch runs HR's overridden work()
    }
}
