package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol5_producer_consumer_and_semaphores;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Client {
    public static void main(String[] args) {

        Queue<Object> store = new ConcurrentLinkedQueue<>();
        int cap = 5;
        Semaphore ps = new Semaphore(5); // 5 empty slots initially
        Semaphore cs = new Semaphore(0); // 0 full slots initially

        for (int i = 1; i <= 1000; i++) {
            Producer p = new Producer("p" + i, ps, cs, store);
            Thread tforp = new Thread(p);
            tforp.start();

            Consumer c = new Consumer("c" + i, ps, cs, store);
            Thread tforc = new Thread(c);
            tforc.start();
        }
    }

}