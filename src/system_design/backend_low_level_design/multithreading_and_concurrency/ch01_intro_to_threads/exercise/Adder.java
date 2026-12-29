package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.exercise;

public class Adder implements Runnable {
    @Override
    public void run() {
        IO.println("I am the Adder class");
    }
}
