package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo1_executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {

    public static void main(String[] args) {
        IO.println("Hi from " + Thread.currentThread().getName());

        ExecutorService es = Executors.newFixedThreadPool(10);

        for (int i = 1; i <= 100; i++) {
            NumberPrinter task = new NumberPrinter(i); // Client ONLY creates the job (SRP!)
            es.submit(task);                           // Hand off to Thread Pool / Waiting Queue
        }

        IO.println("Bye from " + Thread.currentThread().getName());

        es.shutdown();
    }
}

