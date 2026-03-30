package ah0;

import java.util.NoSuchElementException;
import zg0.y;

/* JADX INFO: compiled from: SingletonIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public class p<E> implements y<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f471b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f472c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private E f473d;

    public p(E e11, boolean z11) {
        this.f473d = e11;
        this.f470a = z11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f471b && !this.f472c;
    }

    @Override // java.util.Iterator
    public E next() {
        if (!this.f471b || this.f472c) {
            throw new NoSuchElementException();
        }
        this.f471b = false;
        return this.f473d;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f470a) {
            throw new UnsupportedOperationException();
        }
        if (this.f472c || this.f471b) {
            throw new IllegalStateException();
        }
        this.f473d = null;
        this.f472c = true;
    }
}
