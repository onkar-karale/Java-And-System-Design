package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo1_executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * WHY EXECUTORSERVICE? (THREAD POOL + WAITING QUEUE)
 *
 * 1. TWO PROBLEMS WITH MANUAL THREAD CREATION `new Thread(task)`
 *    - 1. Single Responsibility Principle(SRP) Violation : Client both creates tasks AND manages/schedules threads.
 *      In the manual NumberPrinter approach in java_threads_concurrency_02.demo2, Client is forced to handle two distinct responsibilities:
        Defining the task to be executed on a separate thread (instantiating NumberPrinter ).
        Creating and managing threads and assigning tasks to them ( new Thread(np); t.start(); ).

 *      This violates SRP: a class should have only one reason to change. The client should only define what work needs to be
        done, not how threads are created or scheduled.
 *
 *    - 2. Context Switching Overhead : Spawning 4,000 threads on a 4-core CPU forces
 *      each core to juggle ~1,000 threads, wasting CPU cycles on state-saving.
 *
 * 2. HOW EXECUTORSERVICE FIXES IT (Car Factory / 400 Bananas Analogy)
 *    - Thread Pool (TP)   : Fixed set of reusable worker threads (~proportional to cores).
 *    - Waiting Queue (WQ) : Holds excess jobs. When a pool thread finishes a job,
 *                           it immediately picks the next one from the WQ.
 *    - Result: Client only submits jobs (SRP preserved) & threads are reused.
 */

/*
 * Print 1 to 100 using a 10-thread FixedThreadPool.
 *
 * Expected Output:
 *  - Every number 1..100 prints EXACTLY ONCE in non-deterministic order.
 *  - Only 10 threads are ever created (pool-1-thread-1 through pool-1-thread-10).
 */
public class Client {

    public static void main(String[] args) {
        IO.println("Hi from " + Thread.currentThread().getName());

        // 10 reusable worker threads + internal Waiting Queue for the remaining 90 jobs.
        ExecutorService es = Executors.newFixedThreadPool(10);

        for (int i = 1; i <= 100; i++) {
            NumberPrinter task = new NumberPrinter(i); // Client ONLY creates the job (SRP!)
            es.submit(task);                           // Hand off to Thread Pool / Waiting Queue
            // Thread t = new Thread(np);              // Old manual approach (removed)
            // t.start();
        }

        IO.println("Bye from " + Thread.currentThread().getName());

        // CRITICAL: Orderly shutdown (stops new tasks, finishes queued ones, then exits).
        es.shutdown();
    }
}

/*
 * What happens if you forget `es.shutdown()`?
 * -> The JVM NEVER terminates after main() finishes!  Because pool threads created
by Executors.newFixedThreadPool() are non-daemon threads that stay alive indefinitely waiting for new jobs in the queue.
 */
