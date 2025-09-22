package ThreadPools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPoolExample {
    public static void main(String[] args) {
        ScheduledExecutorService scheduledPool= Executors.newScheduledThreadPool(2);
        System.out.println("Submitting tasks to scheduled thread pool....");

        for (int i = 1; i <= 2; i++) {
            int taskID = i;

            Runnable task = () -> {
                System.out.println("Task " + taskID + " starting with thread " + Thread.currentThread().getName());
                try {
                    // Simulate some work
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("--> Task " + taskID + " finished.");
            };

            // Schedule this individual task to run after a 3-second delay
            scheduledPool.schedule(task, 3, TimeUnit.SECONDS);
        }

        // Proper shutdown sequence
        scheduledPool.shutdown();
        try {
            if (!scheduledPool.awaitTermination(10, TimeUnit.SECONDS)) {
                System.err.println("Tasks did not complete in 10 seconds!");
                scheduledPool.shutdownNow();
            }
        } catch (InterruptedException ex) {
            scheduledPool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("All tasks completed!!!");

    }
}
