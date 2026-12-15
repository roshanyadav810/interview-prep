package blockingqueue;

import java.util.Optional;

/*
* Implementation test of blocking queue using multiple producers and consumers
* */

public class Main {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new BlockingQueue<>(5);

        Thread producer = new Thread( ()->{
            for (int i = 1; i <= 3; i++){
                try {
                    queue.add(i);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread producer2 = new Thread( ()->{
            for (int i = 1; i <= 5; i++){
                try {
                    queue.add(i);
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });


        Thread producer3 = new Thread( ()->{
            for (int i = 1; i <= 7; i++){
                try {
                    queue.add(i);
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumer = new Thread( ()->{
            for (int i = 1; i <= 7; i++){
                try {
                    Optional<Integer> res = queue.remove();
                    System.out.println("take item : "+res.get());
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumer2 = new Thread( ()->{
            for (int i = 1; i <= 5; i++){
                try {
                    Optional<Integer> res = queue.remove();
                    System.out.println("consumer2 take item : "+res.get());
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumer3 = new Thread( ()->{
            for (int i = 1; i <= 3; i++){
                try {
                    Optional<Integer> res = queue.remove();
                    System.out.println(" consumer3 take item : "+res.get());
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        producer.start();
        producer2.start();
        producer3.start();
        consumer.start();
        consumer2.start();
        consumer3.start();
        producer.join();
        producer2.join();
        producer3.join();
        consumer.join();
        consumer2.join();
        consumer3.join();
    }
}