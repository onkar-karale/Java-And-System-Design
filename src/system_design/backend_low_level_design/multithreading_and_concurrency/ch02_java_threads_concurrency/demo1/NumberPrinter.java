package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo1;

public class NumberPrinter implements Runnable { // Step 2 & 3: Task class implementing Runnable
    private int numToPrint; // Instance variable: unique per NumberPrinter object
    public NumberPrinter(int numToPrint) { // Constructor receives the specific number to print
        this.numToPrint = numToPrint;
    }
    @Override
    public void run() { // Step 4 & 5: Code that executes on the new thread
        IO.println(numToPrint + " printed by thread = " + Thread.currentThread().getName());
    }
}
