package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.adder_subtractor_problem;

public class Adder implements Runnable {
    Counter c1; // Reference to the shared Counter object on the Heap
    Adder(Counter c){
        c1 = c; // Points to the exact same Heap address as Client's 'c' and Subtractor's 'c2'
    }
    @Override
    public void run() {
        for(int i = 1; i <= 10000; i++){
            c1.val += i; // CRITICAL SECTION: Non-atomic Read-Modify-Write on shared mutable data
        }
    }
}

