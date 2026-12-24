package oops_concepts.abstract_classes.multiLevel_inheritance;

public abstract class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    // Concrete method: Shared by everyone
    void markAttendance() {
        System.out.println(name + " marked attendance.");
    }

    // Two abstract methods left for subclasses
    abstract void work();
    abstract void attendMeetings();
}
