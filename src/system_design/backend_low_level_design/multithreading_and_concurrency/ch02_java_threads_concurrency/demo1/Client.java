package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo1;

/*
 * CONCURRENCY, PARALLELISM & CPU CORES
 *
 * 1. EXECUTION MODELS (Google Chrome Analogy: Downloading + UI Clicks)
 *    - Sequential : 1 task at a time. UI freezes until download finishes.
 *    - Concurrent : 1 Core rapidly context-switches between tasks (t1 -> t2 -> t1).
 *                   Feels simultaneous (~3x10^9 ops/sec), but only 1 thread runs
 *                   per core at any exact nanosecond.
 *    - Parallel   : 2+ Cores physically execute multiple threads at the exact same instant.
 *
 * 2. CORES vs. HYPERTHREADING (Quick Interview Q&A)
 *    - 4-core CPU (no hyperthreading) -> Max 4 threads in TRUE PARALLEL.
 *    - Can it run >4 threads CONCURRENTLY? -> YES, via OS time-slicing (context switching).
 *    - Hyperthreading -> Hardware trick where 1 physical core acts as 2 logical cores
 *                        (4 physical cores = 8 threads in parallel).
 *
 *
 * 3. UNDER THE HOOD: RAM, PCB, PROGRAM COUNTER (PC) & CORES
 *    - Process in RAM : Gets an isolated memory boundary (e.g., P1: 1000-2000).
 *    - PCB (Process Control Block): OS metadata per process (PID, open files,
 *                                   memory limits, shared Heap, per-thread Stacks).
 *    - Program Counter (PC): Register storing the memory address of the NEXT
 *                            instruction to execute. Every thread has its OWN PC.
 *    - Common Myth: "CPU runs threads." -> Precise truth: A CORE runs threads.
 *                   (Each core has its own PC & registers; shares MMU & Cache).
 *
 * 4. THREADS vs. PROCESSES (Classic Interview Question)
 *    - Multiple Threads (Same Process):
 *        * Use for RELATED tasks that share data often (e.g., Word Processor:
 *          UI + Spell Check + Auto-Save all reading the same document).
 *        * Memory: Fast & easy — share Heap & Code segment; separate Stack & PC.
 *    - Separate Processes:
 *        * Use for UNRELATED tasks needing isolation (e.g., Word vs. Chrome).
 *        * Memory: Isolated Process Address Space (PAS). Sharing requires slow IPC.
 *
 */

/**
 * DEMO 1: Print 1 to 100 using 100 separate threads (1 thread per number).
 *
 * Expected Output:
 *  - Every number from 1 to 100 prints EXACTLY ONCE.
 *  - Order is NON-DETERMINISTIC (decided by the OS thread scheduler).
 */
public class Client {

    public static void main(String[] args) {
        IO.println("Hi from " + Thread.currentThread().getName() + " thread");

        for (int i = 1; i <= 100; i++) {
            // Create a NEW task object on the Heap per iteration -> NO shared mutable state (thread-safe).
            NumberPrinter task = new NumberPrinter(i);

            // Wrap the Runnable task in a Thread and hand it to the OS scheduler.
            Thread thread = new Thread(task);
            thread.start(); // Allocates a new call stack and runs task.run() asynchronously.
        }

        // Often prints BEFORE the 100 threads finish (see Trap #1 below).
        IO.println("Bye from " + Thread.currentThread().getName() + " thread");
    }
}

/*
 * INTERVIEW TRAPS TO REMEMBER
 * 1. Why does "Bye from main" print in the middle of the numbers?
 *    -> thread.start() is non-blocking. It registers the thread with the OS
 *       and returns immediately, so `main` finishes the loop without waiting.
 *
 * 2. Why thread.start() instead of thread.run()?
 *    -> Calling thread.run() directly does NOT create a new thread; it just
 *       executes run() synchronously on the `main` thread like a normal method.
 */