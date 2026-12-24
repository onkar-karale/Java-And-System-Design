package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo3_scaling_callables;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/*
 * SCALING CALLABLES (THE 3-PHASE PATTERN)
 *
 * When submitting multiple Callable tasks, ALWAYS separate submission from collection:
 *   Phase 1 (Submit Loop)  : Submit all tasks asynchronously & store Future<V> objects in a collection (like ArrayList<Future<String>> ),.
 *   Phase 2 (Main Work)    : Run unrelated work concurrently while the pool crunches tasks.
 *   Phase 3 (Collect Loop) : Call `promise.get()` on each Future to gather results.
 *
 * Result: 10 pool threads run in parallel while 90 jobs wait in the Waiting Queue,
 *         and results are printed in submission order.
 */

/**
 * Submit 100 Callable tasks to a 10-thread pool and collect all 100 results.
 *
 * Expected Output:
 *  - "Unrelated work" prints first.
 *  - 100 greetings print in submission order, executed by pool-1-thread-1..10.
 */
public class Client {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService es = Executors.newFixedThreadPool(10);
        List<Future<String>> allPromises = new ArrayList<>();

        // PHASE 1: Submit all 100 tasks asynchronously (10 run in TP, 90 wait in WQ)
        for (int i = 1; i <= 100; i++) {
            GreetingsCreator task = new GreetingsCreator();
            Future<String> promise = es.submit(task);
            allPromises.add(promise);
        }

        // PHASE 2: Main thread does unrelated work while pool threads execute tasks
        IO.println("Unrelated work");

        // PHASE 3: Collect results in submission order (blocks only if a task isn't done yet)
        for (Future<String> promise : allPromises) {
            String greeting = promise.get();    // Blocks only if this specific task isn't done yet
            IO.println(greeting);
        }

        es.shutdown();
    }
}

/*
 * 1. NEVER call `.get()` inside the submission loop!
 *    -> `es.submit(task).get()` blocks `main` after task #1 until it finishes,
 *       destroying parallelism and turning your pool into sequential execution.
 *
 * 2. Can you pass a Callable directly to `new Thread(callable)`?
 *    -> NO. `Thread` only accepts `Runnable`. `Callable<V>` MUST go through `ExecutorService`.
 *
 * 3. Does `Future.get()` always block?
 *    -> POTENTIALLY blocking. If the task is already done, it returns immediately;
 *       otherwise it blocks until the result is ready.
 *
 * 4. Does `es.shutdown()` kill running threads immediately?
 *    -> NO. It initiates an orderly shutdown: rejects new tasks, finishes running
 *       and queued tasks, then terminates the pool so the JVM exits cleanly.
 */