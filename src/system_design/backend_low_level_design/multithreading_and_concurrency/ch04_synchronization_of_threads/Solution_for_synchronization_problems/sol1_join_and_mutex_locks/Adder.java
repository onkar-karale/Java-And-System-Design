package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol1_join_and_mutex_locks;

import java.util.concurrent.locks.Lock;

public class Adder implements Runnable {
    Counter c1;
    Lock lock;   // Reference to the SHARED lock object

    Adder(Counter c, Lock lock){
        c1 = c;
        this.lock = lock;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 10000; i++) {
            lock.lock();  // Acquire mutex before entering Critical Section
            c1.val += i; // Critical Section: safe from Subtractor interference
            lock.unlock(); // Release mutex so Subtractor can proceed
        }
    }
}
