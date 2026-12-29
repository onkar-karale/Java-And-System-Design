package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo1;

public class Client {

    public static void main(String[] args) {
        IO.println("Hi from " + Thread.currentThread().getName() + " thread");

        for (int i = 1; i <= 100; i++) {
            NumberPrinter task = new NumberPrinter(i);

            Thread thread = new Thread(task);
            thread.start();
        }

        IO.println("Bye from " + Thread.currentThread().getName() + " thread");
    }
}

