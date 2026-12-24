package oops_concepts.interfaces.multiLevel_inheritance.method_overloading;

public class Main {
    public static void main(String[] args) {
        Class1 obj = new Class1();
        obj.method();          // Calls method() from Interface1
        obj.method(42);       // Calls method(int x) from Interface2
    }
}
