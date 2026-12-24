package oops_concepts.abstract_classes;

public class SDE extends Employee {
    @Override
    void work() {
        IO.println(name + " writes code");
    }
}
