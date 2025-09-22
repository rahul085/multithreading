package ExecutorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static long factorial(int n){
        try{
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        long result=1;
        for(int i=1;i<=n;i++){
            result*=i;
        }
        return result;
    }
    public static void main(String[] args) {
        long startTime=System.currentTimeMillis();
        ExecutorService executorService= Executors.newFixedThreadPool(10);
        for(int i=1;i<=10;i++){
            int task=i;
            executorService.execute(()->{
                long result=factorial(task);
                System.out.println(result);
            });

        }

        try{
            executorService.awaitTermination(10, TimeUnit.SECONDS);
        }catch (InterruptedException ex){
            Thread.currentThread().interrupt();
        }

        executorService.shutdown();
        System.out.println("Time taken: "+(System.currentTimeMillis()-startTime));

    }


}
