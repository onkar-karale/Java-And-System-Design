package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.synchronization_problem;

public class Client {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        c.val = 10; // Initial value on the Heap
        Adder a = new Adder(c);
        Subtractor s = new Subtractor(c);

        Thread t1 = new Thread(a);
        t1.start(); // Launches Adder on a new OS thread

        Thread t2 = new Thread(s);
        t2.start(); // Launches Subtractor on another OS thread

        t1.join();
        t2.join();

        IO.println(c.val);
    }
}

