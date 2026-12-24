package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo4_parallel_merge_sort;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<Integer> list = Arrays.asList(2, 7, 9, 1, 4, 3, 6, 8);

        // Creates a Fixed Thread Pool of 8 worker threads.
        // We pass this SAME ExecutorService into MergeSorter so recursive tasks reuse the pool.
        ExecutorService es = Executors.newFixedThreadPool(8);

        MergeSorter ms = new MergeSorter(es, list);

        // es.submit() is NON-BLOCKING: it immediately returns a Future (a "promise" of the result).
        Future<List<Integer>> promiseOfASortedList = es.submit(ms);

        // .get() is BLOCKING: main thread waits here until the entire parallel sort completes.
        List<Integer> sortedList = promiseOfASortedList.get();
        IO.println(sortedList);

        // CRITICAL: Always shut down the ExecutorService, otherwise non-daemon pool threads
        // stay alive and the JVM will never terminate.
        es.shutdown();
    }
}
