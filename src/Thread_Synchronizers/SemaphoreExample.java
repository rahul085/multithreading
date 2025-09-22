package Thread_Synchronizers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

class UserTask implements Runnable{
    private final int userNum;
    private final Semaphore downloadLimiter;

    UserTask(int userNum,Semaphore downloadLimiter){
        this.userNum=userNum;
        this.downloadLimiter=downloadLimiter;
    }

    @Override
    public void run(){
        try{
            System.out.println("User "+userNum+" is waiting to download......");
            downloadLimiter.acquire();
            System.out.println("User "+userNum+" has started downloading.");
            TimeUnit.SECONDS.sleep(3);// download time
        } catch(InterruptedException e){
            Thread.currentThread().interrupt();
        } finally{
            System.out.println("User "+userNum+" has finished downloading.");
            downloadLimiter.release();
        }
    }
}


public class SemaphoreExample {
    public static void main(String[] args) throws InterruptedException {
        int maxConcurrentDownloads=2;
        int totalUsers=3;
        Semaphore downloadLimiter=new Semaphore(maxConcurrentDownloads);
        List<Thread> threads= new ArrayList<>();

        System.out.println("Starting "+totalUsers +" download tasks...");

        for(int i=1;i<=totalUsers;i++){
            UserTask task=new UserTask(i,downloadLimiter);
            Thread thread=new Thread(task);
            threads.add(thread);
            thread.start();
        }

        for(Thread thread: threads){
            thread.join();
        }
        System.out.println("\nAll download tasks have been completed");


    }
}
