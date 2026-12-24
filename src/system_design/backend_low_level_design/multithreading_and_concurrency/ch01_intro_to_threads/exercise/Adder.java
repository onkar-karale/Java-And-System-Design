package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.exercise;

public class Adder implements Runnable {
    @Override
    public void run() {
        IO.println("I am the Adder class");
    }
}

// implements Runnable: Runnable is a Java interface with one method, run().
// By implementing it, you're saying "this class is a task that can be run by a thread."
// @Override: tells the compiler you're implementing a method from the interface.
// It makes the compiler check the signature.If you misspell run, you get a compile error instead of a silent bug.