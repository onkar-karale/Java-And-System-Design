package oops_concepts.abstract_classes;

public class HR extends Employee {
    @Override
    void work() {
        IO.println(name + " gives appraisals");
    }
}
