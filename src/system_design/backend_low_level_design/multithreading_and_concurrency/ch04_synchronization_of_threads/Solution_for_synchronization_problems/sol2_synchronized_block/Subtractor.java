package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol2_synchronized_block;

import java.util.concurrent.locks.Lock;

public class Subtractor implements Runnable {
    final Counter c2;

    Subtractor(Counter c) {
        c2 = c;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 10000; i++) {
            synchronized (c2) {     // Same Counter obj!
                        c2.val -= i;
            }
        }
    }
}
