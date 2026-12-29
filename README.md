# Java and System Design

A continuously evolving learning repository for Java programming, object-oriented design, concurrency, data structures and algorithms, and system design.

The examples are intentionally small and explanatory: each file demonstrates a concept directly, often with inline comments or multiple variants of the same problem. This repository is suitable for learning, revision, interview preparation, and building a path toward low-level and high-level system design.

> **Repository status:** Work in progress. New topics and implementations are added regularly.

## Table of Contents

- [What This Repository Covers](#what-this-repository-covers)
- [Repository Layout](#repository-layout)
- [Learning Topics](#learning-topics)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Running Examples](#running-examples)
- [JVM Notes](#jvm-notes)
- [Recommended Learning Path](#recommended-learning-path)
- [Roadmap](#roadmap)
- [Contributing](#contributing)

## What This Repository Covers

| Area | Current content |
| --- | --- |
| Core Java | Variables, primitive and reference types, wrappers, strings, arrays, input/output, dates and time, enums, and packages |
| Problem solving | Number problems, string problems, and array problems |
| Object-oriented programming | Classes, constructors, encapsulation, abstraction, inheritance, polymorphism, interfaces, modifiers, `this`, `super`, `static`, copy behavior, and inner/anonymous classes |
| Multithreading and concurrency | Threads, `Runnable`, `ExecutorService`, `Callable`, `Future`, parallel merge sort, synchronization problems, and solutions |
| JVM | A separate `jvm-explained.docx` study document |

## Repository Layout

```text
Java-And-System-Design/
├── jvm-explained.docx
├── src/
│   ├── basics/
│   ├── problem_solving/
│   │   ├── basics/
│   │   ├── arrays/
│   │   └── strings/
│   └── system_design/
│       └── backend_low_level_design/
│           ├── object_oriented_programming/
│           └── multithreading_and_concurrency/
├── .gitignore
└── README.md
```

### Core Java basics

The `src/basics` package contains introductory examples:

- `Hello.java` - simple program entry point
- `Welcome.java` - welcome output using `LocalDate`
- `VariablesAndTypes.java` - primitive types, wrappers, scopes, type inference, and variable lifetime
- `InputOutput.java` - console input and output
- `Strings.java` - string operations and text handling
- `JArrays.java` - array concepts
- `DateAndTime.java` - Java date and time APIs
- `Enum.java` - enum declarations and usage
- `PackagesAndApi.java` - packages and API usage

### Problem solving

The `src/problem_solving` package is organized by category:

```text
problem_solving/
├── basics/
│   ├── Armstrong.java
│   ├── Factorial.java
│   ├── IsPrime.java
│   ├── PalindromeNumber.java
│   └── ReverseNumber.java
├── arrays/
│   ├── ArrayBasics.java
│   ├── CommonElements.java
│   └── LargestAndSecondLargest.java
└── strings/
    ├── CountStringChars.java
    ├── PalindromeString.java
    └── ReverseString.java
```

### Object-oriented programming

The examples in `src/system_design/backend_low_level_design/object_oriented_programming` cover:

- Classes and objects
- Anonymous and inner classes
- Methods and method overloading
- Constructors and shallow/deep copy
- Inheritance
- Abstract classes and constructors
- Interfaces and multiple inheritance scenarios
- Encapsulation, abstraction, and polymorphism
- `static`, `this`, `super`, and Java modifiers

### Multithreading and concurrency

The concurrency examples are divided into chapters:

1. **Introduction to threads** - single-threaded execution, thread creation, and a basic exercise
2. **Java threads and concurrency** - thread demos and concurrent number printing
3. **ExecutorService, Callable, and Future** - thread pools, callable tasks, scaled callables, and parallel merge sort
4. **Thread synchronization** - a race-condition example followed by a join-and-mutex-lock solution

## Learning Topics

This repository currently includes:

- Java syntax and program structure
- Primitive and reference data types
- Wrapper classes and autoboxing
- String and array operations
- Basic console input/output
- Date and time APIs
- Enums and packages
- Static and instance members
- Object creation and memory references
- Constructors and copy behavior
- Interfaces and abstract classes
- Inheritance and polymorphism
- Thread lifecycle and thread creation
- `ExecutorService` thread pools
- `Callable` and `Future`
- Parallel task execution
- Shared mutable state
- Join, mutex, and synchronization concepts
- Number, string, and array problem-solving patterns

## Prerequisites

- JDK 25 or newer is recommended
- IntelliJ IDEA is recommended for the easiest setup
- VS Code with Java Extension Pack is also supported
- Git for cloning and updates

Some of the newer basic examples use Java's modern launch syntax and `IO` convenience API. For older JDKs, use a JDK 25+ distribution or adapt an example to `public static void main(String[] args)` and `System.out`.

## Getting Started

Clone the repository:

```bash
git clone https://github.com/onkar-karale/Java-And-System-Design.git
cd Java-And-System-Design
```

Open the repository folder in an IDE. Use `src` as the source root if the IDE does not detect it automatically.

To keep generated class and build files out of version control, the repository ignores:

```text
*.class
out/
target/
build/
.idea/
*.iml
.DS_Store
```

## Running Examples

### IntelliJ IDEA

1. Open the repository.
2. Mark `src` as a **Sources Root** if necessary.
3. Open a file containing a `main` entry point.
4. Click the green run icon beside the class or entry method.

### Command line

Compile a package and run a class with a traditional static entry point:

```bash
javac -d out src/basics/VariablesAndTypes.java
java -cp out basics.VariablesAndTypes
```

Run a concurrency example:

```bash
javac -d out \
  src/system_design/backend_low_level_design/multithreading_and_concurrency/ch03_executor_service_callable_future/demo4_parallel_merge_sort/*.java

java -cp out \
  system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo4_parallel_merge_sort.Client
```

Compile all source files together:

```bash
mkdir -p out
find src -name "*.java" -print0 | xargs -0 javac -d out
```

> Compilation output may vary if a future addition introduces dependencies or requires a newer JDK. Use the module-specific instructions if those examples include them.

## JVM Notes

`jvm-explained.docx` is a supporting study document for JVM concepts. Review it alongside the Java source examples to connect language behavior with JVM memory and execution concepts.

## Recommended Learning Path

1. Start with `src/basics`.
2. Practice the problem-solving examples in `src/problem_solving`.
3. Study object-oriented concepts in `src/system_design/backend_low_level_design/object_oriented_programming`.
4. Move through the multithreading chapters in numerical order.
5. Compare the synchronization problem with its solution, then try modifying the examples to observe race conditions and locks.

## Roadmap

Planned additions may include:

- Advanced core Java and Collections Framework
- Generics and functional programming
- Exceptions and logging
- Java I/O and serialization
- JVM internals and garbage collection
- Design patterns
- Low-level design case studies
- High-level architecture and distributed systems
- API, database, caching, messaging, and scalability concepts
- Additional DSA topics and Java solutions
- Machine-coding interview problems

Completed and upcoming modules may change as the repository evolves.

## Contributing

This repository is primarily a personal learning collection. Suggestions are welcome through GitHub issues and pull requests.

For new examples, keep the existing style:

- Place files in the appropriate package and topic folder
- Keep examples focused on one concept
- Add clear comments for non-obvious behavior
- Include a runnable entry point or clearly identify the required client class
- Avoid adding build artifacts or IDE-specific files
