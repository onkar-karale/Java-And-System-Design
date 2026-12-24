package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.adder_subtractor_problem;

public class Subtractor implements Runnable {
    Counter c2; // Reference to the SAME shared Counter object on the Heap
    Subtractor(Counter c){
        c2 = c;
    }
    @Override
    public void run() {
        for(int i = 1; i <= 10000; i++){
            c2.val -= i; // CRITICAL SECTION: Competes with Adder for c.val
        }
    }
}
