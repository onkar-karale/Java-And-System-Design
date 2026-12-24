package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.running_new_thread;

/**
 *  ============================================================================
 * INTRODUCTION TO THREADS
 *
 * 1. PROGRAM vs. PROCESS
 * ----------------------------------------------------------------------------
 * Flow: Source Code (abc.java on HDD) -> javac Compiler -> Compiled Code (abc.class on HDD) -> Process (in RAM)
 *
 * - A program is a file, a process is that program running, and a thread is one path/single unit of execution inside the process.
 *
 * - Program : Passive compiled executable code stored on Hard Disk (HDD). Cannot act on its own.
 * - Process : Active executing instance of a program loaded into RAM; CPU executes its instructions.
 *
 * 2. ANATOMY OF A PROCESS (In RAM)
 * ----------------------------------------------------------------------------
 * When a program runs or is executed, the OS creates two primary structures in RAM:
 *
 * A) Process Control Block (PCB) - OS metadata for the process:
 *    - PID (Unique Process ID)
 *    - List of open files & allocated network ports
 *    - Memory Limits (e.g., address range 1000–2000)
 *    - Copy of CPU Registers, including the Program Counter (PC)
 *
 * B) Process Address Space (PAS) - Memory allocated to the process:
 *    - Code Section : Compiled instructions (e.g., a = 10, b = 20)
 *    - Stack        : Local variables & method references (e.g., a, b, p)
 *    - Heap         : Dynamically allocated objects (e.g., new Person())
 *
 * C) CPU Registers & Program Counter (PC):
 *    - CPU has ~20–40 registers (~8 bytes each in size).
 *    - Program Counter (PC) holds the memory address of the NEXT instruction to execute.
 *
 *
 * 3. CPU SCHEDULING & CONTEXT SWITCHING
 * ----------------------------------------------------------------------------
 * - CPU Scheduling: OS rapidly shuffles CPU time across multiple live processes in RAM
 *   (e.g., a 3 GHz CPU = ~3x10^9 ops/sec meaning If 30 processes share the CPU: each gets (3 × 109) / 30 = 108 instructions/sec), creating the illusion of simultaneous execution.
 * - Common Algorithms: FCFS (First Come First Served), SJF (Shortest Job First), SRTF
 * (Shortest Remaining Time First) and Round Robin (RR).
 *
 * - Context Switch (e.g., P2 -> P1):
 *   Switching the CPU from executing one process (say P2) to another process (say P1) is called a context
 * switch. It involves two essential steps:
 *   1. Save State    : Copy current CPU registers (including PC) into P2's PCB.
 *   2. Restore State : Load saved registers from P1's PCB back into the CPU.
 *
 *
 * 4. THREADS:
 * ----------------------------------------------------------------------------
 * - Definition: A single unit of execution (sequence of instructions) inside a process.
 *   The CPU actually schedules and executes threads (e.g., P1.T1, P1.T2, P2.T1).
 * - Real-World Examples of Multi-threading:
 *   - Google Chrome: While a file is actively downloading in a tab, you can still interact with the UI at the same time.
 *     Multiple threads inside the same Chrome process handle these tasks concurrently.
 *   - MS Word: A single Word Processor process runs multiple concurrent tasks as separate threads:
 *     1. UI Thread: Allows the user to type and view the document.
 *     2. Spell Check Thread: Continuously checks spelling in the background.
 *     3. Auto-suggest Thread: Generates word/grammar suggestions while typing.
 *
 * - Memory Layout Inside a Process (Shared vs. Private):
 *   - SHARED across all threads : Code Section & Heap (objects)
 *   - PRIVATE to each thread    : Stack (local vars/calls) & Copy of Registers/PC (in PCB)
 *
 *
 * 5. CREATING THREADS IN JAVA (7-Step Runnable Recipe)
 * ----------------------------------------------------------------------------
 * 1. Identify the task to execute concurrently.
 * 2. Create a new class representing that task (e.g., HelloPrinter).
 * 3. Implement the `Runnable` interface (`implements Runnable`).
 * 4. Override the `run()` method.
 * 5. Put the concurrent task logic inside `run()`.
 * 6. Instantiate the task class: `HelloPrinter hp = new HelloPrinter();`
 * 7. Wrap it in a Thread and start it:
 *    `Thread t = new Thread(hp);`
 *    `t.start();`
 *
 *
 * 6. CRITICAL JAVA EXECUTION NOTES (From Demos 1 & 2)
 * ----------------------------------------------------------------------------
 * - Default Thread: Every Java program starts on a single thread named "main".
 * - Current Thread: Use `Thread.currentThread().getName()` to inspect which thread is running.
 * - t.start() vs. hp.run():
 *   - `hp.run()`  : Does NOT create a new thread; runs synchronously like a normal method on `main`.
 *   - `t.start()` : Spawns a new OS/JVM thread (e.g., "Thread-0") and executes `run()` on it.
 * - Execution Order: Once `t.start()` is called, `main` and `Thread-0` run concurrently.
 *   The OS scheduler decides print order—output order is NOT guaranteed.
 * ============================================================================
 */
public class Client {
    public static void main(String[] args) {
        // By default, this executes sequentially on the "main" thread
        IO.println("Hello, World! Running on thread: " + Thread.currentThread().getName());

        int x = 10;
        int y = 20;
        int z = x + y;

        HelloPrinter hp = new HelloPrinter();
        // hp.run();  running on main thread
        Thread t = new Thread(hp);

        t.start();  // running on thread-0 (new thread created by JVM to execute run() on that seperate thread)
        IO.println("Bye World from = " + Thread.currentThread().getName());
    }
}

// Execution Order: Because main and Thread-0 run concurrently after t.start() , the OS CPU scheduler
// decides which prints first. Bye World from = main may appear before, between, or after the print
// statements from Thread-0 .