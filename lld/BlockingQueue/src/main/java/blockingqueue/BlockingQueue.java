package blockingqueue;

import java.util.ArrayDeque;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BlockingQueue<E> {
    private final Queue<E> queue;
    private final int capacity;
    private final Lock lock = new ReentrantLock();
    private Condition waitIfNoSpaceAvailable = lock.newCondition(); // producer condition
    private Condition waitUntilItemAvailable = lock.newCondition(); // consumer condition
    private final int LOCK_WAIT_TIME = 5000; // 5000 milli seconds

    public BlockingQueue(int size){
        this.queue = new ArrayDeque<>(size);
        this.capacity = size;
    }

    void add(E element) throws InterruptedException {

        try{
            lock.tryLock(LOCK_WAIT_TIME, TimeUnit.MILLISECONDS);
            while (queue.size() == capacity){
                waitIfNoSpaceAvailable.await();
            }
            queue.add(element);
            System.out.println("Item added : "+ element);
            waitUntilItemAvailable.signal();
        }
        finally {
            lock.unlock();
        }

    }

    Optional<E> remove() throws InterruptedException {

        Optional<E> element = Optional.empty();
        try{
            lock.tryLock(LOCK_WAIT_TIME, TimeUnit.MILLISECONDS);
            while(queue.size() == 0){
                waitUntilItemAvailable.await();
            }
            element = Optional.of(queue.remove());
            waitIfNoSpaceAvailable.signal();
        }finally {
            lock.unlock();
        }

        return element;
    }
}
