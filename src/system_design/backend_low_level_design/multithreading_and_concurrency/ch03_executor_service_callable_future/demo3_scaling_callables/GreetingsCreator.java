package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo3_scaling_callables;

import java.util.Random;
import java.util.concurrent.Callable;

public class GreetingsCreator implements Callable<String> {
    private final Random random = new Random();

    @Override
    public String call() throws Exception {
        int num = Math.abs(random.nextInt()) % 5; // Generates 0..4
        String threadName = Thread.currentThread().getName();

        // Appends executing worker thread name to prove thread reuse (pool-1-thread-1..10)
        return switch (num) {
            case 0 -> "Hello from " + threadName;
            case 1 -> "Hi from " + threadName;
            case 2 -> "Namaste from " + threadName;
            case 3 -> "Namaskar from " + threadName;
            case 4 -> "Hola from " + threadName;
            default -> "No Greeting for you from " + threadName;
        };
    }
}