package system_design.backend_low_level_design.executor_service_callable_future.demo1;

public class NumberPrinter implements Runnable {
    private final int numToPrint; // Per-instance state (no shared-state race condition)

    public NumberPrinter(int numToPrint) {
        this.numToPrint = numToPrint;
    }

    @Override
    public void run() {
        System.out.println(numToPrint + " printed by thread = " + Thread.currentThread().getName());
    }
}