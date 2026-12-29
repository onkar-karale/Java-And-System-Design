package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo2_callable_and_future;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        GreetingsCreator task = new GreetingsCreator();
        ExecutorService es = Executors.newFixedThreadPool(10);

        Future<String> promiseOfAGreeting = es.submit(task);

        IO.println("A hello that is not related to the greeting");
        int mult = 2 * 5;
        IO.println(mult);

        String greeting = promiseOfAGreeting.get();   // A potentially blocking statement
        IO.println(greeting);

        es.shutdown();
    }
}

