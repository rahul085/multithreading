package ThreadPools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExecutorExample {
    public static void main(String[] args) {
        ExecutorService singleThreadExecutor= Executors.newSingleThreadExecutor();
        System.out.println("Submitting tasks to the single thread executor.....");
        for(int i=1;i<=10;i++){
            int taskNumber=i;
            singleThreadExecutor.execute(()->{
                System.out.println("Executing "+taskNumber+" with thread: "+Thread.currentThread().getName());
                try{
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        singleThreadExecutor.shutdown();
    }
}
