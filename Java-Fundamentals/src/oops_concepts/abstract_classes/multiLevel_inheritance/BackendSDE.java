package oops_concepts.abstract_classes.multiLevel_inheritance;

class BackendSDE extends TechEmployee {

    BackendSDE(String name, String techStack) {
        super(name, techStack); // Calls Level 2 (TechEmployee) constructor
    }

    @Override
    void work() {
        System.out.println(name + " designs scalable APIs and databases.");
    }

    @Override
    void writeCode() {
        System.out.println(name + " writes backend code in " + techStack + ".");
    }
}
