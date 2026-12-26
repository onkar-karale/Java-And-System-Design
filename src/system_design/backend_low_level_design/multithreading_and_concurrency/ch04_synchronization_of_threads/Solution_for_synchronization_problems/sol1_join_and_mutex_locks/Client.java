package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol1_join_and_mutex_locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/*
* - Previously, We have a single shared Counter object initialized with c.val = 10 . Two tasks— Adder (adds 1..10000 )
*   and Subtractor (subtracts 1..10000 )—both receive a reference to the same Counter object and run
*   concurrently on two separate threads ( t1 and t2 ).
*
* - Expected Result: Since every +i is cancelled out by a -i , the final value of c.val must be 10 .
*   Actual Result (without synchronization): A random, inconsistent number on every run (e.g.,
*   -4321 , 12890 , etc.) because both threads read, modify, and write c.val simultaneously, overwriting each other's updates.
*
* - HOW TO SOLVE SYNCHRONIZATION:
*   Since we must share data (Condition 1) and we cannot control OS CPU pre-emption (Condition 3),
*   the only reliable way to fix synchronization problems is to eliminate Condition 2 (Race Condition)
*   —ensuring at most one thread enters the Critical Section at any given time.
*
* - Thread.join():
*   Before printing c.val in main() , we must ensure worker threads t1 and t2 have actually finished
*   executing. Otherwise, main() will print an incomplete intermediate value.
* - EXACT DEFINITION: t.join() makes the invoking thread (e.g., main ) pause and wait until the invoked thread ( t )
*   finishes its execution completely.
*
* - Solution 1: Mutex Locks ( Lock & ReentrantLock )
*   A Mutex (Mutual Exclusion Lock) is a key-like mechanism that ensures only one thread can hold the lock
*   and execute the Critical Section at a time. In Java, we use the java.util.concurrent.locks.Lock interface
*   with its standard implementation ReentrantLock .
*
* - lock.lock() : Acquires the lock if available. If another thread currently holds it, the calling thread
*   blocks (waits) until the lock is released.
*
* - lock.unlock() : Releases the lock so another waiting thread can acquire it and enter its Critical Section.
*/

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

        // Ensures main waits until both worker threads finish their work
        t1.join();
        t2.join();

        System.out.println(c.val); // Guaranteed to print 10 every single time
    }
}



/*
* - Why Both t1.join() AND t2.join() Are Required:
*   In Client.java , we write t1.start(); t2.start(); t1.join(); t2.join(); . Both joins are necessary
*   regardless of which thread finishes first:
*
* - Case A ( t1 finishes before t2 ): mt waits at t1.join() until t1 ends, then moves to t2.join()
*   and waits until t2 ends.
* - Case B ( t2 finishes before t1 ): mt waits at t1.join() until t1 ends. When mt reaches
*   t2.join() , t2 is already finished, so t2.join() returns immediately without blocking.
*
* - DOES JOIN() SOLVE SYNCHRONIZATION?
*   NO! Placing t1.join(); t2.join(); after t1.start(); t2.start(); only makes main wait for both
*   threads to finish. While t1 and t2 are running, they still execute concurrently and still suffer from
*   race conditions unless protected by a lock!
*
* - SEPARATE LOCKS FAIL COMPLETELY!
*   Both Adder and Subtractor must share the exact same Lock object. If you pass new
*   ReentrantLock() separately to each thread, each thread locks its own private key, both enter their
*   Critical Sections simultaneously, and the race condition returns!
*
*/