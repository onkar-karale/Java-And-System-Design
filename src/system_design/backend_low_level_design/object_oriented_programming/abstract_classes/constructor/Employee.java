package oops_concepts.abstract_classes.constructor;

public abstract class Employee {
    int empid;
    String name;

    // 1. CONSTRUCTORS (Allowed!):
    // - Even though 'new Employee()' is illegal, an abstract class CAN have a constructor
    //   so subclasses can initialize these shared fields cleanly using super(empid, name).
    // - If you don't write one, Java provides a default no-arg constructor automatically.

    Employee(int eId, String name) {
        this.empid = eId;
        this.name = name;
    }


    // 2. CONCRETE METHOD (Shared Default Behavior):
    // - Inherited and reused as-is by every subclass (SDE, HR, etc.) -> avoids code duplication.
    // - Default access modifier here is PACKAGE-PRIVATE (unlike interfaces, which are implicitly 'public').
    void markAttendance(boolean flag) {
        System.out.println(name + (flag ? " is present" : " is absent"));
    }

    // 3. ABSTRACT METHOD (Forced Subclass Behavior):
    // - No method body! Every concrete subclass (SDE, HR) MUST override and implement work().
    // - If a subclass does NOT implement work(), that subclass must also be declared 'abstract'.
    abstract void work();
}