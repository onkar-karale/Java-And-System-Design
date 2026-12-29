package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol1_join_and_mutex_locks;

import java.util.concurrent.locks.Lock;

public class Subtractor implements Runnable {
    Counter c2;
    Lock lock; // Reference to the SAME shared lock object

    Subtractor(Counter c, Lock lock) {
        c2 = c;
        this.lock = lock;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 10000; i++) {
            lock.lock(); // Blocks here if Adder currently holds the lock
            c2.val -= i; // Critical Section: safe from Adder interference
            lock.unlock(); // Release mutex after finishing updates
        }

    }
}
