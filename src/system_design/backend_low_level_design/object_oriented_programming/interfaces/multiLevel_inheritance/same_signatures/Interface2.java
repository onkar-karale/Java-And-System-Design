package oops_concepts.interfaces.multiLevel_inheritance.same_signatures;

public interface Interface2 extends Interface1 {
    void method();    // Exact same signature as Interface1.method() — merged into one contract requirement
}
