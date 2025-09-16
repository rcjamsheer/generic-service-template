package com.retailcloud.service.generic.config.module;

import java.util.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class ArrayDequeBlockingQueue<E> extends AbstractQueue<E> implements BlockingQueue<E> {
    private final Queue<E> queue;

    public ArrayDequeBlockingQueue(int capacity) {
        this.queue = new ArrayDeque<>(capacity);
    }

    @Override
    public boolean offer(E e) {
        return queue.offer(e);
    }

    @Override
    public E poll() {
        return queue.poll();
    }

    @Override
    public E peek() {
        return queue.peek();
    }

    @Override
    public Iterator<E> iterator() {
        return queue.iterator();
    }

    @Override
    public int size() {
        return queue.size();
    }

    @Override
    public void put(E e) throws InterruptedException {
        synchronized (queue) {
            queue.add(e);
            queue.notify();
        }
    }

    @Override
    public boolean offer(E e, long timeout, TimeUnit unit) throws InterruptedException {
        return offer(e);
    }

    @Override
    public E take() throws InterruptedException {
        synchronized (queue) {
            while (queue.isEmpty()) {
                queue.wait();
            }
            return queue.poll();
        }
    }

    @Override
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        synchronized (queue) {
            if (queue.isEmpty()) {
                unit.timedWait(queue, timeout);
            }
            return queue.poll();
        }
    }

    @Override
    public int remainingCapacity() {
        return Integer.MAX_VALUE;
    }

    @Override
    public int drainTo(Collection<? super E> c) {
        int count = 0;
        synchronized (queue) {
            while (!queue.isEmpty()) {
                c.add(queue.poll());
                count++;
            }
        }
        return count;
    }

    @Override
    public int drainTo(Collection<? super E> c, int maxElements) {
        int count = 0;
        synchronized (queue) {
            while (!queue.isEmpty() && count < maxElements) {
                c.add(queue.poll());
                count++;
            }
        }
        return count;
    }
}