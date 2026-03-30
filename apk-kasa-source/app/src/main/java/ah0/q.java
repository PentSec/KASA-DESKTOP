package ah0;

import java.util.Iterator;
import zg0.d0;

/* JADX INFO: compiled from: TransformIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public class q<I, O> implements Iterator<O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<? extends I> f474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d0<? super I, ? extends O> f475b;

    public q(Iterator<? extends I> it, d0<? super I, ? extends O> d0Var) {
        this.f474a = it;
        this.f475b = d0Var;
    }

    protected O a(I i11) {
        return this.f475b.transform(i11);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f474a.hasNext();
    }

    @Override // java.util.Iterator
    public O next() {
        return a(this.f474a.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f474a.remove();
    }
}
