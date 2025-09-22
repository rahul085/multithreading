package Thread_Synchronizers;

import java.util.concurrent.CountDownLatch;

class Service implements Runnable{
    private final String name;
    private final CountDownLatch latch;
    Service (String name, CountDownLatch latch){
        this.name=name;
        this.latch=latch;
    }
    @Override
    public void run(){
        System.out.println(name+" is initializing...");
        try{
            Thread.sleep(2000);
        }catch (InterruptedException ex){


        }
        System.out.println(name+" has started.");
        latch.countDown();
    }
}




public class LatchExample {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch startUpLatch=new CountDownLatch(2);
        Service s1=new Service("Database",startUpLatch);
        Service s2=new Service("Networking",startUpLatch);


        Thread t1=new Thread(s1);
        Thread t2=new Thread(s2);


        t1.start();
        t2.start();


        System.out.println("Main thread is waiting for services to start...");
        startUpLatch.await();

        System.out.println("All Services are up! Application is running.");

    }
}
