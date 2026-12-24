package system_design.backend_low_level_design.intro_to_threads.exercise;

public class Subtractor implements Runnable {
    @Override
    public void run() {
        System.out.println("I am the Subtractor class");
    }
}