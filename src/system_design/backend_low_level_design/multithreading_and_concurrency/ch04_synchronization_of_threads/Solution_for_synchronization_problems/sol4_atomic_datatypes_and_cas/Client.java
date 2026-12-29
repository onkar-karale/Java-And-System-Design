package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol4_atomic_datatypes_and_cas;

public class Client {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        c.val.set(10);  // Initialize AtomicInteger

        Adder a = new Adder(c);
        Thread t1 = new Thread(a);

        Subtractor s = new Subtractor(c);
        Thread t2 = new Thread(s);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c.val.get());
    }
}