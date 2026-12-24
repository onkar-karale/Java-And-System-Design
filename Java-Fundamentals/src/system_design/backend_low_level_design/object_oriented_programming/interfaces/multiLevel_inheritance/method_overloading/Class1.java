package oops_concepts.interfaces.multiLevel_inheritance.method_overloading;

public class Class1 implements Interface2 {
    @Override
    public void method() {
        System.out.println("Method from Interface1");
    }

    @Override
    public void method(int x) {
        System.out.println("Method from Interface2 with parameter: " + x);
    }
}
