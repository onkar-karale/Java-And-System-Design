    package system_design.backend_low_level_design.object_oriented_programming.interfaces;

// =====================================================================
// JAVA INTERFACE:
// - An interface is a completely "abstract contract" grouping related methods with empty bodies but just a signatures.
// - Meaning with an interfaces you can only declare methods/functions and their signatures, but you cannot implement them OR define their bodies.
// - The implementation is done by the classes that implement the interface.
// - When class implements the interface then classes have to provide the body (implementation) for all methods defined in the interface.
// - Use 'implements' (NOT 'extends') for a class to fulfill an interface.
//
// What is the usecase and why we need it?
// - Interfaces are widely use for loose coupling and dependency injection in Java. For example, Spring Boot heavily uses interfaces for Repositories and Services.
// - Interfaces are used to achieve full abstraction and multiple inheritance in Java.
//
// - Key Rules:
//   1. Interfaces CANNOT be used to create objects directly and have NO constructors.
//   2. Interface methods are implicitly 'public' and 'abstract'.
//   3. Interface attributes are implicitly 'public', 'static', and 'final'.
//   4. On implementation, you MUST override all abstract methods.
//   5. Multiple Interfaces: Java does not allow extending multiple classes,
//      but a class CAN implement multiple interfaces separated by commas!
// =====================================================================

public class Interface {

    // Interface 1
    public interface Animal {
        void animalSound(); // contrsct/promise
        void sleep();
    }

    // Implementing a single interface
    public static class Pig implements Animal {
        @Override                 // Meaning "this method fulfills the contract/promise from the interface Animal"
        public void animalSound() {
            IO.println("The pig says: wee wee");
        }

        @Override
        public void sleep() {
            IO.println("Zzz");
        }
    }

    // Multiple-level Inheritance Interfaces example
    public interface FirstInterface {
        void myMethod();
    }

    public interface SecondInterface {
        void myOtherMethod();
    }

    // A single class implementing TWO interfaces at once
    public static class DemoClass implements FirstInterface, SecondInterface {
        @Override
        public void myMethod() {
            IO.println("Implemented from FirstInterface.");
        }

        @Override
        public void myOtherMethod() {
            IO.println("Implemented from SecondInterface.");
        }
    }

    void main() {
        Pig myPig = new Pig();
        myPig.animalSound();
        myPig.sleep();

        DemoClass multi = new DemoClass();
        multi.myMethod();
        multi.myOtherMethod();

        // Creating the Car object. At this point, obj.ms is null.
        Car obj = new Car();
        obj.startEngine();

        System.out.println("\n--- Plugging in Sony ---");
        // At this point, obj.ms is null. Plugging a SonyMusicSystem object into the MusicSystem reference (Polymorphism).
        SonyMusicSystem sony = new SonyMusicSystem();
        obj.setMusicSystem(sony);      // Loose coupling: Car is not tightly coupled to SonyMusicSystem. We can swap it out for any other MusicSystem implementation at runtime.
        obj.playSong();     // Now runs Sony's play() at runtime
        obj.forward(20);
        obj.rewind(15);
        obj.setVolume(75);
        obj.forward(30);

        System.out.println("\n--- Swapping to Bose ---");
        // At this point, obj.ms is null. Plugging a BoseMusicSystem object into the MusicSystem reference (Polymorphism).
        // LOOSE COUPLING IN ACTION:
        // We swap the entire music system at runtime without modifying a single line in Car.
        BoseMusicSystem bose = new BoseMusicSystem();
        obj.setMusicSystem(bose);
        obj.playSong();     // Now runs Bose's play() at runtime
        obj.setVolume(50);
        obj.forward(25);
        obj.rewind(10);
        obj.pauseSong();

        obj.stopEngine();
    }
}

// SUMMARY:
// - Interfaces define pure contracts ('implements') and enable multiple inheritance.
// - Spring Boot uses interfaces heavily for Repositories and Services.
