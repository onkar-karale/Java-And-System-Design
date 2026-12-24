package oops_concepts.abstract_classes.constructor;

public class SDE extends Employee {

    int dailyWorkHours;
    SDE(int eId, String name, int dwh) {
        super(eId, name); // Invokes abstract parent's constructor FIRST
        this.dailyWorkHours = dwh; // Initializes SDE-specific field
    }

    @Override
    void work() {
        System.out.println(name + " writes code for " + dailyWorkHours + " hrs/day.");
    }
}
