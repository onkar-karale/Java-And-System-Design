package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol1_join_and_mutex_locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Client {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        c.val = 10; // Initial shared value

        Lock lock = new ReentrantLock(); // Create ONE shared lock instance

        Adder a = new Adder(c, lock); // Pass same Counter & same Lock
        Subtractor s = new Subtractor(c, lock);

        Thread t1 = new Thread(a);
        t1.start();

        Thread t2 = new Thread(s);
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c.val); // Guaranteed to print 10 every single time
    }
}

