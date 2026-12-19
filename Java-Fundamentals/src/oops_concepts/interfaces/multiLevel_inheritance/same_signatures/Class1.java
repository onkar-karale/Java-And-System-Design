package oops_concepts.interfaces.multiLevel_inheritance.same_signatures;

public class Class1 implements Interface2 {
    @Override
    public void method() {
        System.out.println("Single implementation satisfies both Interface1 and Interface2");
    }
}
