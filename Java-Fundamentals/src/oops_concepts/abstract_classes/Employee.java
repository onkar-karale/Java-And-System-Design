package oops_concepts.abstract_classes;

// =====================================================================
// JAVA ABSTRACT CLASSES
// - An abstract class sits in the middle of the abstraction spectrum:
//     Concrete Class (100% Concrete, objects allowed)
//       -> Abstract Class (Partial Abstraction: shared state + concrete & abstract methods)
//       -> Interface (Pure Contract: 100% Abstract* behavior blueprint)
// - It lets you share common state (instance variables) and common behavior
//   (concrete methods) across closely related subclasses, while forcing each
//   subclass to define its own specialized behavior (abstract methods).
// - Use 'extends' (NOT 'implements') for a subclass to inherit an abstract class.
//
// Exact Meaning of the 'abstract' Keyword:
// - On a class  (abstract class Employee): No direct object creation allowed (new Employee() = Compile Error).
// - On a method (abstract void work();):   No method body; concrete subclasses MUST override and define it.
//
// What is the usecase and why we need it? (LLD Rule of Thumb)
// - Models an IS-A hierarchy with shared state & base logic (e.g., Employee -> SDE, HR; Vehicle; BaseNotification).
// - Use an Abstract Class when closely related classes share common fields and default base code,
//   so you avoid duplicating that code across every subclass.
//   (Contrast with Interface: CAN-DO capability / loose coupling across unrelated classes.)
// =====================================================================

// Holds shared state, constructor(if defined), shared method, and abstract contract
public abstract class Employee {
    int empid;
    String name;

    // CONCRETE METHOD (Shared Default Behavior):
    // - Inherited and reused as-is by every subclass (SDE, HR, etc.) -> avoids code duplication.
    // - Default access modifier here is PACKAGE-PRIVATE (unlike interfaces, which are implicitly 'public').
    void markAttendance(boolean flag) {
        System.out.println(name + (flag ? " is present" : " is absent"));
    }

    // ABSTRACT METHOD (Forced Subclass Behavior):
    // - No method body! Every concrete subclass (SDE, HR) MUST override and implement work().
    // - If a subclass does NOT implement work(), that subclass must also be declared 'abstract'.
    abstract void work();
}

// SUMMARY:
// - Employee defines the common blueprint: shared fields (empid, name) + shared logic (markAttendance) + forced contract (work).
// - Subclasses inherit this using 'extends' (single inheritance only — no multiple inheritance).