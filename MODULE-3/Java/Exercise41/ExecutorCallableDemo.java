package Exercise41;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ExecutorCallableDemo {

    public static void main(String[] args) {
        System.out.println("=== ExecutorService with Callable Demo ===");

        // create a thread pool with 3 fixed threads
        ExecutorService threadPool = Executors.newFixedThreadPool(3);

        // collection to hold our Future objects
        List<Future<Integer>> resultFutures = new ArrayList<>();

        // submit multiple Callable tasks
        for (int i = 1; i <= 6; i++) {
            int taskNumber = i;
            Callable<Integer> calculationTask = () -> {
                String threadName = Thread.currentThread().getName();
                System.out.println("Task " + taskNumber + " started on " + threadName);

                // simulate computation (e.g., compute factorial)
                int result = 1;
                for (int j = 1; j <= taskNumber; j++) {
                    result *= j;
                    Thread.sleep(200); // pretend this is heavy work
                }

                System.out.println("Task " + taskNumber + " finished on " + threadName + " => " + result);
                return result;
            };

            // submit returns a Future that will hold the result later
            Future<Integer> future = threadPool.submit(calculationTask);
            resultFutures.add(future);
        }

        System.out.println("\nAll tasks submitted. Waiting for results...\n");

        // collect results from futures (blocking)
        int grandTotal = 0;
        for (int i = 0; i < resultFutures.size(); i++) {
            try {
                // get() blocks until the result is available
                Integer taskResult = resultFutures.get(i).get();
                System.out.println("Collected result from task " + (i + 1) + ": " + taskResult);
                grandTotal += taskResult;
            } catch (InterruptedException | ExecutionException ex) {
                System.err.println("Task " + (i + 1) + " failed: " + ex.getMessage());
            }
        }

        System.out.println("\n=== Grand Total of all factorials: " + grandTotal + " ===");

        // shutdown the executor (will not accept new tasks)
        threadPool.shutdown();

        try {
            // wait for existing tasks to terminate
            if (!threadPool.awaitTermination(5, TimeUnit.SECONDS)) {
                threadPool.shutdownNow();
            }
        } catch (InterruptedException ex) {
            threadPool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("Executor shutdown complete.");
    }
}
