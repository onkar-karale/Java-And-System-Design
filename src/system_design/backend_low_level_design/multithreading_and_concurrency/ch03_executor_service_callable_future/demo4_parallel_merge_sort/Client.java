package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo4_parallel_merge_sort;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<Integer> list = Arrays.asList(2, 7, 9, 1, 4, 3, 6, 8);

        ExecutorService es = Executors.newFixedThreadPool(8);

        MergeSorter ms = new MergeSorter(es, list);

        Future<List<Integer>> promiseOfASortedList = es.submit(ms);

        List<Integer> sortedList = promiseOfASortedList.get();
        IO.println(sortedList);

        es.shutdown();
    }
}
