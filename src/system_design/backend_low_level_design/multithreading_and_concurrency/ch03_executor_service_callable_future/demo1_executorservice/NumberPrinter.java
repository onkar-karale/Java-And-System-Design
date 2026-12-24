package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo1_executorservice;

public class NumberPrinter implements Runnable {
    private final int numToPrint; // Per-instance state (no shared-state race condition)

    public NumberPrinter(int numToPrint) {
        this.numToPrint = numToPrint;
    }

    @Override
    public void run() {
        IO.println(numToPrint + " printed by thread = " + Thread.currentThread().getName());
    }
}