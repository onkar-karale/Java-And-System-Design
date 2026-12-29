# Java Multithreading and Concurrency

> [!IMPORTANT]
> This README is the complete chronological revision for the module Multithreading and Concurrency.

## Table of Contents

- [Chapter 1 - Introduction to Threads](#chapter-1---introduction-to-threads)
  - [Program vs. Process](#program-vs-process)
  - [Process Anatomy](#process-anatomy)
  - [Scheduling, Context Switching, and Threads](#scheduling-context-switching-and-threads)
  - [Creating a Thread with Runnable](#creating-a-thread-with-runnable)
- [Chapter 2 - Java Threads and Concurrency](#chapter-2---java-threads-and-concurrency)
  - [Sequential vs. Concurrent vs. Parallel](#sequential-vs-concurrent-vs-parallel)
  - [Cores, Hyperthreading, and Scheduling](#cores-hyperthreading-and-scheduling)
  - [Threads vs. Processes](#threads-vs-processes)
  - [Shared State and Race Conditions](#shared-state-and-race-conditions)
- [Chapter 3 - ExecutorService, Callable, and Future](#chapter-3---executorservice-callable-and-future)
  - [Why ExecutorService](#why-executorservice)
  - [Runnable vs. Callable](#runnable-vs-callable)
  - [Future and Blocking](#future-and-blocking)
  - [Scaling Callables](#scaling-callables)
  - [Parallel Merge Sort](#parallel-merge-sort)
- [Chapter 4 - Synchronization](#chapter-4---synchronization)
  - [Synchronization Problem](#synchronization-problem)
  - [Solution 1 - Join and Mutex Locks](#solution-1---join-and-mutex-locks)
  - [Solution 2 - Synchronized Blocks](#solution-2---synchronized-blocks)
  - [Solution 3 - Synchronized Methods](#solution-3---synchronized-methods)
  - [Solution 4 - Atomic Types and CAS](#solution-4---atomic-types-and-cas)
  - [Solution 5 - Producer/Consumer and Semaphores](#solution-5---producerconsumer-and-semaphores)
- [Comparison Tables](#comparison-tables)
- [Key Takeaways and Interview Traps](#key-takeaways-and-interview-traps)
- [Complete Source Code](#complete-source-code)

## Chapter 1 - Introduction to Threads

### Program vs. Process

| Concept | Meaning |
|---|---|
| Program | Passive compiled executable code stored on HDD. It cannot act on its own. |
| Process | Active executing instance of a program loaded into RAM. |
| Thread | One sequence/unit of execution inside a process; the core schedules threads. |

Execution flow: source code (`abc.java` on HDD) -> `javac` compiler -> compiled code (`abc.class` on HDD) -> process in RAM.

### Process Anatomy

- **Process Control Block (PCB):** PID, open files and ports, memory limits, and copies of CPU registers including PC.
- **Process Address Space (PAS):** code section, stack, and heap.
- **Code section:** compiled instructions.
- **Stack:** local variables and method references.
- **Heap:** dynamically allocated objects.
- **Registers:** approximately 20-40 per CPU, roughly 8 bytes each.
- **Program Counter (PC):** memory address of the next instruction.

### Scheduling, Context Switching, and Threads

The OS rapidly shuffles CPU time across processes. Common algorithms include FCFS, SJF, SRTF, and Round Robin. A P2-to-P1 context switch saves P2 registers in P2 PCB and restores P1 registers from P1 PCB. Real-world examples include Chrome downloading while its UI remains interactive and Word using UI, spell-check, and auto-suggest threads.

| Shared across threads | Private to each thread |
|---|---|
| Code section | Stack |
| Heap | Registers and PC |

### Creating a Thread with Runnable

The seven-step recipe is: identify the task, create a task class, implement `Runnable`, override `run()`, place task logic in `run()`, instantiate the task, and wrap it with `Thread t = new Thread(task); t.start();`.

> [!IMPORTANT]
> Every Java program starts on `main`. `hp.run()` runs synchronously on `main` and does not create a thread. `t.start()` creates worker execution and is asynchronous. After `start()`, output order is not guaranteed.

#### Chapter 1 demos

Single-threaded execution uses one `main` stack and calls `doSomething()` sequentially. Running a new thread demonstrates `Runnable`, `start()`, `Thread.currentThread().getName()`, and the separate call stack. The exercise launches `Adder` and `Subtractor` tasks.

## Chapter 2 - Java Threads and Concurrency

### Sequential vs. Concurrent vs. Parallel

| Model | Behavior |
|---|---|
| Sequential | One task runs at a time. |
| Concurrent | One core rapidly context-switches between tasks. |
| Parallel | Two or more cores execute threads at the exact same instant. |

### Cores, Hyperthreading, and Scheduling

A four-core CPU without hyperthreading has four physical threads in true parallel. More than four threads can still run concurrently through time-slicing. Hyperthreading makes one physical core expose two logical execution contexts; four physical cores can expose eight logical threads.

### Threads vs. Processes

| Threads in one process | Separate processes |
|---|---|
| Related tasks share heap and code segment; stacks and PCs are separate | Unrelated tasks have isolated address spaces |
| Fast, easy shared data | Sharing requires slower IPC |
| Example: UI, spell-check, auto-save | Example: Word and Chrome |

### Shared State and Race Conditions

Demo 1 creates a separate `NumberPrinter` per number, with no shared mutable field. Every number 1-100 prints exactly once, but order is scheduler-dependent.

Demo 2 shares one `NumberPrinter` object across 100 threads. `numToPrint++` is read-modify-write and can interleave: threads may print duplicate values or skip values. It can make `1` disappear and increment to `101`; `main` can print `Bye` before workers finish.

> [!WARNING]
> Calling `thread.run()` directly does not create a worker thread; it synchronously executes as a normal method call.

## Chapter 3 - ExecutorService, Callable, and Future

### Why ExecutorService

Manual thread creation violates the client SRP by mixing task definition with thread management and creates high context-switch overhead. A fixed thread pool provides reusable worker threads, and a waiting queue holds excess jobs until workers finish.

> [!WARNING]
> Fixed-pool threads are non-daemon. Missing `shutdown()` leaves the JVM alive after `main()`.

### Runnable vs. Callable

| Runnable | Callable<V> |
|---|---|
| `void run()` | `V call() throws Exception` |
| No return value | Typed result through `Future<V>` |
| Cannot throw checked exceptions from `run()` | May throw checked exceptions |
| Accepted by `new Thread()` | Submitted only through `ExecutorService` |

### Future and Blocking

`submit()` immediately returns a `Future`, a promise or receipt. `Future.get()` is potentially blocking. If ready, it returns immediately; otherwise, it waits. `get()` throws `InterruptedException` or wraps worker exceptions in `ExecutionException`. Calling `submit(...).get()` immediately destroys concurrency.

### Scaling Callables

Use three phases: submit all tasks and store futures, perform unrelated work, then collect futures. Never call `get()` inside the submission loop. A fixed pool runs tasks in worker threads and results can be collected in submission order.

### Parallel Merge Sort

Split the list, submit both halves, then wait for both futures. Call `.get()` only after both tasks are submitted. Merge sorted halves with a two-pointer merge.

> [!IMPORTANT]
> Waiting on the first merge-sort child before submitting the second destroys parallelism.

## Chapter 4 - Synchronization

### Synchronization Problem

A shared counter starts at 10. `Adder` adds 1 through 10000 and `Subtractor` subtracts 1 through 10000. The final value should remain 10, but unsynchronized read-modify-write operations produce unpredictable values.

| Condition | Explanation |
|---|---|
| Shared mutable data | Multiple threads access a write location |
| Critical section | Code accesses or modifies that resource |
| Non-atomic operation | Read-modify-write can be interrupted |
| Preemption/concurrent execution | Threads enter the critical section together |

A primitive passed to constructors is pass-by-value and creates separate copies. Passing a `Counter` passes the same heap reference to all threads. `join()` makes `main` wait, but does not prevent worker race conditions.

### Solution 1 - Join and Mutex Locks

`ReentrantLock.lock()` acquires or blocks; `unlock()` releases. Adder and Subtractor must receive one shared lock object and one shared Counter. Both thread joins are required before `main` reads the final value. `join()` does not synchronize worker threads; separate lock objects fail.

### Solution 2 - Synchronized Blocks

Syntactic sugar gives easier syntax for existing functionality. `synchronized (object) { ... }` uses the objects intrinsic monitor lock. Nested synchronized blocks can hold two locks: an inner line holds both locks, while outer-only lines hold only the outer lock.

### Solution 3 - Synchronized Methods

Consumers can protect third-party non-thread-safe calls with synchronized blocks. Providers can mark methods synchronized to make same-object calls thread-safe. Only one thread can enter any synchronized method on the same object at a time.

### Solution 4 - Atomic Types and CAS

`val++` becomes read, modify, and write CPU instructions. Preemption can make threads write stale register values. `AtomicInteger` uses hardware CAS: read expected value, compute new value, and atomically update only when memory still matches. Retry otherwise.

### Solution 5 - Producer/Consumer and Semaphores

A producer needs an empty slot and a consumer needs a full slot. Naive add/remove calls lack bounds checks. Size `if` checks race because multiple producers or consumers can evaluate the same state and act together. A mutex fixes bounds but bottlenecks to one thread.

| Primitive | Semaphore meaning |
|---|---|
| `ps = new Semaphore(5)` | Five empty permits initially |
| `cs = new Semaphore(0)` | Zero full permits initially |

Producer: `ps.acquire()` -> add -> `cs.release()`. Consumer: `cs.acquire()` -> remove -> `ps.release()`. A lock allows one thread and ownership matters for unlock. A semaphore allows N threads and any thread may release permits.

> [!WARNING]
> A plain `LinkedList` is not thread-safe for concurrent producer/consumer operations. Use `ConcurrentLinkedQueue`.

## Comparison Tables

### Program vs. Process vs. Thread

| Program | Process | Thread |
|---|---|---|
| Passive executable file | Running program | Unit of execution inside a process |
| Stored on disk | Loaded in RAM | Scheduled on a core |
| No own execution | Own address space | Shares code/heap; owns stack/PC |

### Runnable vs. Callable

| Runnable | Callable |
|---|---|
| `run()` returns void | `call()` returns a value |
| No checked-exception contract | Can throw checked exceptions |
| Directly accepted by `Thread` | Submitted through `ExecutorService` |

### Lock vs. Semaphore

| Lock/Mutex | Semaphore |
|---|---|
| One thread in critical section | Up to N permit holders |
| `lock()`/`unlock()` | `acquire()`/`release()` |
| Owner must unlock | No ownership requirement |

### HashMap vs. Hashtable vs. ConcurrentHashMap

| Type | Thread-safety | Synchronization |
|---|---|---|
| `HashMap` | Not synchronized | External synchronization needed |
| `Hashtable` | Synchronized legacy implementation | Coarse-grained synchronization |
| `ConcurrentHashMap` | Thread-safe concurrent implementation | Fine-grained internal concurrency |

## Key Takeaways and Interview Traps

> [!IMPORTANT]
> `start()` creates/schedules worker execution and returns immediately. Direct `run()` calls execute synchronously.

> [!IMPORTANT]
> Concurrent print order is nondeterministic. It must never be used as a correctness guarantee.

> [!WARNING]
> `join()` waits; it does not provide mutual exclusion.

> [!WARNING]
> Separate lock objects are separate mutexes. All workers need the exact same lock or monitor.

> [!WARNING]
> Do not call `Future.get()` in the Callable submission loop.

> [!WARNING]
> Submit both merge-sort child tasks before waiting on either future.

> [!WARNING]
> Fixed-pool `shutdown()` prevents non-daemon workers from keeping the JVM alive.

## Complete Source Code

Every Java source block below is reproduced exactly and linked relative to this README.

### ch01_intro_to_threads

#### [Adder.java](./ch01_intro_to_threads/exercise/Adder.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.exercise;

public class Adder implements Runnable {
    @Override
    public void run() {
        IO.println("I am the Adder class");
    }
}

// implements Runnable: Runnable is a Java interface with one method, run().
// By implementing it, you're saying "this class is a task that can be run by a thread."
// @Override: tells the compiler you're implementing a method from the interface.
// It makes the compiler check the signature.If you misspell run, you get a compile error instead of a silent bug.
```

#### [Client.java](./ch01_intro_to_threads/exercise/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.exercise;

// A class Client with main method that prints: I am the main class
// Client class should create a new thread and invoke code in a class called Adder.
// The Adder class should print: I am the Adder class
// Client class should create a new thread and invoke code in a class called Subtractor.
// The Subtractor class should print: I am the Subtractor class

// Class	    Role
// Client	    Entry point. Starts the program and launches two threads.
// Adder	    A task that prints I am the Adder class.
// Subtractor	A task that prints I am the Subtractor class.

// A thread is an independent path of execution inside your program. Every Java program starts with one thread, called main.
// The goal is to make main create two more threads, one to run Adder's code and one to run Subtractor's code.

public class Client {
    public static void main(String[] args) {
        IO.println("I am the main class");

        // Create a new thread for Adder
        // new Adder() creates the task object.
        // new Thread(...) creates a thread and hands it that task.
        Adder add = new Adder();
        Thread adderThread = new Thread(add);
        adderThread.start();
        // start() asks the JVM to create a real OS-level thread, and that new thread calls Adder.run().
        // From here on, two threads are alive: main and adderThread.

        // Create a new thread for Subtractor
        // new Subtractor() creates the task object.
        // new Thread(...) creates a thread and hands it that task.
        Subtractor subtract = new Subtractor();
        Thread subtractorThread = new Thread(subtract);
        subtractorThread.start();
    }
}


```

#### [Subtractor.java](./ch01_intro_to_threads/exercise/Subtractor.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.exercise;

public class Subtractor implements Runnable {
    @Override
    public void run() {
        IO.println("I am the Subtractor class");
    }
}
```

#### [Client.java](./ch01_intro_to_threads/running_new_thread/Client.java)

```java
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
```

#### [HelloPrinter.java](./ch01_intro_to_threads/running_new_thread/HelloPrinter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.running_new_thread;

public class HelloPrinter implements Runnable {
    @Override
    public void run() {
        IO.println("Hello from a new class running on a separate thread = " +
                Thread.currentThread().getName());
        int a = 5;
        int b = 2;
        int c = a * b;
        doSomething();
    }

    void doSomething(){
        IO.println("Hello from a new class, doSomething, running on a separate thread = " +
                Thread.currentThread().getName());
    }
}

// implements Runnable: Runnable is a Java interface with one method, run().
// By implementing it, you're saying "this class is a task that can be run by a thread."

```

#### [Client.java](./ch01_intro_to_threads/Single_threaded_execution/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch01_intro_to_threads.Single_threaded_execution;

public class Client {
    public static void main(String[] args) {
        IO.println("Hello World from = " + Thread.currentThread().getName());  // Hello World from = main
        doSomething();
        IO.println("Hello World from = " + Thread.currentThread().getName());
    }
    static void doSomething(){
        IO.println("Hello from a function = " + Thread.currentThread().getName());
    }
}
// By default, every Java program starts on a single thread named main . Calling a normal method executes it
//sequentially on the same thread.
// Lesson: calling a method does not create a thread.
//Thread.currentThread().getName() : Returns the name of the thread currently executing that line of code.
//Execution Behavior: Every statement — including doSomething() — runs sequentially on the main
//thread.
```

### ch02_java_threads_concurrency

#### [Client.java](./ch02_java_threads_concurrency/demo1/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo1;

/*
 * CONCURRENCY, PARALLELISM & CPU CORES
 *
 * 1. EXECUTION MODELS (Google Chrome Analogy: Downloading + UI Clicks)
 *    - Sequential : 1 task at a time. UI freezes until download finishes.
 *    - Concurrent : 1 Core rapidly context-switches between tasks (t1 -> t2 -> t1).
 *                   Feels simultaneous (~3x10^9 ops/sec), but only 1 thread runs
 *                   per core at any exact nanosecond.
 *    - Parallel   : 2+ Cores physically execute multiple threads at the exact same instant.
 *
 * 2. CORES vs. HYPERTHREADING (Quick Interview Q&A)
 *    - 4-core CPU (no hyperthreading) -> Max 4 threads in TRUE PARALLEL.
 *    - Can it run >4 threads CONCURRENTLY? -> YES, via OS time-slicing (context switching).
 *    - Hyperthreading -> Hardware trick where 1 physical core acts as 2 logical cores
 *                        (4 physical cores = 8 threads in parallel).
 *
 *
 * 3. UNDER THE HOOD: RAM, PCB, PROGRAM COUNTER (PC) & CORES
 *    - Process in RAM : Gets an isolated memory boundary (e.g., P1: 1000-2000).
 *    - PCB (Process Control Block): OS metadata per process (PID, open files,
 *                                   memory limits, shared Heap, per-thread Stacks).
 *    - Program Counter (PC): Register storing the memory address of the NEXT
 *                            instruction to execute. Every thread has its OWN PC.
 *    - Common Myth: "CPU runs threads." -> Precise truth: A CORE runs threads.
 *                   (Each core has its own PC & registers; shares MMU & Cache).
 *
 * 4. THREADS vs. PROCESSES (Classic Interview Question)
 *    - Multiple Threads (Same Process):
 *        * Use for RELATED tasks that share data often (e.g., Word Processor:
 *          UI + Spell Check + Auto-Save all reading the same document).
 *        * Memory: Fast & easy — share Heap & Code segment; separate Stack & PC.
 *    - Separate Processes:
 *        * Use for UNRELATED tasks needing isolation (e.g., Word vs. Chrome).
 *        * Memory: Isolated Process Address Space (PAS). Sharing requires slow IPC.
 *
 */

/**
 * DEMO 1: Print 1 to 100 using 100 separate threads (1 thread per number).
 *
 * Expected Output:
 *  - Every number from 1 to 100 prints EXACTLY ONCE.
 *  - Order is NON-DETERMINISTIC (decided by the OS thread scheduler).
 */
public class Client {

    public static void main(String[] args) {
        IO.println("Hi from " + Thread.currentThread().getName() + " thread");

        for (int i = 1; i <= 100; i++) {
            // Create a NEW task object on the Heap per iteration -> NO shared mutable state (thread-safe).
            NumberPrinter task = new NumberPrinter(i);

            // Wrap the Runnable task in a Thread and hand it to the OS scheduler.
            Thread thread = new Thread(task);
            thread.start(); // Allocates a new call stack and runs task.run() asynchronously.
        }

        // Often prints BEFORE the 100 threads finish (see Trap #1 below).
        IO.println("Bye from " + Thread.currentThread().getName() + " thread");
    }
}

/*
 * INTERVIEW TRAPS TO REMEMBER
 * 1. Why does "Bye from main" print in the middle of the numbers?
 *    -> thread.start() is non-blocking. It registers the thread with the OS
 *       and returns immediately, so `main` finishes the loop without waiting.
 *
 * 2. Why thread.start() instead of thread.run()?
 *    -> Calling thread.run() directly does NOT create a new thread; it just
 *       executes run() synchronously on the `main` thread like a normal method.
 */
```

#### [NumberPrinter.java](./ch02_java_threads_concurrency/demo1/NumberPrinter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo1;

public class NumberPrinter implements Runnable { // Step 2 & 3: Task class implementing Runnable
    private int numToPrint; // Instance variable: unique per NumberPrinter object
    public NumberPrinter(int numToPrint) { // Constructor receives the specific number to print
        this.numToPrint = numToPrint;
    }
    @Override
    public void run() { // Step 4 & 5: Code that executes on the new thread
        IO.println(numToPrint + " printed by thread = " + Thread.currentThread().getName());
    }
}

```

#### [Client.java](./ch02_java_threads_concurrency/demo2/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo2;

// Shared State & Race Conditions (The Shared Object Trap)

// Passing ONE Shared NumberPrinter to 100 Threads
// What happens if we optimize memory by creating only one NumberPrinter object outside the loop and passing that same
// object to all 100 threads?

public class Client {
    public static void main(String[] args) {
        IO.println("Hi from demo2 " + Thread.currentThread().getName());
        NumberPrinter np = new NumberPrinter(); // SINGLE object created on Heap outside the loop!
        for(int i = 1; i <= 100; i++){
            Thread t = new Thread(np); // Every thread receives the EXACT SAME np object
            t.start();     // Causes heavy context switching on limited CPU cores

        }
        IO.println("Bye from demo2 " + Thread.currentThread().getName());
    }
}

// Two Subtle Bugs in Demo2:
// 1. Shared State Race Condition: Client creates only one NumberPrinter object and passes it to all 1,00 threads.
// Because numToPrint++ is not atomic, multiple threads can read the same value and print duplicate numbers (or skip
// numbers).
// 2. main finishes early: "Bye from main" often prints before all 1,00 worker threads finish, because t.start() is
// asynchronous and returns immediately.

// WHY DEMO 2 BREAKS — LINE-BY-LINE INTERLEAVING TRACE
// Suppose numToPrint starts at 1 . Look at what happens when threads interleave between L1 ( numToPrint++ ) and L2 ( println ):
// t1 runs L1 ( numToPrint becomes 2 ), then gets paused by the OS before L2.
// t2 runs L1 ( numToPrint becomes 3 ), then gets paused before L2.
// t3 runs L1 ( numToPrint becomes 4 ).
// Now t1 , t2 , and t3 all run L2 → all three print 4 ! Numbers 2 and 3 are completely skipped.
// Furthermore, because numToPrint++ happens before printing, 1 is never printed and values go up to 101 (or less if increments collide).
```

#### [NumberPrinter.java](./ch02_java_threads_concurrency/demo2/NumberPrinter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch02_java_threads_concurrency.demo2;

public class NumberPrinter implements Runnable {
    private int numToPrint = 1; // SHARED variable on Heap! All 100 threads mutate this same field.
    @Override
    public void run() {
        numToPrint++; // Line 1 (L1): NOT atomic (Read -> Add 1 -> Write). Preemption can happen here!
        IO.println(numToPrint + " printed by thread = " + Thread.currentThread().getName()); // Line 2 (L2)
    }
}

```

### ch03_executor_service_callable_future

#### [Client.java](./ch03_executor_service_callable_future/demo1_executorservice/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo1_executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * WHY EXECUTORSERVICE? (THREAD POOL + WAITING QUEUE)
 *
 * 1. TWO PROBLEMS WITH MANUAL THREAD CREATION `new Thread(task)`
 *    - 1. Single Responsibility Principle(SRP) Violation : Client both creates tasks AND manages/schedules threads.
 *      In the manual NumberPrinter approach in java_threads_concurrency_02.demo2, Client is forced to handle two distinct responsibilities:
        Defining the task to be executed on a separate thread (instantiating NumberPrinter ).
        Creating and managing threads and assigning tasks to them ( new Thread(np); t.start(); ).

 *      This violates SRP: a class should have only one reason to change. The client should only define what work needs to be
        done, not how threads are created or scheduled.
 *
 *    - 2. Context Switching Overhead : Spawning 4,000 threads on a 4-core CPU forces
 *      each core to juggle ~1,000 threads, wasting CPU cycles on state-saving.
 *
 * 2. HOW EXECUTORSERVICE FIXES IT (Car Factory / 400 Bananas Analogy)
 *    - Thread Pool (TP)   : Fixed set of reusable worker threads (~proportional to cores).
 *    - Waiting Queue (WQ) : Holds excess jobs. When a pool thread finishes a job,
 *                           it immediately picks the next one from the WQ.
 *    - Result: Client only submits jobs (SRP preserved) & threads are reused.
 */

/*
 * Print 1 to 100 using a 10-thread FixedThreadPool.
 *
 * Expected Output:
 *  - Every number 1..100 prints EXACTLY ONCE in non-deterministic order.
 *  - Only 10 threads are ever created (pool-1-thread-1 through pool-1-thread-10).
 */
public class Client {

    public static void main(String[] args) {
        IO.println("Hi from " + Thread.currentThread().getName());

        // 10 reusable worker threads + internal Waiting Queue for the remaining 90 jobs.
        ExecutorService es = Executors.newFixedThreadPool(10);

        for (int i = 1; i <= 100; i++) {
            NumberPrinter task = new NumberPrinter(i); // Client ONLY creates the job (SRP!)
            es.submit(task);                           // Hand off to Thread Pool / Waiting Queue
            // Thread t = new Thread(np);              // Old manual approach (removed)
            // t.start();
        }

        IO.println("Bye from " + Thread.currentThread().getName());

        // CRITICAL: Orderly shutdown (stops new tasks, finishes queued ones, then exits).
        es.shutdown();
    }
}

/*
 * What happens if you forget `es.shutdown()`?
 * -> The JVM NEVER terminates after main() finishes!  Because pool threads created
by Executors.newFixedThreadPool() are non-daemon threads that stay alive indefinitely waiting for new jobs in the queue.
 */

```

#### [NumberPrinter.java](./ch03_executor_service_callable_future/demo1_executorservice/NumberPrinter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo1_executorservice;

public class NumberPrinter implements Runnable {
    private final int numToPrint; // Per-instance state (no shared-state race condition)

    public NumberPrinter(int numToPrint) {
        this.numToPrint = numToPrint;
    }

    @Override
    public void run() {
        IO.println(numToPrint + " printed by thread = " + Thread.currentThread().getName());
    }
}
```

#### [Client.java](./ch03_executor_service_callable_future/demo2_callable_and_future/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo2_callable_and_future;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/*
 * CALLABLE<V> & FUTURE<V>
 *
 * 1. RUNNABLE vs. CALLABLE<V>
 *    - Runnable    : `void run()` — cannot return a value or throw checked exceptions.
 *    - Callable<V> : `V call() throws Exception` — returns type V via Future<V>.
 *                    NOTE: Cannot pass Callable to `new Thread()`; MUST use ExecutorService.
 *
 * 2. FUTURE<V> (McDonald's Burger Analogy)
 *    - `es.submit(callable)` immediately hands back a "receipt/promise" (`Future<V>`)
 *      while the worker thread cooks in the background.
 *    - Main thread does unrelated work concurrently.
 *    - `future.get()` is POTENTIALLY BLOCKING:
 *        * If result is ready -> returns immediately.
 *        * If still running   -> blocks main thread until call() finishes.
 */

// Submit a Callable task, do unrelated work concurrently, then fetch the result.
public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        GreetingsCreator task = new GreetingsCreator();
        ExecutorService es = Executors.newFixedThreadPool(10);

        // Non-blocking(Submit Callable): immediately returns a Future (promise) without waiting for call() OR while worker runs call().
        Future<String> promiseOfAGreeting = es.submit(task);

        // Unrelated work runs CONCURRENTLY with GreetingsCreator.call()
        IO.println("A hello that is not related to the greeting");
        int mult = 2 * 5;
        IO.println(mult);

        // Take greeting: Potentially blocking main thread ONLY if call() hasn't finished yet.
        String greeting = promiseOfAGreeting.get();   // A potentially blocking statement
        IO.println(greeting);

        es.shutdown();
    }
}

/*
 * 1. Checked Exceptions on `future.get()`:
 *    - `InterruptedException` : Current thread was interrupted while waiting.
 *    - `ExecutionException`   : Wraps any exception thrown inside `call()`.
 *
 * 2. Calling `.get()` immediately after `.submit()`:
 *    - `es.submit(task).get()` blocks right away and destroys concurrency,
 *      turning your async code back into sequential execution.
 */
```

#### [GreetingsCreator.java](./ch03_executor_service_callable_future/demo2_callable_and_future/GreetingsCreator.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo2_callable_and_future;

import java.util.Random;
import java.util.concurrent.Callable;

// generic Callable<T> interface, where T is the return type (e.g., Callable<String> ).
public class GreetingsCreator implements Callable<String> {
    private final Random random = new Random();

    @Override
    public String call() throws Exception {
        int num = Math.abs(random.nextInt()) % 5; // Generates 0..4

        return switch (num) {
            case 0 -> "Hello";
            case 1 -> "Hi";
            case 2 -> "Namaste";
            case 3 -> "Namaskar";
            case 4 -> "Hola";
            default -> "No Greeting for you";
        };
    }
}
```

#### [Client.java](./ch03_executor_service_callable_future/demo3_scaling_callables/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo3_scaling_callables;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/*
 * SCALING CALLABLES (THE 3-PHASE PATTERN)
 *
 * When submitting multiple Callable tasks, ALWAYS separate submission from collection:
 *   Phase 1 (Submit Loop)  : Submit all tasks asynchronously & store Future<V> objects in a collection (like ArrayList<Future<String>> ),.
 *   Phase 2 (Main Work)    : Run unrelated work concurrently while the pool crunches tasks.
 *   Phase 3 (Collect Loop) : Call `promise.get()` on each Future to gather results.
 *
 * Result: 10 pool threads run in parallel while 90 jobs wait in the Waiting Queue,
 *         and results are printed in submission order.
 */

/**
 * Submit 100 Callable tasks to a 10-thread pool and collect all 100 results.
 *
 * Expected Output:
 *  - "Unrelated work" prints first.
 *  - 100 greetings print in submission order, executed by pool-1-thread-1..10.
 */
public class Client {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService es = Executors.newFixedThreadPool(10);
        List<Future<String>> allPromises = new ArrayList<>();

        // PHASE 1: Submit all 100 tasks asynchronously (10 run in TP, 90 wait in WQ)
        for (int i = 1; i <= 100; i++) {
            GreetingsCreator task = new GreetingsCreator();
            Future<String> promise = es.submit(task);
            allPromises.add(promise);
        }

        // PHASE 2: Main thread does unrelated work while pool threads execute tasks
        IO.println("Unrelated work");

        // PHASE 3: Collect results in submission order (blocks only if a task isn't done yet)
        for (Future<String> promise : allPromises) {
            String greeting = promise.get();    // Blocks only if this specific task isn't done yet
            IO.println(greeting);
        }

        es.shutdown();
    }
}

/*
 * 1. NEVER call `.get()` inside the submission loop!
 *    -> `es.submit(task).get()` blocks `main` after task #1 until it finishes,
 *       destroying parallelism and turning your pool into sequential execution.
 *
 * 2. Can you pass a Callable directly to `new Thread(callable)`?
 *    -> NO. `Thread` only accepts `Runnable`. `Callable<V>` MUST go through `ExecutorService`.
 *
 * 3. Does `Future.get()` always block?
 *    -> POTENTIALLY blocking. If the task is already done, it returns immediately;
 *       otherwise it blocks until the result is ready.
 *
 * 4. Does `es.shutdown()` kill running threads immediately?
 *    -> NO. It initiates an orderly shutdown: rejects new tasks, finishes running
 *       and queued tasks, then terminates the pool so the JVM exits cleanly.
 */
```

#### [GreetingsCreator.java](./ch03_executor_service_callable_future/demo3_scaling_callables/GreetingsCreator.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo3_scaling_callables;

import java.util.Random;
import java.util.concurrent.Callable;

public class GreetingsCreator implements Callable<String> {
    private final Random random = new Random();

    @Override
    public String call() throws Exception {
        int num = Math.abs(random.nextInt()) % 5; // Generates 0..4
        String threadName = Thread.currentThread().getName();

        // Appends executing worker thread name to prove thread reuse (pool-1-thread-1..10)
        return switch (num) {
            case 0 -> "Hello from " + threadName;
            case 1 -> "Hi from " + threadName;
            case 2 -> "Namaste from " + threadName;
            case 3 -> "Namaskar from " + threadName;
            case 4 -> "Hola from " + threadName;
            default -> "No Greeting for you from " + threadName;
        };
    }
}
```

#### [Client.java](./ch03_executor_service_callable_future/demo4_parallel_merge_sort/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo4_parallel_merge_sort;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<Integer> list = Arrays.asList(2, 7, 9, 1, 4, 3, 6, 8);

        // Creates a Fixed Thread Pool of 8 worker threads.
        // We pass this SAME ExecutorService into MergeSorter so recursive tasks reuse the pool.
        ExecutorService es = Executors.newFixedThreadPool(8);

        MergeSorter ms = new MergeSorter(es, list);

        // es.submit() is NON-BLOCKING: it immediately returns a Future (a "promise" of the result).
        Future<List<Integer>> promiseOfASortedList = es.submit(ms);

        // .get() is BLOCKING: main thread waits here until the entire parallel sort completes.
        List<Integer> sortedList = promiseOfASortedList.get();
        IO.println(sortedList);

        // CRITICAL: Always shut down the ExecutorService, otherwise non-daemon pool threads
        // stay alive and the JVM will never terminate.
        es.shutdown();
    }
}

```

#### [MergeSorter.java](./ch03_executor_service_callable_future/demo4_parallel_merge_sort/MergeSorter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo4_parallel_merge_sort;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class MergeSorter implements Callable<List<Integer>> {
    List<Integer> listToSort;
    ExecutorService es;

    MergeSorter(ExecutorService es,  List<Integer> listToSort){
        this.listToSort = listToSort;
        this.es = es;
    }

    @Override
    public List<Integer> call() throws Exception {
        // Logs which pool thread is handling which subarray
        IO.println(listToSort + " is processed by " + Thread.currentThread().getName());
        // Base case: a list of 0 or 1 element is already sorted
        if(listToSort.size() <= 1){
            return listToSort;
        }
        // Split listToSort into two halves
        List<Integer> firstHalf = new ArrayList<>();
        List<Integer> secondHalf = new ArrayList<>();
        for(int i = 0; i < listToSort.size(); i++){
            if(i < listToSort.size() / 2){
                firstHalf.add(listToSort.get(i));
            } else {
                secondHalf.add(listToSort.get(i));
            }
        }
        MergeSorter sorterForLeftHalf = new MergeSorter(es, firstHalf);
        MergeSorter sorterForRightHalf = new MergeSorter(es, secondHalf);

        // SEQUENTIAL (commented out): calling .call() directly runs on the SAME thread—no parallelism!
        // List<Integer> sortedFirstHalf = sorterForLeftHalf.call();
        // List<Integer> sortedSecondHalf = sorterForRightHalf.call();

        // PARALLEL: submit BOTH halves to the ExecutorService BEFORE calling .get() on either.
        // If you called .get() on the first half before submitting the second, it would run sequentially!
        Future<List<Integer>> promiseOfSortedFirstHalf = es.submit(sorterForLeftHalf);
        Future<List<Integer>> promiseOfSortedSecondHalf = es.submit(sorterForRightHalf);
        // Wait (block) until both child tasks finish and return their sorted halves
        List<Integer> sortedFirstHalf = promiseOfSortedFirstHalf.get();
        List<Integer> sortedSecondHalf = promiseOfSortedSecondHalf.get();
        return createSortedList(sortedFirstHalf, sortedSecondHalf);
    }

    private static List<Integer> createSortedList(List<Integer> sortedFirstHalf, List<Integer> sortedSecondHalf) {
        List<Integer> sortedList = new ArrayList<>();
        // Standard two-pointer merge of two sorted lists
        int i = 0;
        int j = 0;
        int k = 0;
        while(i < sortedFirstHalf.size() && j < sortedSecondHalf.size()){
            if(sortedFirstHalf.get(i) <= sortedSecondHalf.get(j)){
                sortedList.add(sortedFirstHalf.get(i));
                i++;
                k++;
            } else {
                sortedList.add(sortedSecondHalf.get(j));
                j++;
                k++;
            }
        }
        while(i < sortedFirstHalf.size()){
            sortedList.add(sortedFirstHalf.get(i));
            i++;
            k++;
        }

        while(j < sortedSecondHalf.size()){
            sortedList.add(sortedSecondHalf.get(j));
            j++;
            k++;
        }
        return sortedList;
    }
}

```

### ch04_synchronization_of_threads / synchronization_problem

#### [Adder.java](./ch04_synchronization_of_threads/synchronization_problem/Adder.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.synchronization_problem;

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


```

#### [Client.java](./ch04_synchronization_of_threads/synchronization_problem/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.synchronization_problem;

// The Problem of Synchronization occurs when multiple threads try to access and modify the same shared variable concurrently,
// making the final value of that variable unpredictable.

// FOR EXAMPLE: Picture one shared whiteboard in a room with the number 10 written on it.
// You (Adder) are told to add 1. Your friend (Subtractor) is told to subtract 1.
// Mathematically, 10 + 1 - 1 must equal 10.
// Now watch what goes wrong if you both do your job in your heads at the same time:
// You glance at the whiteboard and remember 10. In your head, you calculate 10 + 1 = 11.
// Before you write 11 on the board, your friend glances at the board—it still says 10. In their head, they calculate 10 - 1 = 9.
// Your friend reaches the board first and writes 9.
// You step up right after them and write 11—the number still stuck in your head.
// The whiteboard ends up showing 11. Your friend's -1 vanished into thin air, even though both of you did perfect math.

// That is the Problem of Synchronization: when two or more threads read and modify the exact same piece of data at the same time,
// they step on each other's updates and produce a random, wrong final answer.

// Problem Statement:
// We have a shared integer counter (initialized to 0 in the conceptual diagram, and 10 in the Java demo).
// Thread 1 ( Adder ) loops from 1 to 10000 and adds i to the counter on every iteration ( c1.val += i ).
// Thread 2 ( Subtractor ) loops from 1 to 10000 and subtracts i from the counter on every iteration
// ( c2.val -= i ).
// Expected Final Value: 10 (every +i is mathematically cancelled by -i ).
// Actual Final Value: Random / unpredictable on every run (e.g., -482190 , 1532010 , 42810 ).

public class Client {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        c.val = 10; // Initial value on the Heap
        // Both Adder and Subtractor receive the SAME object reference 'c'
        Adder a = new Adder(c);
        Subtractor s = new Subtractor(c);

        Thread t1 = new Thread(a);
        t1.start(); // Launches Adder on a new OS thread

        Thread t2 = new Thread(s);
        t2.start(); // Launches Subtractor on another OS thread

        // join(): this makes sure that the threads have finished their work.
        // Blocks main thread until BOTH threads t1 and t2 have completely finished their work.
        t1.join();
        t2.join();

        // Expected: 10 | Actual: Unpredictable random integer due to Race Condition!
        IO.println(c.val);
    }
}

// Why Thread.join() Is Essential:
// Calling t1.start() and t2.start() only schedules the threads to run asynchronously—the main thread
// immediately continues to the next line. Without t1.join() and t2.join() , System.out.println(c.val)
// would print an intermediate value while t1 and t2 are still running. Calling t1.join() pauses the main
// thread until t1 finishes completely.

// Why did we create a Counter class instead of just passing int count = 0 to Adder and Subtractor ?"
// The answer lies in how Java manages Thread Stacks vs. the shared Heap.

// Case 1: Passing Primitive int count = 0;
// Pass-by-Value (Copy of Value):  new Adder(count) and new Subtractor(count) each receive an independent copy of 0.
// main stack holds count = 0 . Heap holds Adder (with its own count ) and Subtractor (with its own count ).
// main 's count remains 0 forever. t1 and t2 never interfere with each other.

// Case 2: Passing Counter c = new Counter():
// Pass-by-Value of Reference: c , a.c1 , and s.c2 all store the exact same Heap memory address (e.g., 4k ).
// Each thread has its own Stack ( main , t1 , t2 ), but all three point to ONE Counter object at address 4k on the shared Heap.
// t1 and t2 concurrently mutate 4k.val , producing a Synchronization Problem(Race Condition).

// The 4 Conditions That Lead to a Synchronization Problem:
//   1.Shared Mutable Data: Multiple threads share access to the same memory location (Heap object) and at least one thread writes to it.
//   (Read-only shared data is always thread-safe.)
//   2.Critical Section: The specific section of code that accesses or modifies the shared resource (e.g., c1.val += i and c2.val -= i ).
//   3.Non-Atomic Operations: The critical section consists of multiple CPU instructions (Read → Modify → Write) that can be interrupted mid-way.
//   4.Preemption / Concurrent Execution (Race Condition): Multiple threads enter the critical section at the same time (via multicore parallelism or OS preemption),
//   making the output depend on the unpredictable execution order.
```

#### [Counter.java](./ch04_synchronization_of_threads/synchronization_problem/Counter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.synchronization_problem;

public class Counter {
    int val  = 0;
}

```

#### [Subtractor.java](./ch04_synchronization_of_threads/synchronization_problem/Subtractor.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.synchronization_problem;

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

```

### ch04_synchronization_of_threads / Solution_for_synchronization_problems / sol1_join_and_mutex_locks

#### [Adder.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol1_join_and_mutex_locks/Adder.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol1_join_and_mutex_locks;

import java.util.concurrent.locks.Lock;

public class Adder implements Runnable {
    Counter c1;
    Lock lock;   // Reference to the SHARED lock object

    Adder(Counter c, Lock lock){
        c1 = c;
        this.lock = lock;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 10000; i++) {
            lock.lock();  // Acquire mutex before entering Critical Section
            c1.val += i; // Critical Section: safe from Subtractor interference
            lock.unlock(); // Release mutex so Subtractor can proceed
        }
    }
}

```

#### [Client.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol1_join_and_mutex_locks/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol1_join_and_mutex_locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/*
* - Previously, We have a single shared Counter object initialized with c.val = 10 . Two tasks— Adder (adds 1..10000 )
*   and Subtractor (subtracts 1..10000 )—both receive a reference to the same Counter object and run
*   concurrently on two separate threads ( t1 and t2 ).
*
* - Expected Result: Since every +i is cancelled out by a -i , the final value of c.val must be 10 .
*   Actual Result (without synchronization): A random, inconsistent number on every run (e.g.,
*   -4321 , 12890 , etc.) because both threads read, modify, and write c.val simultaneously, overwriting each other's updates.
*
* - HOW TO SOLVE SYNCHRONIZATION:
*   Since we must share data (Condition 1) and we cannot control OS CPU pre-emption (Condition 3),
*   the only reliable way to fix synchronization problems is to eliminate Condition 2 (Race Condition)
*   —ensuring at most one thread enters the Critical Section at any given time.
*
* - Thread.join():
*   Before printing c.val in main() , we must ensure worker threads t1 and t2 have actually finished
*   executing. Otherwise, main() will print an incomplete intermediate value.
* - EXACT DEFINITION: t.join() makes the invoking thread (e.g., main ) pause and wait until the invoked thread ( t )
*   finishes its execution completely.
*
* - Solution 1: Mutex Locks ( Lock & ReentrantLock )
*   A Mutex (Mutual Exclusion Lock) is a key-like mechanism that ensures only one thread can hold the lock
*   and execute the Critical Section at a time. In Java, we use the java.util.concurrent.locks.Lock interface
*   with its standard implementation ReentrantLock .
*
* - lock.lock() : Acquires the lock if available. If another thread currently holds it, the calling thread
*   blocks (waits) until the lock is released.
*
* - lock.unlock() : Releases the lock so another waiting thread can acquire it and enter its Critical Section.
*/

public class Client {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        c.val = 10; // Initial shared value

        Lock lock = new ReentrantLock(); // Create ONE shared lock instance

        Adder a = new Adder(c, lock); // Pass same Counter & same Lock
        Subtractor s = new Subtractor(c, lock);

        Thread t1 = new Thread(a);
        t1.start();

        Thread t2 = new Thread(s);
        t2.start();

        // Ensures main waits until both worker threads finish their work
        t1.join();
        t2.join();

        System.out.println(c.val); // Guaranteed to print 10 every single time
    }
}



/*
* - Why Both t1.join() AND t2.join() Are Required:
*   In Client.java , we write t1.start(); t2.start(); t1.join(); t2.join(); . Both joins are necessary
*   regardless of which thread finishes first:
*
* - Case A ( t1 finishes before t2 ): mt waits at t1.join() until t1 ends, then moves to t2.join()
*   and waits until t2 ends.
* - Case B ( t2 finishes before t1 ): mt waits at t1.join() until t1 ends. When mt reaches
*   t2.join() , t2 is already finished, so t2.join() returns immediately without blocking.
*
* - DOES JOIN() SOLVE SYNCHRONIZATION?
*   NO! Placing t1.join(); t2.join(); after t1.start(); t2.start(); only makes main wait for both
*   threads to finish. While t1 and t2 are running, they still execute concurrently and still suffer from
*   race conditions unless protected by a lock!
*
* - SEPARATE LOCKS FAIL COMPLETELY!
*   Both Adder and Subtractor must share the exact same Lock object. If you pass new
*   ReentrantLock() separately to each thread, each thread locks its own private key, both enter their
*   Critical Sections simultaneously, and the race condition returns!
*
*/
```

#### [Counter.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol1_join_and_mutex_locks/Counter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol1_join_and_mutex_locks;

public class Counter {
    int val = 0;
}

```

#### [Subtractor.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol1_join_and_mutex_locks/Subtractor.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol1_join_and_mutex_locks;

import java.util.concurrent.locks.Lock;

public class Subtractor implements Runnable {
    Counter c2;
    Lock lock; // Reference to the SAME shared lock object

    Subtractor(Counter c, Lock lock) {
        c2 = c;
        this.lock = lock;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 10000; i++) {
            lock.lock(); // Blocks here if Adder currently holds the lock
            c2.val -= i; // Critical Section: safe from Adder interference
            lock.unlock(); // Release mutex after finishing updates
        }

    }
}

```

### ch04_synchronization_of_threads / Solution_for_synchronization_problems / sol2_synchronized_block

#### [Adder.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol2_synchronized_block/Adder.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol2_synchronized_block;

import java.util.concurrent.locks.Lock;

public class Adder implements Runnable {
    final Counter c1;

    Adder(Counter c){
        c1 = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            synchronized (c1) {
                // Locks on Counter obj
                c1.val += i;
            }  // Auto-unlocks here
        }
    }
}

```

#### [Client.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol2_synchronized_block/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol2_synchronized_block;

/*
* - HOW TO SOLVE SYNCHRONIZATION: SOLUTION:2
*   Solution 2: Synchronized Block:
*
* - What is Syntactical Sugar?
*   Syntactical sugar is cleaner, easier-to-write syntax for an existing functionality—it does not introduce brandnew underlying capability.
*
*   1. Syntactical Sugar: for (int val : list) { sout(val); }
*   2. Underlying Equivalent: Iterator<Integer> it = list.iterator(); while (it.hasNext()) {
*   sout(it.next()); }
*
*   Similarly, the synchronized keyword is syntactical sugar over a Mutex Lock. Every Java object has a builtin intrinsic lock (monitor). Writing synchronized (c1) { ... } automatically acquires the lock on object c1
*   upon entering the block and releases it upon exiting—no need to manually create or pass a Lock object!
*
* - NESTED SYNCHRONIZED BLOCKS
*   You can nest locks when a Critical Section touches two shared objects: inside synchronized (c1) { L1;
*   synchronized (c2) { L3; } L5; } , lines L1 and L5 hold only c1 's lock, while L3 holds both c1 and c2 's locks.
*
*/

public class Client {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        c.val = 10; // No lock object needed!

        Adder a = new Adder(c);
        Subtractor s = new Subtractor(c);

        Thread t1 = new Thread(a);
        t1.start();

        Thread t2 = new Thread(s);
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c.val);
    }
}
```

#### [Counter.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol2_synchronized_block/Counter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol2_synchronized_block;

public class Counter {
    int val = 0;
}

```

#### [Subtractor.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol2_synchronized_block/Subtractor.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol2_synchronized_block;

import java.util.concurrent.locks.Lock;

public class Subtractor implements Runnable {
    final Counter c2;

    Subtractor(Counter c) {
        c2 = c;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 10000; i++) {
            synchronized (c2) {     // Same Counter obj!
                        c2.val -= i;
            }
        }
    }
}

```

### ch04_synchronization_of_threads / Solution_for_synchronization_problems / sol3_synchronized_method

#### [Adder.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol3_synchronized_method/Adder.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol3_synchronized_method;

public class Adder implements Runnable {
    Counter c1;
    Adder(Counter c) {
        c1 = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            c1.incVal(i); // Clean! No lock code here
        }
    }
}

```

#### [Client.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol3_synchronized_method/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol3_synchronized_method;

/*
* - HOW TO SOLVE SYNCHRONIZATION: SOLUTION:3
*   Solution 3: Synchronized Method:
*
* - The Two Perspectives of a Developer:
*   Perspective 1 — As a User (Consumer): You are writing a multi-threaded app using a class written by
*   someone else (which is not thread-safe). You cannot edit their class, so you protect shared calls yourself
*   using a synchronized block.
*   Perspective 2 — As a Provider (Library Author): You are designing a class (like Counter) that other
*   developers might use in a multi-threaded environment. To make your class inherently thread-safe, you mark
*   its methods as synchronized .
*
* - The Golden Rule of Synchronized Methods:
*   Suppose class A has synchronized void fun1() , synchronized void fun2() , and non-synchronized void
*   fun3() , with two instances A o1 = new A(); A o2 = new A();
* - Rule: Only 1 thread can enter ANY of the synchronized methods on the SAME object at the same time.
*   Thread T1 Calls Thread T2 Calls Run Together.
*
*/

public class Client {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter(10);

        Adder a = new Adder(c);
        Thread t1 = new Thread(a);

        Subtractor s = new Subtractor(c);
        Thread t2 = new Thread(s);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c.getVal());
    }
}
```

#### [Counter.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol3_synchronized_method/Counter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol3_synchronized_method;

public class Counter {
    private int val = 0; // Encapsulated!

    public Counter(int val) {
        this.val = val;
    }

   // Locks on 'this' Counter object automatically
    public synchronized void incVal(int offset) {
        val += offset;
    }
    public synchronized int getVal() {
        return val;
    }
}

```

#### [Subtractor.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol3_synchronized_method/Subtractor.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol3_synchronized_method;

public class Subtractor implements Runnable {
    Counter c2;
    Subtractor(Counter c) {
        c2 = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            c2.incVal(-i); // Thread-safe call
        }
    }
}

```

### ch04_synchronization_of_threads / Solution_for_synchronization_problems / sol4_atomic_datatypes_and_cas

#### [Adder.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol4_atomic_datatypes_and_cas/Adder.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol4_atomic_datatypes_and_cas;

public class Adder implements Runnable {
    Counter c1;
    Adder(Counter c) {
        c1 = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            c1.val.getAndAdd(i); // Atomic += i
        }
    }
}

```

#### [Client.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol4_atomic_datatypes_and_cas/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol4_atomic_datatypes_and_cas;

/*
* - HOW TO SOLVE SYNCHRONIZATION: SOLUTION:4 Atomic Data Types & CAS
* - Why val++ Is NOT Atomic at the CPU Level
*   Although val++ looks like a single line of Java, the CPU executes it as 3 separate instructions:
*   1. Read: Load val from memory into a CPU register ( reg = val ).
*   2. Modify: Increment the register ( reg = reg + 1 ).
*   3. Write: Store the register back to memory ( val = reg ).
*
*   If the OS pre-empts Adder after Step 1 or 2, it saves Adder 's register state in its PCB (Process Control
*   Block) and switches to Subtractor . When Adder resumes, it writes its stale register value back—causing a
*   lost update.
*
* - How AtomicInteger Fixes This (Lock-Free CAS):
*   AtomicInteger (from java.util.concurrent.atomic ) uses a hardware-level CPU instruction called CAS
*   (Compare-And-Swap). It reads the current value, computes the new value, and atomically updates memory
*   only if the memory value hasn't changed in the meantime—otherwise it retries in a tight loop. No heavy OS
*   mutex locks required!
*/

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
```

#### [Counter.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol4_atomic_datatypes_and_cas/Counter.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol4_atomic_datatypes_and_cas;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
    AtomicInteger val = new AtomicInteger(0);
}

```

#### [Subtractor.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol4_atomic_datatypes_and_cas/Subtractor.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol4_atomic_datatypes_and_cas;

public class Subtractor implements Runnable {
    Counter c2;
    Subtractor(Counter c) {
        c2 = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            c2.val.getAndAdd(-i); // Atomic -= i;
        }
    }
}

```

### ch04_synchronization_of_threads / Solution_for_synchronization_problems / sol5_producer_consumer_and_semaphores

#### [Client.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol5_producer_consumer_and_semaphores/Client.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol5_producer_consumer_and_semaphores;

// import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;
import java.util.concurrent.Semaphore;

/*
 * PRODUCER–CONSUMER PROBLEM & SEMAPHORES:
 *
 * - Producer–Consumer Problem (The Shirt Store Analogy):
 *   Imagine a retail Store represented by a fixed-capacity queue (Queue<Shirt> store with cap = 5 slots):
 *   1. Producer: Wants to enter the store and add a new shirt into an empty slot.
 *   2. Consumer: Wants to enter the store and pick (remove) a shirt from a full slot.
 *
 * - THE TWO CORE CONCURRENCY REQUIREMENTS:
 *   1. How many concurrent Producers should be allowed in the store?
 *      → Equal to the number of EMPTY slots currently in the store.
 *   2. How many concurrent Consumers should be allowed in the store?
 *      → Equal to the number of FULL slots currently in the store.
 *
 * -------------------------------------------------------------------------------------------------
 * - WHY SIMPLE SOLUTIONS FAIL (EVOLUTION: APPROACH 1 → 2 → 3):
 *   1. Approach 1 (Naive):
 *      - Producer calls store.add(new Shirt()); Consumer calls store.remove() directly.
 *      - Problem: No bounds checking at all. Producers overflow the store past cap = 5;
 *        Consumers crash with NoSuchElementException on an empty store.
 *
 *   2. Approach 2 (if Checks):
 *      - Producer: if (store.size() < cap) store.add(new Shirt());
 *      - Consumer: if (store.size() > 0) store.remove();
 *      - Problem: RACE CONDITION!
 *        * If size == 4 and cap == 5, both P1 and P2 evaluate (4 < 5 == true), then both add a shirt
 *          → 6 shirts (overflow!).
 *        * If size == 1, both C1 and C2 evaluate (1 > 0 == true), then both remove
 *          → C2 crashes on an empty queue (underflow!).
 *
 *   3. Approach 3 (Mutex Lock):
 *      - Wrap the if-check and add()/remove() inside lock.lock() and lock.unlock().
 *      - Problem: Fixes overflow/underflow, BUT FAILS THE ORIGINAL REQUIREMENT!
 *        A Mutex Lock allows only 1 thread in the store at a time. Even if all 5 slots are empty,
 *        4 other producers are forced to wait outside (severe concurrency bottleneck).
 *
 * -------------------------------------------------------------------------------------------------
 * - HOW TO SOLVE SYNCHRONIZATION: Solution 5 — Semaphores:
 *   To allow multiple (up to N) threads into a Critical Section concurrently, Java provides
 *   java.util.concurrent.Semaphore:
 *   1. Semaphore sem = new Semaphore(3);
 *      — Initializes the semaphore with 3 permits (3 threads allowed in the CS at the same time).
 *   2. sem.acquire();
 *      — Decrements the permit count by 1 and lets the thread proceed.
 *        If the count is 0, the calling thread BLOCKS (waits) until another thread calls release().
 *   3. sem.release();
 *      — Increments the permit count by 1, allowing a blocked thread to proceed.
 *
 * - 4-Thread Trace with Semaphore sem = new Semaphore(3):
 *   Initial permits: sem = 3
 *   1. t1 calls sem.acquire() → sem becomes 2 (t1 enters CS)
 *   2. t2 calls sem.acquire() → sem becomes 1 (t2 enters CS)
 *   3. t3 calls sem.acquire() → sem becomes 0 (t3 enters CS)
 *   4. t4 calls sem.acquire() → sem == 0 → t4 BLOCKS and waits!
 *   5. t1 finishes CS & calls sem.release() → sem becomes 1 → t4 wakes up, acquires permit (sem = 0), enters CS!
 *
 * -------------------------------------------------------------------------------------------------
 * - LOCK (MUTEX) vs. SEMAPHORE:
 *   1. Concurrency Limit:
 *      - Lock      : Allows ONLY 1 thread in the Critical Section at a time.
 *      - Semaphore : Allows MULTIPLE threads (N) in the Critical Section simultaneously.
 *   2. Entry Operation:
 *      - Lock      : lock.lock() — proceeds if free, blocks if taken.
 *      - Semaphore : sem.acquire() — proceeds & decrements if sem > 0; blocks if sem == 0.
 *   3. Exit Operation & Ownership:
 *      - Lock      : lock.unlock() — frees the lock (MUST be called by the thread that owns it).
 *      - Semaphore : sem.release() — increments permit count (NO ownership; can be called by ANY thread!).
 *
 * -------------------------------------------------------------------------------------------------
 * - APPROACH 4: SOLVING PRODUCER–CONSUMER WITH TWO SEMAPHORES:
 *   Key Trick: Thread A can acquire Semaphore 1 and release Semaphore 2!
 *   We create two semaphores:
 *   1. Semaphore ps = new Semaphore(5); → Tracks EMPTY slots (initially 5; up to 5 Producers can enter).
 *   2. Semaphore cs = new Semaphore(0); → Tracks FULL slots  (initially 0; Consumers block until a shirt is added).
 *
 *   Flow (No if-checks needed!):
 *   - Producer: ps.acquire() → store.add(new Object()) → cs.release()  (signals a full slot is ready)
 *   - Consumer: cs.acquire() → store.remove()          → ps.release()  (signals an empty slot is free)
 *
 * -------------------------------------------------------------------------------------------------
 * - IS LinkedList SAFE HERE?
 *   NO! In Client.java, using Queue<Object> store = new LinkedList<>() is NOT thread-safe.
 *   Because ps and cs allow up to 5 threads to call store.add() and store.remove() CONCURRENTLY,
 *   a plain LinkedList can still suffer internal pointer corruption under heavy load.
 *   → Fix in production/interviews: Use ConcurrentLinkedQueue<>() instead of LinkedList<>().
 * -------------------------------------------------------------------------------------------------
 */

public class Client {
    public static void main(String[] args) {
        // Queue<Object> store = new LinkedList<>();   NOT thread-safe.

        // Thread-safe queue so multiple Producers & Consumers can add/remove concurrently
        Queue<Object> store = new ConcurrentLinkedQueue<>();
        int cap = 5;
        Semaphore ps = new Semaphore(5); // 5 empty slots initially
        Semaphore cs = new Semaphore(0); // 0 full slots initially

        for (int i = 1; i <= 1000; i++) {
            Producer p = new Producer("p" + i, ps, cs, store);
            Thread tforp = new Thread(p);
            tforp.start();

            Consumer c = new Consumer("c" + i, ps, cs, store);
            Thread tforc = new Thread(c);
            tforc.start();
        }
    }

}
```

#### [Consumer.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol5_producer_consumer_and_semaphores/Consumer.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol5_producer_consumer_and_semaphores;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Consumer implements Runnable {
    private final String name;
    private final Semaphore ps; // Producer semaphore (tracks empty slots)
    private final Semaphore cs; // Consumer semaphore (tracks full slots)
    private final Queue<Object> store;

    public Consumer(String name, Semaphore ps, Semaphore cs, Queue<Object> store) {
        this.name = name;
        this.ps = ps;
        this.cs = cs;
        this.store = store;
    }

    @Override
    public void run() {
        try {
            cs.acquire(); // Wait for a full slot (decrements cs; blocks if cs == 0)
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        store.remove(); // Remove shirt from the store
        System.out.println(name + " removed a shirt. Store size is now " + store.size());
        ps.release(); // Signal a Producer that an empty slot is free (increments ps)
    }
}

```

#### [Producer.java](./ch04_synchronization_of_threads/Solution_for_synchronization_problems/sol5_producer_consumer_and_semaphores/Producer.java)

```java
package system_design.backend_low_level_design.multithreading_and_concurrency.ch04_synchronization_of_threads.Solution_for_synchronization_problems.sol5_producer_consumer_and_semaphores;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Producer implements Runnable {
    private final String name;
    private final Semaphore ps; // Producer semaphore (tracks empty slots)
    private final Semaphore cs; // Consumer semaphore (tracks full slots)
    private final Queue<Object> store;

    public Producer(String name, Semaphore ps, Semaphore cs, Queue<Object> store) {
        this.name = name;
        this.ps = ps;
        this.cs = cs;
        this.store = store;
    }

    @Override
    public void run() {
        try {
            ps.acquire(); // Wait for an empty slot (decrements ps; blocks if ps == 0)
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        store.add(new Object()); // Add shirt to the store
        System.out.println(name + " added a shirt. Store size is now " + store.size());
        cs.release(); // Signal a Consumer that a new shirt is available (increments cs)
    }
}

```

