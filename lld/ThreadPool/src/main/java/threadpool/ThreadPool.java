package threadpool;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ThreadPool {
    private final BlockingQueue<Runnable> queue;
    private final int corePoolsize;
    private final int maxPoolsize;
    private final int queueSize;
    private final List<Thread> workerPool;

    public ThreadPool( int corePoolsize, int maxPoolsize , int queueSize) {
        this.queue = new ArrayBlockingQueue<>(queueSize);
        this.corePoolsize = corePoolsize;
        this.maxPoolsize = maxPoolsize;
        this.queueSize = queueSize;
        this.workerPool = new ArrayList<>(corePoolsize);

        for(int i = 0; i < corePoolsize; i++){
            Thread worker = new Thread(new Worker(this.queue));
            workerPool.add(worker);
            worker.start();
        }

    }

    public void execute(Runnable runnable) throws InterruptedException {
        System.out.println("got new task");

        queue.put(runnable);
    }
}
