package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo2_callable_and_future;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/*
 * CALLABLE<V> & FUTURE<V>
 *
 * 1. RUNNABLE vs. CALLABLE<V>
 *    - Runnable    : `void run()` — cannot return a value or throw checked exceptions.
 *    - Callable<V> : `V call() throws Exception` — returns type V via Future<V>.
 *                    NOTE: Cannot pass Callable to `new Thread()`; MUST use ExecutorService.
 *
 * 2. FUTURE<V> (McDonald's Burger Analogy)
 *    - `es.submit(callable)` immediately hands back a "receipt/promise" (`Future<V>`)
 *      while the worker thread cooks in the background.
 *    - Main thread does unrelated work concurrently.
 *    - `future.get()` is POTENTIALLY BLOCKING:
 *        * If result is ready -> returns immediately.
 *        * If still running   -> blocks main thread until call() finishes.
 */

// Submit a Callable task, do unrelated work concurrently, then fetch the result.
public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        GreetingsCreator task = new GreetingsCreator();
        ExecutorService es = Executors.newFixedThreadPool(10);

        // Non-blocking(Submit Callable): immediately returns a Future (promise) without waiting for call() OR while worker runs call().
        Future<String> promiseOfAGreeting = es.submit(task);

        // Unrelated work runs CONCURRENTLY with GreetingsCreator.call()
        IO.println("A hello that is not related to the greeting");
        int mult = 2 * 5;
        IO.println(mult);

        // Take greeting: Potentially blocking main thread ONLY if call() hasn't finished yet.
        String greeting = promiseOfAGreeting.get();   // A potentially blocking statement
        IO.println(greeting);

        es.shutdown();
    }
}

/*
 * 1. Checked Exceptions on `future.get()`:
 *    - `InterruptedException` : Current thread was interrupted while waiting.
 *    - `ExecutionException`   : Wraps any exception thrown inside `call()`.
 *
 * 2. Calling `.get()` immediately after `.submit()`:
 *    - `es.submit(task).get()` blocks right away and destroys concurrency,
 *      turning your async code back into sequential execution.
 */