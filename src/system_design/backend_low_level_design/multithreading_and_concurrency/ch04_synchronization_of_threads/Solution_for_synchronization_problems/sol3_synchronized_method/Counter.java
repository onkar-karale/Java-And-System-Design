package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol3_synchronized_method;

public class Counter {
    private int val = 0; // Encapsulated!

    public Counter(int val) {
        this.val = val;
    }

    public synchronized void incVal(int offset) {
        val += offset;
    }
    public synchronized int getVal() {
        return val;
    }
}
