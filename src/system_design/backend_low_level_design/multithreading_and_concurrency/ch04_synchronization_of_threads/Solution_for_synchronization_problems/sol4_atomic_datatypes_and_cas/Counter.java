package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol4_atomic_datatypes_and_cas;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
    AtomicInteger val = new AtomicInteger(0);
}
