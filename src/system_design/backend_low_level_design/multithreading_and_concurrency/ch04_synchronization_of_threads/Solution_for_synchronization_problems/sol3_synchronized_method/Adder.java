package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol3_synchronized_method;

public class Adder implements Runnable {
    Counter c1;
    Adder(Counter c) {
        c1 = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            c1.incVal(i); // Clean! No lock code here
        }
    }
}
