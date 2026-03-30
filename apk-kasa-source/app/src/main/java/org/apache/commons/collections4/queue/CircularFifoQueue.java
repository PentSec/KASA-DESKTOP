package org.apache.commons.collections4.queue;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;
import zg0.c;

/* JADX INFO: loaded from: classes8.dex */
public class CircularFifoQueue<E> extends AbstractCollection<E> implements Queue<E>, c<E>, Serializable {
    private static final long serialVersionUID = -8423413834657610406L;
    private transient E[] elements;
    private transient int end;
    private transient boolean full;
    private final int maxElements;
    private transient int start;

    class a implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f84513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84514b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f84515c;

        a() {
            this.f84513a = CircularFifoQueue.this.start;
            this.f84515c = CircularFifoQueue.this.full;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84515c || this.f84513a != CircularFifoQueue.this.end;
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f84515c = false;
            int i11 = this.f84513a;
            this.f84514b = i11;
            this.f84513a = CircularFifoQueue.this.increment(i11);
            return (E) CircularFifoQueue.this.elements[this.f84514b];
        }

        @Override // java.util.Iterator
        public void remove() {
            int i11 = this.f84514b;
            if (i11 == -1) {
                throw new IllegalStateException();
            }
            if (i11 == CircularFifoQueue.this.start) {
                CircularFifoQueue.this.remove();
                this.f84514b = -1;
                return;
            }
            int iIncrement = this.f84514b + 1;
            if (CircularFifoQueue.this.start >= this.f84514b || iIncrement >= CircularFifoQueue.this.end) {
                while (iIncrement != CircularFifoQueue.this.end) {
                    if (iIncrement >= CircularFifoQueue.this.maxElements) {
                        CircularFifoQueue.this.elements[iIncrement - 1] = CircularFifoQueue.this.elements[0];
                        iIncrement = 0;
                    } else {
                        CircularFifoQueue.this.elements[CircularFifoQueue.this.decrement(iIncrement)] = CircularFifoQueue.this.elements[iIncrement];
                        iIncrement = CircularFifoQueue.this.increment(iIncrement);
                    }
                }
            } else {
                System.arraycopy(CircularFifoQueue.this.elements, iIncrement, CircularFifoQueue.this.elements, this.f84514b, CircularFifoQueue.this.end - iIncrement);
            }
            this.f84514b = -1;
            CircularFifoQueue circularFifoQueue = CircularFifoQueue.this;
            circularFifoQueue.end = circularFifoQueue.decrement(circularFifoQueue.end);
            CircularFifoQueue.this.elements[CircularFifoQueue.this.end] = null;
            CircularFifoQueue.this.full = false;
            this.f84513a = CircularFifoQueue.this.decrement(this.f84513a);
        }
    }

    public CircularFifoQueue() {
        this(32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int decrement(int i11) {
        int i12 = i11 - 1;
        return i12 < 0 ? this.maxElements - 1 : i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int increment(int i11) {
        int i12 = i11 + 1;
        if (i12 >= this.maxElements) {
            return 0;
        }
        return i12;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.elements = (E[]) new Object[this.maxElements];
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            ((E[]) this.elements)[i12] = objectInputStream.readObject();
        }
        this.start = 0;
        boolean z11 = i11 == this.maxElements;
        this.full = z11;
        if (z11) {
            this.end = 0;
        } else {
            this.end = i11;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e11) {
        if (e11 == null) {
            throw new NullPointerException("Attempted to add null object to queue");
        }
        if (isAtFullCapacity()) {
            remove();
        }
        E[] eArr = this.elements;
        int i11 = this.end;
        int i12 = i11 + 1;
        this.end = i12;
        eArr[i11] = e11;
        if (i12 >= this.maxElements) {
            this.end = 0;
        }
        if (this.end == this.start) {
            this.full = true;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.full = false;
        this.start = 0;
        this.end = 0;
        Arrays.fill(this.elements, (Object) null);
    }

    @Override // java.util.Queue
    public E element() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        return peek();
    }

    public E get(int i11) {
        int size = size();
        if (i11 < 0 || i11 >= size) {
            throw new NoSuchElementException(String.format("The specified index (%1$d) is outside the available range [0, %2$d)", Integer.valueOf(i11), Integer.valueOf(size)));
        }
        return this.elements[(this.start + i11) % this.maxElements];
    }

    public boolean isAtFullCapacity() {
        return size() == this.maxElements;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // zg0.c
    public boolean isFull() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new a();
    }

    @Override // zg0.c
    public int maxSize() {
        return this.maxElements;
    }

    @Override // java.util.Queue
    public boolean offer(E e11) {
        return add(e11);
    }

    @Override // java.util.Queue
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return this.elements[this.start];
    }

    @Override // java.util.Queue
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    @Override // java.util.Queue
    public E remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        E[] eArr = this.elements;
        int i11 = this.start;
        E e11 = eArr[i11];
        if (e11 != null) {
            int i12 = i11 + 1;
            this.start = i12;
            eArr[i11] = null;
            if (i12 >= this.maxElements) {
                this.start = 0;
            }
            this.full = false;
        }
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int i11 = this.end;
        int i12 = this.start;
        if (i11 < i12) {
            return (this.maxElements - i12) + i11;
        }
        if (i11 == i12) {
            return this.full ? this.maxElements : 0;
        }
        return i11 - i12;
    }

    public CircularFifoQueue(int i11) {
        this.start = 0;
        this.end = 0;
        this.full = false;
        if (i11 <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        E[] eArr = (E[]) new Object[i11];
        this.elements = eArr;
        this.maxElements = eArr.length;
    }

    public CircularFifoQueue(Collection<? extends E> collection) {
        this(collection.size());
        addAll(collection);
    }
}
