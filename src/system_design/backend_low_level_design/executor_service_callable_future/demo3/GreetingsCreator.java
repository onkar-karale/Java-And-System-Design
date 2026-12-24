package system_design.backend_low_level_design.executor_service_callable_future.demo3;

import java.util.Random;
import java.util.concurrent.Callable;

public class GreetingsCreator implements Callable<String> {
    private final Random random = new Random();

    @Override
    public String call() throws Exception {
        int num = Math.abs(random.nextInt()) % 5; // Generates 0..4
        String threadName = Thread.currentThread().getName();

        // Appends worker thread name to prove thread reuse (pool-1-thread-1..10)
        switch (num) {
            case 0: return "Hello from " + threadName;
            case 1: return "Hi from " + threadName;
            case 2: return "Namaste from " + threadName;
            case 3: return "Namaskar from " + threadName;
            case 4: return "Hola from " + threadName;
            default: return "No Greeting for you from " + threadName;
        }
    }
}