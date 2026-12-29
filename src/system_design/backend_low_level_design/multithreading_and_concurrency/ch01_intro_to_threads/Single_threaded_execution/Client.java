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