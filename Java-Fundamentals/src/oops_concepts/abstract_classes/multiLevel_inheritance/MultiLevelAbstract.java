package oops_concepts.abstract_classes.multiLevel_inheritance;

public class MultiLevelAbstract {
    public static void main(String[] args) {
        // Neither Employee nor TechEmployee can be instantiated directly:
        // new Employee("Omkar");                // COMPILE ERROR
        // new TechEmployee("Omkar", "Java");    // COMPILE ERROR

        // 1. Concrete reference: Can access ALL methods across all 3 levels
        BackendSDE dev = new BackendSDE("Omkar", "Java & Spring Boot");
        dev.markAttendance(); // From Employee (Level 1)
        dev.attendMeetings(); // Overridden in TechEmployee (Level 2)
        dev.work();           // Overridden in BackendSDE (Level 3)
        dev.writeCode();      // Overridden in BackendSDE (Level 3)

        System.out.println("--- Polymorphic References ---");

        // 2. Level 2 reference: Can call Employee + TechEmployee methods
        TechEmployee techRef = new BackendSDE("Sundar", "Go");
        techRef.attendMeetings();
        techRef.writeCode();

        // 3. Level 1 reference: Can ONLY call methods declared in Employee
        Employee empRef = new BackendSDE("Riya", "Node.js");
        empRef.work();
        // empRef.writeCode(); // COMPILE ERROR: Employee doesn't know about writeCode()
    }
}
