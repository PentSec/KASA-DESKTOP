package ah0;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: IteratorChain.java */
/* JADX INFO: loaded from: classes8.dex */
public class l<E> implements Iterator<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<Iterator<? extends E>> f456a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Iterator<? extends E> f457b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator<? extends E> f458c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f459d = false;

    private void b() {
        if (this.f459d) {
            throw new UnsupportedOperationException("IteratorChain cannot be changed after the first use of a method from the Iterator interface");
        }
    }

    private void c() {
        if (this.f459d) {
            return;
        }
        this.f459d = true;
    }

    public void a(Iterator<? extends E> it) {
        b();
        if (it == null) {
            throw new NullPointerException("Iterator must not be null");
        }
        this.f456a.add(it);
    }

    protected void d() {
        if (this.f457b == null) {
            if (this.f456a.isEmpty()) {
                this.f457b = f.a();
            } else {
                this.f457b = this.f456a.remove();
            }
            this.f458c = this.f457b;
        }
        while (!this.f457b.hasNext() && !this.f456a.isEmpty()) {
            this.f457b = this.f456a.remove();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        c();
        d();
        Iterator<? extends E> it = this.f457b;
        this.f458c = it;
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public E next() {
        c();
        d();
        Iterator<? extends E> it = this.f457b;
        this.f458c = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        c();
        if (this.f457b == null) {
            d();
        }
        this.f458c.remove();
    }
}
