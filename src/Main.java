class PrivateLockCounter {
    private int count = 0;
    private final Object lock = new Object();

    public void increment() {
        // 1. A thread states its intention to acquire the lock
        System.out.println("Thread " + Thread.currentThread().getName() + " is TRYING to acquire lock.");

        synchronized (lock) {
            // 2. The thread confirms it has successfully acquired the lock
            System.out.println(">>> Thread " + Thread.currentThread().getName() + " has ACQUIRED the lock.");

            count += 1; // The critical section

            // 3. The thread is about to release the lock, showing the new count
            System.out.println("<<< Thread " + Thread.currentThread().getName() + " is RELEASING the lock. Count is now " + count);
        }
    }

    public int getCount() {
        return count;
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        PrivateLockCounter counter = new PrivateLockCounter();

        Runnable task = () -> {
            System.out.println("--- Task starting for " + Thread.currentThread().getName() + " ---");
            for (int i = 0; i < 100000; i++) {
                counter.increment();
            }
            System.out.println("--- Task finished for " + Thread.currentThread().getName() + " ---");
        };

        // Give the threads names to make the output clearer
        Thread thread1 = new Thread(task, "Thread-A");
        Thread thread2 = new Thread(task, "Thread-B");

        System.out.println("Starting threads...");
        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("\nBoth threads have finished.");
        System.out.println("Final Count (Expected: 200000): " + counter.getCount());
    }
}