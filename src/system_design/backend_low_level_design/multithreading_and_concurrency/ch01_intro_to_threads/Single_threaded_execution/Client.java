package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.Single_threaded_execution;

public class Client {
    public static void main(String[] args) {
        IO.println("Hello World from = " + Thread.currentThread().getName());  // Hello World from = main
        doSomething();
        IO.println("Hello World from = " + Thread.currentThread().getName());
    }
    static void doSomething(){
        IO.println("Hello from a function = " + Thread.currentThread().getName());
    }
}
// By default, every Java program starts on a single thread named main . Calling a normal method executes it
//sequentially on the same thread.
// Lesson: calling a method does not create a thread.
//Thread.currentThread().getName() : Returns the name of the thread currently executing that line of code.
//Execution Behavior: Every statement — including doSomething() — runs sequentially on the main
//thread.