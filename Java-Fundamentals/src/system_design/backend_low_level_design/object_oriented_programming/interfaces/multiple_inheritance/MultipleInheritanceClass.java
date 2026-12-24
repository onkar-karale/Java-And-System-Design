package oops_concepts.interfaces.multiple_inheritance;

public class MultipleInheritanceClass {

    // Multiple-level Inheritance Interfaces example
    public interface FirstInterface {
        void myMethod();
    }

    public interface SecondInterface {
        void myOtherMethod();
    }

    // A single class implementing TWO interfaces at once
    public static class DemoClass implements FirstInterface, SecondInterface {
        @Override
        public void myMethod() {
            IO.println("Implemented from FirstInterface.");
        }

        @Override
        public void myOtherMethod() {
            IO.println("Implemented from SecondInterface.");
        }
    }


    public void main(String[] args) {
        DemoClass multi = new DemoClass();
        multi.myMethod();
        multi.myOtherMethod();
    }
}
