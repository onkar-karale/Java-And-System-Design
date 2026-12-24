package oops_concepts.abstract_classes.multiLevel_inheritance;

// - Implements attendMeetings() so lower tech roles don't have to repeat it.
// - Leaves work() unimplemented (allowed ONLY because TechEmployee is also 'abstract').
// - Adds its own new abstract method: writeCode().
abstract class TechEmployee extends Employee {
    String techStack;

    TechEmployee(String name, String techStack) {
        super(name); // Calls Level 1 (Employee) constructor
        this.techStack = techStack;
    }

    // Overrides ONE method from Level 1
    @Override
    void attendMeetings() {
        System.out.println(name + " attends daily tech standup.");
    }

    // Adds a new abstract method for concrete tech roles
    abstract void writeCode();
}
