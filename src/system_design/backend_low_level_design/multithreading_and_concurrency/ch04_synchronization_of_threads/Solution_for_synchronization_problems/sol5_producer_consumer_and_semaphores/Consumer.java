package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol5_producer_consumer_and_semaphores;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Consumer implements Runnable {
    private final String name;
    private final Semaphore ps; // Producer semaphore (tracks empty slots)
    private final Semaphore cs; // Consumer semaphore (tracks full slots)
    private final Queue<Object> store;

    public Consumer(String name, Semaphore ps, Semaphore cs, Queue<Object> store) {
        this.name = name;
        this.ps = ps;
        this.cs = cs;
        this.store = store;
    }

    @Override
    public void run() {
        try {
            cs.acquire(); // Wait for a full slot (decrements cs; blocks if cs == 0)
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        store.remove(); // Remove shirt from the store
        System.out.println(name + " removed a shirt. Store size is now " + store.size());
        ps.release(); // Signal a Producer that an empty slot is free (increments ps)
    }
}
