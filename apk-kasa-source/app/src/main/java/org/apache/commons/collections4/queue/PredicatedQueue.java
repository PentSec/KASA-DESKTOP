package org.apache.commons.collections4.queue;

import java.util.Queue;
import org.apache.commons.collections4.collection.PredicatedCollection;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedQueue<E> extends PredicatedCollection<E> implements Queue<E> {
    private static final long serialVersionUID = 2307609000539943581L;

    protected PredicatedQueue(Queue<E> queue, x<? super E> xVar) {
        super(queue, xVar);
    }

    public static <E> PredicatedQueue<E> predicatedQueue(Queue<E> queue, x<? super E> xVar) {
        return new PredicatedQueue<>(queue, xVar);
    }

    @Override // java.util.Queue
    public E element() {
        return decorated().element();
    }

    @Override // java.util.Queue
    public boolean offer(E e11) {
        validate(e11);
        return decorated().offer(e11);
    }

    @Override // java.util.Queue
    public E peek() {
        return decorated().peek();
    }

    @Override // java.util.Queue
    public E poll() {
        return decorated().poll();
    }

    @Override // java.util.Queue
    public E remove() {
        return decorated().remove();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public Queue<E> decorated() {
        return (Queue) super.decorated();
    }
}
