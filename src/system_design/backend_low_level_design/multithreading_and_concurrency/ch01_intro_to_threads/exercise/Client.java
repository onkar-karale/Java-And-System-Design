package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.exercise;

// A class Client with main method that prints: I am the main class
// Client class should create a new thread and invoke code in a class called Adder.
// The Adder class should print: I am the Adder class
// Client class should create a new thread and invoke code in a class called Subtractor.
// The Subtractor class should print: I am the Subtractor class

// Class	    Role
// Client	    Entry point. Starts the program and launches two threads.
// Adder	    A task that prints I am the Adder class.
// Subtractor	A task that prints I am the Subtractor class.

// A thread is an independent path of execution inside your program. Every Java program starts with one thread, called main.
// The goal is to make main create two more threads, one to run Adder's code and one to run Subtractor's code.

public class Client {
    public static void main(String[] args) {
        IO.println("I am the main class");

        // Create a new thread for Adder
        // new Adder() creates the task object.
        // new Thread(...) creates a thread and hands it that task.
        Adder add = new Adder();
        Thread adderThread = new Thread(add);
        adderThread.start();
        // start() asks the JVM to create a real OS-level thread, and that new thread calls Adder.run().
        // From here on, two threads are alive: main and adderThread.

        // Create a new thread for Subtractor
        // new Subtractor() creates the task object.
        // new Thread(...) creates a thread and hands it that task.
        Subtractor subtract = new Subtractor();
        Thread subtractorThread = new Thread(subtract);
        subtractorThread.start();
    }
}

