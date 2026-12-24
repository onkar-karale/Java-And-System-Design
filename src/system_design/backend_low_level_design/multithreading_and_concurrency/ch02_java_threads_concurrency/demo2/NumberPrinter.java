package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo2;

public class NumberPrinter implements Runnable {
    private int numToPrint = 1; // SHARED variable on Heap! All 100 threads mutate this same field.
    @Override
    public void run() {
        numToPrint++; // Line 1 (L1): NOT atomic (Read -> Add 1 -> Write). Preemption can happen here!
        IO.println(numToPrint + " printed by thread = " + Thread.currentThread().getName()); // Line 2 (L2)
    }
}
