package academy.learnprogramming.virtualthreads;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class DemoVirtualThreads {
    static void main(String[] args) throws InterruptedException {
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("Virtual Threads demo starting...\n");

        // 1) Start a few Virtual Threads directly
        System.out.println("1) Starting a few Virtual Threads directly with Thread.ofVirtual().start(...)\n");
        List<Thread> threads = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            int taskId = i;
            Thread t = Thread.ofVirtual().name("vt-direct-" + taskId).start(() -> doWork(taskId, (long) (Math.random() * 3000) ));
            threads.add(t);
        }
        // Wait for the above threads to finish
        threads.forEach(DemoVirtualThreads::joinSilently);

        // 2) Use an Executor that creates a Virtual Thread per task
        System.out.println("\n2) Using Executors.newVirtualThreadPerTaskExecutor() for many tasks\n");
        Instant start = Instant.now();
//        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
//            List<Callable<String>> tasks = new ArrayList<>();
//            for (int i = 1; i <= 20; i++) {
//                int id = i;
//                tasks.add(() -> {
//                    doWork(id, 150);
//                    return "done-" + id;
//                });
//            }
//
//            List<Future<String>> futures = executor.invokeAll(tasks);
//            // ensure all completed without exception
//            for (Future<String> f : futures) {
//                try {
//                    f.get();
//                } catch (ExecutionException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        } catch (InterruptedException ie) {
//            Thread.currentThread().interrupt();
//        }
        Instant end = Instant.now();
        System.out.println("Executor batch completed in ~" + Duration.between(start, end).toMillis() + " ms\n");

        // 3) Also show the convenience method Thread.startVirtualThread(...)
        System.out.println("3) Also starting a Virtual Thread with Thread.startVirtualThread(...)\n");
        Thread t = Thread.startVirtualThread(() -> doWork(99, 9000));

        t.join();
        Thread.sleep(2000);

        joinSilently(t);

        System.out.println("\nVirtual Threads demo finished.");
    }

    private static void doWork(int id, long sleepMillis) {
        String threadName = Thread.currentThread().getName();
        System.out.printf("[%s] Task %d: started%n sleep in: %d", threadName, id, sleepMillis);
        try {
            // Simulate IO-bound work
            Thread.sleep(sleepMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.printf("[%s] Task %d: finished%n", threadName, id);
    }

    /**
     * Waits for the specified thread to complete while silently handling any interruption.
     * This method joins the thread and preserves the interrupt status if an InterruptedException occurs.
     *
     * @param t the thread to wait for completion
     */
    private static void joinSilently(Thread t) {
        try {
            t.join();  // Block until thread completes
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();  // Preserve interrupt status
        }
    }
}