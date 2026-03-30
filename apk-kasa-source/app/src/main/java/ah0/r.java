package ah0;

import java.util.Iterator;
import zg0.g0;

/* JADX INFO: compiled from: UnmodifiableIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public final class r<E> implements Iterator<E>, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends E> f476a;

    private r(Iterator<? extends E> it) {
        this.f476a = it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> Iterator<E> a(Iterator<? extends E> it) {
        if (it != 0) {
            return it instanceof g0 ? it : new r(it);
        }
        throw new NullPointerException("Iterator must not be null");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f476a.hasNext();
    }

    @Override // java.util.Iterator
    public E next() {
        return this.f476a.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() is not supported");
    }
}
