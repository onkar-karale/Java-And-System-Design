package oops_concepts.abstract_classes.multiLevel_inheritance;

class BackendSDE extends TechEmployee {

    BackendSDE(String name, String techStack) {
        super(name, techStack); // Calls Level 2 (TechEmployee) constructor
    }

    @Override
    void work() {
        IO.println(name + " designs scalable APIs and databases.");
    }

    @Override
    void writeCode() {
        IO.println(name + " writes backend code in " + techStack + ".");
    }
}
