package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.running_new_thread;

public class Client {
    public static void main(String[] args) {
        IO.println("Hello, World! Running on thread: " + Thread.currentThread().getName());

        int x = 10;
        int y = 20;
        int z = x + y;

        HelloPrinter hp = new HelloPrinter();
        Thread t = new Thread(hp);

        t.start();
        IO.println("Bye World from = " + Thread.currentThread().getName());
    }
}
