package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol4_atomic_datatypes_and_cas;

public class Subtractor implements Runnable {
    Counter c2;
    Subtractor(Counter c) {
        c2 = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            c2.val.getAndAdd(-i); // Atomic -= i;
        }
    }
}
