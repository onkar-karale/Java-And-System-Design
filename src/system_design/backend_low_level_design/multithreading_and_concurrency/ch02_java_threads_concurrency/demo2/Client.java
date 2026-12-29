package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo2;

public class Client {
    public static void main(String[] args) {
        IO.println("Hi from demo2 " + Thread.currentThread().getName());
        NumberPrinter np = new NumberPrinter(); // SINGLE object created on Heap outside the loop!
        for(int i = 1; i <= 100; i++){
            Thread t = new Thread(np); // Every thread receives the EXACT SAME np object
            t.start();     // Causes heavy context switching on limited CPU cores

        }
        IO.println("Bye from demo2 " + Thread.currentThread().getName());
    }
}

