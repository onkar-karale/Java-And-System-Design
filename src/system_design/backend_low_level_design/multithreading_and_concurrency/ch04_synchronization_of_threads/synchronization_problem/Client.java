package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.synchronization_problem;

// The Problem of Synchronization occurs when multiple threads try to access and modify the same shared variable concurrently,
// making the final value of that variable unpredictable.

// FOR EXAMPLE: Picture one shared whiteboard in a room with the number 10 written on it.
// You (Adder) are told to add 1. Your friend (Subtractor) is told to subtract 1.
// Mathematically, 10 + 1 - 1 must equal 10.
// Now watch what goes wrong if you both do your job in your heads at the same time:
// You glance at the whiteboard and remember 10. In your head, you calculate 10 + 1 = 11.
// Before you write 11 on the board, your friend glances at the board—it still says 10. In their head, they calculate 10 - 1 = 9.
// Your friend reaches the board first and writes 9.
// You step up right after them and write 11—the number still stuck in your head.
// The whiteboard ends up showing 11. Your friend's -1 vanished into thin air, even though both of you did perfect math.

// That is the Problem of Synchronization: when two or more threads read and modify the exact same piece of data at the same time,
// they step on each other's updates and produce a random, wrong final answer.

// Problem Statement:
// We have a shared integer counter (initialized to 0 in the conceptual diagram, and 10 in the Java demo).
// Thread 1 ( Adder ) loops from 1 to 10000 and adds i to the counter on every iteration ( c1.val += i ).
// Thread 2 ( Subtractor ) loops from 1 to 10000 and subtracts i from the counter on every iteration
// ( c2.val -= i ).
// Expected Final Value: 10 (every +i is mathematically cancelled by -i ).
// Actual Final Value: Random / unpredictable on every run (e.g., -482190 , 1532010 , 42810 ).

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

        // join(): this makes sure that the threads have finished their work.
        // Blocks main thread until BOTH threads t1 and t2 have completely finished their work.
        t1.join();
        t2.join();

        // Expected: 10 | Actual: Unpredictable random integer due to Race Condition!
        IO.println(c.val);
    }
}

// Why Thread.join() Is Essential:
// Calling t1.start() and t2.start() only schedules the threads to run asynchronously—the main thread
// immediately continues to the next line. Without t1.join() and t2.join() , System.out.println(c.val)
// would print an intermediate value while t1 and t2 are still running. Calling t1.join() pauses the main
// thread until t1 finishes completely.

// Why did we create a Counter class instead of just passing int count = 0 to Adder and Subtractor ?"
// The answer lies in how Java manages Thread Stacks vs. the shared Heap.

// Case 1: Passing Primitive int count = 0;
// Pass-by-Value (Copy of Value):  new Adder(count) and new Subtractor(count) each receive an independent copy of 0.
// main stack holds count = 0 . Heap holds Adder (with its own count ) and Subtractor (with its own count ).
// main 's count remains 0 forever. t1 and t2 never interfere with each other.

// Case 2: Passing Counter c = new Counter():
// Pass-by-Value of Reference: c , a.c1 , and s.c2 all store the exact same Heap memory address (e.g., 4k ).
// Each thread has its own Stack ( main , t1 , t2 ), but all three point to ONE Counter object at address 4k on the shared Heap.
// t1 and t2 concurrently mutate 4k.val , producing a Synchronization Problem(Race Condition).

// The 4 Conditions That Lead to a Synchronization Problem:
//   1.Shared Mutable Data: Multiple threads share access to the same memory location (Heap object) and at least one thread writes to it.
//   (Read-only shared data is always thread-safe.)
//   2.Critical Section: The specific section of code that accesses or modifies the shared resource (e.g., c1.val += i and c2.val -= i ).
//   3.Non-Atomic Operations: The critical section consists of multiple CPU instructions (Read → Modify → Write) that can be interrupted mid-way.
//   4.Preemption / Concurrent Execution (Race Condition): Multiple threads enter the critical section at the same time (via multicore parallelism or OS preemption),
//   making the output depend on the unpredictable execution order.