package ThreadPools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPoolExample {
    public static void main(String[] args) {
        ExecutorService cachedThreadPool= Executors.newCachedThreadPool();
        System.out.println("Submitting tasks to the cached thread pool");
        for(int i=1;i<=10;i++){
            int taskNumber=i;
            cachedThreadPool.execute(()->{
                System.out.println("Executing "+taskNumber+" with thread "+Thread.currentThread().getName());
                try{
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        cachedThreadPool.shutdown();
    }
}
