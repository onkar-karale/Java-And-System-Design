package oops_concepts.constructors;

// Shallow Copy vs. Deep Copy
// When duplicating objects in Java, understanding whether you are copying the reference or the underlying heap
// object prevents unintended side effects.

// 1. Shallow Copy (Reference Assignment):
// - Copies the reference of the original object to a new variable.
// - Both variables point to the same object in memory.
// - Executed via simple assignment: Student s2 = s1;
// Creates only a new reference variable on the Stack.
// Both s1 and s2 hold the exact same heap address (e.g., @123 ). Modifying s2.age = 40 mutates the shared object, so s1.age also becomes 40 .

// 2. Deep Copy (Copy Constructor):
// - Creates a new object and copies the values of all fields from the original object.
// - The new object is independent of the original object.
// - Requires manual implementation or using serialization.
// Executed via constructor: Student s4 = new Student(s3);
// Allocates a brand-new object in the Heap at a distinct address (e.g., @455 ).
// Copies all attribute values from s3 ( @123 ) into s4 ( @455 ).
// Modifying s4.age = 40 leaves s3.age completely untouched.

public class ShallowAndDeepCopy {

    static class Student {
        int rollNo;
        int age;
        String name;

        // Constructor for creating a new Student object
        public Student(int rollNo, int age, String name) {
            this.rollNo = rollNo;
            this.age = age;
            this.name = name;
        }

        // Copy constructor for deep copy
        public Student(Student other) {
            this.rollNo = other.rollNo;
            this.age = other.age;
            this.name = other.name;
        }
    }

    public static void main(String[] args){
        // --- SHALLOW COPY ---
        Student s1 = new Student(10, 20, "Riya"); // Heap @123
        Student s2 = s1; // Stack reference copy -> also points to @123
        s2.age = 40;
        System.out.println("s1.age after s2 change: " + s1.age); // Prints 40 (mutated!)
// --- DEEP COPY ---
        Student s3 = new Student(10, 20, "Kabir"); // Heap @300
        Student s4 = new Student(s3); // Heap @455 (new independent object)
        s4.age = 40;
        System.out.println("s3.age after s4 change: " + s3.age); // Prints 20 (unchanged!)
        }
}
