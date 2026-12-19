package oops_concepts.interfaces.multiLevel_inheritance.same_signatures;

public class Main {
    public static void main(String[] args) {
        Class1 obj = new Class1();
        obj.method();          // Calls method() from Interface1 and Interface2 (merged contract)
        // Valid: C implements Interface2 which extends Interface1 -> calls C's method()
    }
}
