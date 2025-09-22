package Thread_Synchronizers;

import java.util.concurrent.CyclicBarrier;

class Player implements Runnable{
    private final String name;
    private final CyclicBarrier barrier;

    Player(String name,CyclicBarrier barrier){
        this.name=name;
        this.barrier=barrier;
    }
    @Override
    public void run(){

        System.out.println(name+" is loading the map");
        try {
            Thread.sleep(2000);
            System.out.println(name + " is at the barrier waiting...");
            barrier.await();
            System.out.println(name + " is in the game");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}




public class BarrierExample {
    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(3, () -> {
            System.out.println("All players have reached the barrier! Starting game.....\n");
        });

        Player player1=new Player("Rahul",barrier);
        Player player2=new Player("Indra",barrier);
        Player player3=new Player("Shashi",barrier);


        Thread thread1 =new Thread(player1);
        Thread thread2=new Thread(player2);
        Thread thread3=new Thread(player3);


        thread1.start();
        thread2.start();
        thread3.start();
    }
}
