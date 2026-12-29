package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol3_synchronized_method;

public class Subtractor implements Runnable {
    Counter c2;
    Subtractor(Counter c) {
        c2 = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            c2.incVal(-i); // Thread-safe call
        }
    }
}
