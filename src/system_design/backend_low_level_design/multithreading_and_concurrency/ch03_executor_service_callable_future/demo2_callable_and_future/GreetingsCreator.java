package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo2_callable_and_future;

import java.util.Random;
import java.util.concurrent.Callable;

// generic Callable<T> interface, where T is the return type (e.g., Callable<String> ).
public class GreetingsCreator implements Callable<String> {
    private final Random random = new Random();

    @Override
    public String call() throws Exception {
        int num = Math.abs(random.nextInt()) % 5; // Generates 0..4

        return switch (num) {
            case 0 -> "Hello";
            case 1 -> "Hi";
            case 2 -> "Namaste";
            case 3 -> "Namaskar";
            case 4 -> "Hola";
            default -> "No Greeting for you";
        };
    }
}