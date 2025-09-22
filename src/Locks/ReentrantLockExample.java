package Locks;


import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class SafeCounter{
    private int count=0;
    private final Lock lock=new ReentrantLock();


    public void increment(){
        lock.lock(); // acquires the lock. If another thread holds it, this thread will block and wait.
        try{
            count++;
        } finally {
            lock.unlock(); // releases the lock
        }
    }


    public boolean tryIncrement(){
        // tryLock attempts to acquire the lock immediately.It does not wait if the lock is being held by other thread
        // it simply returns true if it acquires the lock and if it doesn't then it will return false. It won't wait like
        // lock() method.
        if(lock.tryLock()){
            try{
                count++;
                return true;
            }finally {
                lock.unlock();
            }
        }
        return false;
    }


    public int getCount(){
        return count;
    }
}

public class ReentrantLockExample {
    public static void main(String[] args) throws InterruptedException {
        SafeCounter safeCounter=new SafeCounter();


         Runnable task1=()->{
             for(int i=0;i<100000;i++){
                 safeCounter.increment();
             }
         };

         Runnable task2=()->{
             for(int i=0;i<100000;i++){
                 safeCounter.tryIncrement();
             }
         };

         Thread t1=new Thread(task1);
         Thread t2=new Thread(task2);


         t1.start();
         t2.start();


         t1.join();
         t2.join();

        System.out.println("Final count: "+safeCounter.getCount());


    }
}
