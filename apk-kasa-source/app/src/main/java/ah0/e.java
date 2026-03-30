package ah0;

import java.util.Iterator;

/* JADX INFO: compiled from: AbstractUntypedIteratorDecorator.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e<I, O> implements Iterator<O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<I> f444a;

    protected e(Iterator<I> it) {
        if (it == null) {
            throw new NullPointerException("Iterator must not be null");
        }
        this.f444a = it;
    }

    protected Iterator<I> a() {
        return this.f444a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f444a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f444a.remove();
    }
}
