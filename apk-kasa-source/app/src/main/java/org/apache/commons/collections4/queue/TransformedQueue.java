package org.apache.commons.collections4.queue;

import java.util.Queue;
import org.apache.commons.collections4.collection.TransformedCollection;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedQueue<E> extends TransformedCollection<E> implements Queue<E> {
    private static final long serialVersionUID = -7901091318986132033L;

    protected TransformedQueue(Queue<E> queue, d0<? super E, ? extends E> d0Var) {
        super(queue, d0Var);
    }

    public static <E> TransformedQueue<E> transformedQueue(Queue<E> queue, d0<? super E, ? extends E> d0Var) {
        TransformedQueue<E> transformedQueue = new TransformedQueue<>(queue, d0Var);
        if (queue.size() > 0) {
            Object[] array = queue.toArray();
            queue.clear();
            for (Object obj : array) {
                transformedQueue.decorated().add(d0Var.transform(obj));
            }
        }
        return transformedQueue;
    }

    public static <E> TransformedQueue<E> transformingQueue(Queue<E> queue, d0<? super E, ? extends E> d0Var) {
        return new TransformedQueue<>(queue, d0Var);
    }

    @Override // java.util.Queue
    public E element() {
        return getQueue().element();
    }

    protected Queue<E> getQueue() {
        return (Queue) decorated();
    }

    @Override // java.util.Queue
    public boolean offer(E e11) {
        return getQueue().offer(transform(e11));
    }

    @Override // java.util.Queue
    public E peek() {
        return getQueue().peek();
    }

    @Override // java.util.Queue
    public E poll() {
        return getQueue().poll();
    }

    @Override // java.util.Queue
    public E remove() {
        return getQueue().remove();
    }
}
