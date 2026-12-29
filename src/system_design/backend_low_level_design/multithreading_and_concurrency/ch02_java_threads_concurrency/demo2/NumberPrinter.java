package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo2;

public class NumberPrinter implements Runnable {
    private int numToPrint = 1;
    @Override
    public void run() {
        numToPrint++;
        IO.println(numToPrint + " printed by thread = " + Thread.currentThread().getName()); // Line 2 (L2)
    }
}
