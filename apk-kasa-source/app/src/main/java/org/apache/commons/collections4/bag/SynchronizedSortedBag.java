package org.apache.commons.collections4.bag;

import java.util.Comparator;
import zg0.b0;

/* JADX INFO: loaded from: classes8.dex */
public class SynchronizedSortedBag<E> extends SynchronizedBag<E> implements b0<E> {
    private static final long serialVersionUID = 722374056718497858L;

    protected SynchronizedSortedBag(b0<E> b0Var) {
        super(b0Var);
    }

    public static <E> SynchronizedSortedBag<E> synchronizedSortedBag(b0<E> b0Var) {
        return new SynchronizedSortedBag<>(b0Var);
    }

    @Override // zg0.b0
    public synchronized Comparator<? super E> comparator() {
        Comparator<? super E> comparator;
        synchronized (this.lock) {
            comparator = getSortedBag().comparator();
        }
        return comparator;
    }

    @Override // zg0.b0
    public synchronized E first() {
        E eFirst;
        synchronized (this.lock) {
            eFirst = getSortedBag().first();
        }
        return eFirst;
    }

    protected b0<E> getSortedBag() {
        return (b0) decorated();
    }

    @Override // zg0.b0
    public synchronized E last() {
        E eLast;
        synchronized (this.lock) {
            eLast = getSortedBag().last();
        }
        return eLast;
    }

    protected SynchronizedSortedBag(zg0.a<E> aVar, Object obj) {
        super(aVar, obj);
    }
}
