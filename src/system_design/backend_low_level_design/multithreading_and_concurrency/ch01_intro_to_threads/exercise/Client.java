package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.exercise;

public class Client {
    public static void main(String[] args) {
        IO.println("I am the main class");

        Adder add = new Adder();
        Thread adderThread = new Thread(add);
        adderThread.start();

        Subtractor subtract = new Subtractor();
        Thread subtractorThread = new Thread(subtract);
        subtractorThread.start();
    }
}

