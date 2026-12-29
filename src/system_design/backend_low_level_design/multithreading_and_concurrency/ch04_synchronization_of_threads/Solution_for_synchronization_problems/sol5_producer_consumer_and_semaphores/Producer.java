package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol5_producer_consumer_and_semaphores;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Producer implements Runnable {
    private final String name;
    private final Semaphore ps; // Producer semaphore (tracks empty slots)
    private final Semaphore cs; // Consumer semaphore (tracks full slots)
    private final Queue<Object> store;

    public Producer(String name, Semaphore ps, Semaphore cs, Queue<Object> store) {
        this.name = name;
        this.ps = ps;
        this.cs = cs;
        this.store = store;
    }

    @Override
    public void run() {
        try {
            ps.acquire(); // Wait for an empty slot (decrements ps; blocks if ps == 0)
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        store.add(new Object()); // Add shirt to the store
        System.out.println(name + " added a shirt. Store size is now " + store.size());
        cs.release();
    }
}
