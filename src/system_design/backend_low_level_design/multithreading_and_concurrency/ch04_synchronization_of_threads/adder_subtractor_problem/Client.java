package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.adder_subtractor_problem;

// The Problem of Synchronization occurs when multiple threads try to access and modify the same shared variable concurrently,
// making the final value of that variable unpredictable.

// Problem Statement:
// We have a shared integer counter (initialized to 0 in the conceptual diagram, and 10 in the Java demo).
// Thread 1 ( Adder ) loops from 1 to 10000 and adds i to the counter on every iteration ( c1.val += i ).
// Thread 2 ( Subtractor ) loops from 1 to 10000 and subtracts i from the counter on every iteration
// ( c2.val -= i ).
// Expected Final Value: 10 (every +i is mathematically cancelled by -i ).
// Actual Final Value: Random / unpredictable on every run (e.g., -482190 , 1532010 , 42810 ).

// Why Thread.join() Is Essential:
// Calling t1.start() and t2.start() only schedules the threads to run asynchronously—the main thread
// immediately continues to the next line. Without t1.join() and t2.join() , System.out.println(c.val)
// would print an intermediate value while t1 and t2 are still running. Calling t1.join() pauses the main
// thread until t1 finishes completely.

public class Client {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        c.val = 10; // Initial value on the Heap
        // Both Adder and Subtractor receive the SAME object reference 'c'
        Adder a = new Adder(c);
        Subtractor s = new Subtractor(c);
        Thread t1 = new Thread(a);
        t1.start(); // Launches Adder on a new OS thread
        Thread t2 = new Thread(s);
        t2.start(); // Launches Subtractor on another OS thread
        // Blocks main thread until BOTH t1 and t2 have completely finished their loops
        t1.join();
        t2.join();
        // Expected: 10 | Actual: Unpredictable random integer due to Race Condition!
        IO.println(c.val);
    }
}
