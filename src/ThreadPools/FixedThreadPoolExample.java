package ThreadPools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedThreadPoolExample {
    public static void main(String[] args) {
        ExecutorService fixedThreadPool=Executors.newFixedThreadPool(3);
        System.out.println("Submitting tasks to fixed thread pool");
        for(int i=1;i<=10;i++){
            int taskNumber=i;
            fixedThreadPool.execute(()->{
                System.out.println("Task "+taskNumber+" is getting executed by "+Thread.currentThread().getName());
                try{
                    Thread.sleep(2000);
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            });


        }
        fixedThreadPool.shutdown();
    }
}
