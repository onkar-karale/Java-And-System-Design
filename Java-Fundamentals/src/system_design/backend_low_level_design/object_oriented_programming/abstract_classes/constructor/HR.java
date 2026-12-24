package oops_concepts.abstract_classes.constructor;

public class HR extends Employee {

    int dailyWorkHours;
    HR(int eId, String name, int dwh) {
        super(eId, name); // Invokes abstract parent's constructor FIRST
        this.dailyWorkHours = dwh; // Initializes HR-specific field
    }

    @Override
    void work() {
        System.out.println(name + " gives appraisals for " + dailyWorkHours + " hrs/day.");
    }
}
