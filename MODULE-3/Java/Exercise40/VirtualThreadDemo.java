package Exercise40;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.stream.IntStream;

/*
 * VirtualThreadDemo - Demonstrates virtual threads (preview in Java 19, 20, 21)
 * Virtual threads are lightweight threads managed by the JVM.
 * They enable high-throughput concurrent applications.
 *
 * To run (Java 21+): no flags needed
 * To run (Java 19-20): --enable-preview
 */
public class VirtualThreadDemo {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Virtual Thread Demo ===");
        System.out.println("Running on: " + Runtime.version());

        // Approach 1: Thread.ofVirtual() - create a virtual thread
        System.out.println("\n--- Single Virtual Thread ---");
        Thread virtualT1 = Thread.ofVirtual()
                .name("worker-1")
                .start(() -> {
                    System.out.println("Hello from " + Thread.currentThread() + " (isVirtual? " + Thread.currentThread().isVirtual() + ")");
                });
        virtualT1.join();

        // Approach 2: Thread.startVirtualThread(Runnable)
        System.out.println("\n--- startVirtualThread ---");
        Thread virtualT2 = Thread.startVirtualThread(() -> {
            System.out.println("Virtual thread running: " + Thread.currentThread().getName());
        });
        virtualT2.join();

        // Approach 3: ExecutorService with virtual threads
        System.out.println("\n--- ExecutorService with Virtual Threads ---");
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.range(0, 10).forEach(taskId -> {
                executor.submit(() -> {
                    // simulate some work
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    System.out.println("Task " + taskId + " done by " + Thread.currentThread().getName());
                });
            });
        } // auto-close waits for all tasks

        // Approach 4: Custom ThreadFactory for virtual threads
        System.out.println("\n--- Custom ThreadFactory ---");
        ThreadFactory vtFactory = Thread.ofVirtual()
                .name("custom-vt-", 0)
                .factory();

        Thread vt3 = vtFactory.newThread(() -> {
            System.out.println("Created via factory: " + Thread.currentThread().getName());
        });
        vt3.start();
        vt3.join();

        // Compare platform vs virtual thread creation
        System.out.println("\n--- Comparison ---");
        long start = System.nanoTime();
        int count = 10_000;

        // Virtual threads
        try (ExecutorService exec = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < count; i++) {
                int taskId = i;
                exec.submit(() -> {
                    // tiny task
                    int x = taskId * 2;
                });
            }
        }
        long virtualTime = System.nanoTime() - start;
        System.out.println("Created " + count + " virtual threads in " + (virtualTime / 1_000_000) + " ms");

        System.out.println("\n=== Virtual Thread Demo Complete ===");
    }
}
