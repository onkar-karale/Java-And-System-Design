package oops_concepts.interfaces.multiLevel_inheritance.distinct_methods;

public class C implements I2 {
    @Override         // Meaning "this method fulfills the contract/promise from the interface I1
    public void fun(){
        System.out.println("fun() method from I1 interface");
    }

    @Override         // Meaning "this method fulfills the contract/promise from the interface I2
    public void fun1() {
        System.out.println("fun1() method from I2 interface");
    }
}
