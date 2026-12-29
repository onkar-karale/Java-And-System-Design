package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo3_scaling_callables;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService es = Executors.newFixedThreadPool(10);
        List<Future<String>> allPromises = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            GreetingsCreator task = new GreetingsCreator();
            Future<String> promise = es.submit(task);
            allPromises.add(promise);
        }

        IO.println("Unrelated work");

        for (Future<String> promise : allPromises) {
            String greeting = promise.get();    // Blocks only if this specific task isn't done yet
            IO.println(greeting);
        }

        es.shutdown();
    }
}

