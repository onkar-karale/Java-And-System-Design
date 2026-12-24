package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.running_new_thread;

public class HelloPrinter implements Runnable {
    @Override
    public void run() {
        IO.println("Hello from a new class running on a separate thread = " +
                Thread.currentThread().getName());
        int a = 5;
        int b = 2;
        int c = a * b;
        doSomething();
    }

    void doSomething(){
        IO.println("Hello from a new class, doSomething, running on a separate thread = " +
                Thread.currentThread().getName());
    }
}

// implements Runnable: Runnable is a Java interface with one method, run().
// By implementing it, you're saying "this class is a task that can be run by a thread."
