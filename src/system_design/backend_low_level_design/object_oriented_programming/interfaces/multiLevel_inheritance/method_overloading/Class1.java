package oops_concepts.interfaces.multiLevel_inheritance.method_overloading;

public class Class1 implements Interface2 {
    @Override
    public void method() {
        IO.println("Method from Interface1");
    }

    @Override
    public void method(int x) {
        IO.println("Method from Interface2 with parameter: " + x);
    }
}
