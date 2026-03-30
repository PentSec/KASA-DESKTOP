package ah0;

import java.util.Iterator;

/* JADX INFO: compiled from: AbstractIteratorDecorator.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class c<E> extends e<E, E> {
    protected c(Iterator<E> it) {
        super(it);
    }

    @Override // java.util.Iterator
    public E next() {
        return a().next();
    }
}
