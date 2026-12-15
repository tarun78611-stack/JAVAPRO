package com.studenttracker.concurrency;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Producer-Consumer shared bounded buffer demonstrating CE3 Concurrency concepts:
 * 1. Synchronized methods and critical sections
 * 2. Intrinsic locks and monitor synchronization
 * 3. Inter-thread communication using wait(), notify(), and notifyAll()
 * 4. Guarded blocks (while loop condition check) to avoid spurious wakeups
 * 5. Volatile keyword for memory visibility
 */
public class ProducerConsumerBuffer<T> {

    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;
    private volatile boolean productionFinished = false;

    public ProducerConsumerBuffer(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Producer puts an item into the buffer.
     * Blocks if buffer is full using wait().
     */
    public synchronized void produce(T item) throws InterruptedException {
        while (queue.size() >= capacity) {
            // Guarded block: wait until consumer creates space
            wait();
        }
        queue.add(item);
        // Notify any waiting consumers
        notifyAll();
    }

    /**
     * Consumer retrieves an item from the buffer.
     * Blocks if buffer is empty using wait().
     */
    public synchronized T consume() throws InterruptedException {
        while (queue.isEmpty()) {
            if (productionFinished) {
                return null; // Signals end of stream
            }
            wait();
        }
        T item = queue.poll();
        // Notify waiting producers
        notifyAll();
        return item;
    }

    public synchronized void finishProduction() {
        this.productionFinished = true;
        notifyAll();
    }

    public synchronized boolean isDone() {
        return productionFinished && queue.isEmpty();
    }

    public synchronized int size() {
        return queue.size();
    }
}
