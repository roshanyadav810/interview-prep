package threadpool;

import java.util.concurrent.BlockingQueue;

public class Worker implements Runnable{
    private final BlockingQueue<Runnable> queue;

    public Worker(BlockingQueue<Runnable> queue){
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                java.lang.Runnable runnable = queue.take();
                runnable.run();

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
