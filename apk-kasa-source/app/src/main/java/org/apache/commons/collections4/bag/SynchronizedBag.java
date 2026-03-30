package org.apache.commons.collections4.bag;

import java.util.Set;
import org.apache.commons.collections4.collection.SynchronizedCollection;

/* JADX INFO: loaded from: classes8.dex */
public class SynchronizedBag<E> extends SynchronizedCollection<E> implements zg0.a<E> {
    private static final long serialVersionUID = 8084674570753837109L;

    class SynchronizedBagSet extends SynchronizedCollection<E> implements Set<E> {
        private static final long serialVersionUID = 2990565892366827855L;

        SynchronizedBagSet(Set<E> set, Object obj) {
            super(set, obj);
        }
    }

    protected SynchronizedBag(zg0.a<E> aVar) {
        super(aVar);
    }

    public static <E> SynchronizedBag<E> synchronizedBag(zg0.a<E> aVar) {
        return new SynchronizedBag<>(aVar);
    }

    @Override // zg0.a
    public boolean add(E e11, int i11) {
        boolean zAdd;
        synchronized (this.lock) {
            zAdd = getBag().add(e11, i11);
        }
        return zAdd;
    }

    @Override // org.apache.commons.collections4.collection.SynchronizedCollection, java.util.Collection
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.lock) {
            zEquals = getBag().equals(obj);
        }
        return zEquals;
    }

    protected zg0.a<E> getBag() {
        return (zg0.a) decorated();
    }

    @Override // zg0.a
    public int getCount(Object obj) {
        int count;
        synchronized (this.lock) {
            count = getBag().getCount(obj);
        }
        return count;
    }

    @Override // org.apache.commons.collections4.collection.SynchronizedCollection, java.util.Collection
    public int hashCode() {
        int iHashCode;
        synchronized (this.lock) {
            iHashCode = getBag().hashCode();
        }
        return iHashCode;
    }

    @Override // zg0.a
    public boolean remove(Object obj, int i11) {
        boolean zRemove;
        synchronized (this.lock) {
            zRemove = getBag().remove(obj, i11);
        }
        return zRemove;
    }

    @Override // zg0.a
    public Set<E> uniqueSet() {
        SynchronizedBagSet synchronizedBagSet;
        synchronized (this.lock) {
            synchronizedBagSet = new SynchronizedBagSet(getBag().uniqueSet(), this.lock);
        }
        return synchronizedBagSet;
    }

    protected SynchronizedBag(zg0.a<E> aVar, Object obj) {
        super(aVar, obj);
    }
}
