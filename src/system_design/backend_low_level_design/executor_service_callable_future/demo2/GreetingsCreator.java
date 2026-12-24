package system_design.backend_low_level_design.executor_service_callable_future.demo2;

import java.util.Random;
import java.util.concurrent.Callable;

public class GreetingsCreator implements Callable<String> {
    private final Random random = new Random();

    @Override
    public String call() throws Exception {
        int num = Math.abs(random.nextInt()) % 5; // Generates 0..4

        switch (num) {
            case 0: return "Hello";
            case 1: return "Hi";
            case 2: return "Namaste";
            case 3: return "Namaskar";
            case 4: return "Hola";
            default: return "No Greeting for you";
        }
    }
}