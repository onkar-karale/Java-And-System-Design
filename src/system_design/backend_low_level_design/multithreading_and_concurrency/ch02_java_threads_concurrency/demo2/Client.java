package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo2;

// Shared State & Race Conditions (The Shared Object Trap)

// Passing ONE Shared NumberPrinter to 100 Threads
// What happens if we optimize memory by creating only one NumberPrinter object outside the loop and passing that same
// object to all 100 threads?

public class Client {
    public static void main(String[] args) {
        IO.println("Hi from demo2 " + Thread.currentThread().getName());
        NumberPrinter np = new NumberPrinter(); // SINGLE object created on Heap outside the loop!
        for(int i = 1; i <= 100; i++){
            Thread t = new Thread(np); // Every thread receives the EXACT SAME np object
            t.start();     // Causes heavy context switching on limited CPU cores

        }
        IO.println("Bye from demo2 " + Thread.currentThread().getName());
    }
}

// Two Subtle Bugs in Demo2:
// 1. Shared State Race Condition: Client creates only one NumberPrinter object and passes it to all 1,00 threads.
// Because numToPrint++ is not atomic, multiple threads can read the same value and print duplicate numbers (or skip
// numbers).
// 2. main finishes early: "Bye from main" often prints before all 1,00 worker threads finish, because t.start() is
// asynchronous and returns immediately.

// WHY DEMO 2 BREAKS — LINE-BY-LINE INTERLEAVING TRACE
// Suppose numToPrint starts at 1 . Look at what happens when threads interleave between L1 ( numToPrint++ ) and L2 ( println ):
// t1 runs L1 ( numToPrint becomes 2 ), then gets paused by the OS before L2.
// t2 runs L1 ( numToPrint becomes 3 ), then gets paused before L2.
// t3 runs L1 ( numToPrint becomes 4 ).
// Now t1 , t2 , and t3 all run L2 → all three print 4 ! Numbers 2 and 3 are completely skipped.
// Furthermore, because numToPrint++ happens before printing, 1 is never printed and values go up to 101 (or less if increments collide).