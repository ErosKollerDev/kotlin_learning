Virtual Threads Demo (Java 21)

This repository contains a minimal, self-contained demo that shows how to use Java 21 Virtual Threads. It does not require any build tool; you can compile and run it with plain javac/java.

Prerequisites
- Java 21 installed (java and javac on your PATH)
- A terminal

Check your Java version
- java -version
  Expect something like: openjdk version "21" 2023-09-19

Project layout (relevant parts)
- src/academy/learnprogramming/virtualthreads/DemoVirtualThreads.java — the demo code

How to compile and run
1) Create an output directory for compiled classes:
   mkdir -p out/classes

2) Compile the demo:
   javac -d out/classes src/academy/learnprogramming/virtualthreads/DemoVirtualThreads.java

   Notes:
   - No --enable-preview is needed in Java 21 because Virtual Threads are GA (final), not preview.

3) Run the demo:
   java -cp out/classes academy.learnprogramming.virtualthreads.DemoVirtualThreads

What the demo shows
1) Launch a few Virtual Threads directly with Thread.ofVirtual().start(...)
   - Each task prints its name and sleeps briefly to simulate work.
   - Virtual Threads are very lightweight, so starting many of them is cheap.

2) Use an ExecutorService that creates a new Virtual Thread per task
   - try (var executor = Executors.newVirtualThreadPerTaskExecutor()) { ... }
   - Submit multiple tasks and wait for them to complete.

3) Simple timing
   - The program measures elapsed time for the executor section so you can see roughly how long a batch of tasks takes.

4) Optional comparison idea
   - If you want to experiment, you can swap the virtual-thread executor with a fixed thread pool to see behavioral differences. This project keeps the code simple and focused on Virtual Threads.

Source code explained (short)
- Thread.ofVirtual().start(runnable) starts a Virtual Thread immediately.
- Thread.startVirtualThread(runnable) is a convenience method that also starts a Virtual Thread.
- Executors.newVirtualThreadPerTaskExecutor() returns an ExecutorService that runs each submitted task on its own Virtual Thread.
- Because Virtual Threads are cheap to create, this model often scales better for IO-bound workloads.

Troubleshooting
- If you see a ClassNotFoundException on run, ensure you used -d out/classes when compiling and set -cp out/classes when running, matching the package name academy.learnprogramming.virtualthreads.
- Ensure you are really using Java 21 (java -version). If on an older Java, upgrade or use a JDK 21 install.

License
- For learning/demo purposes.