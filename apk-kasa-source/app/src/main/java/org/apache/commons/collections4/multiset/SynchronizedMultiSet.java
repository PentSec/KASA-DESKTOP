package org.apache.commons.collections4.multiset;

import java.util.Set;
import org.apache.commons.collections4.collection.SynchronizedCollection;
import zg0.r;

/* JADX INFO: loaded from: classes8.dex */
public class SynchronizedMultiSet<E> extends SynchronizedCollection<E> implements r<E> {
    private static final long serialVersionUID = 20150629;

    static class SynchronizedSet<T> extends SynchronizedCollection<T> implements Set<T> {
        private static final long serialVersionUID = 20150629;

        SynchronizedSet(Set<T> set, Object obj) {
            super(set, obj);
        }
    }

    protected SynchronizedMultiSet(r<E> rVar) {
        super(rVar);
    }

    public static <E> SynchronizedMultiSet<E> synchronizedMultiSet(r<E> rVar) {
        return new SynchronizedMultiSet<>(rVar);
    }

    @Override // zg0.r
    public int add(E e11, int i11) {
        int iAdd;
        synchronized (this.lock) {
            iAdd = decorated().add(e11, i11);
        }
        return iAdd;
    }

    @Override // zg0.r
    public Set<r.a<E>> entrySet() {
        SynchronizedSet synchronizedSet;
        synchronized (this.lock) {
            synchronizedSet = new SynchronizedSet(decorated().entrySet(), this.lock);
        }
        return synchronizedSet;
    }

    @Override // org.apache.commons.collections4.collection.SynchronizedCollection, java.util.Collection
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.lock) {
            zEquals = decorated().equals(obj);
        }
        return zEquals;
    }

    @Override // zg0.r
    public int getCount(Object obj) {
        int count;
        synchronized (this.lock) {
            count = decorated().getCount(obj);
        }
        return count;
    }

    @Override // org.apache.commons.collections4.collection.SynchronizedCollection, java.util.Collection
    public int hashCode() {
        int iHashCode;
        synchronized (this.lock) {
            iHashCode = decorated().hashCode();
        }
        return iHashCode;
    }

    @Override // zg0.r
    public int remove(Object obj, int i11) {
        int iRemove;
        synchronized (this.lock) {
            iRemove = decorated().remove(obj, i11);
        }
        return iRemove;
    }

    @Override // zg0.r
    public int setCount(E e11, int i11) {
        int count;
        synchronized (this.lock) {
            count = decorated().setCount(e11, i11);
        }
        return count;
    }

    @Override // zg0.r
    public Set<E> uniqueSet() {
        SynchronizedSet synchronizedSet;
        synchronized (this.lock) {
            synchronizedSet = new SynchronizedSet(decorated().uniqueSet(), this.lock);
        }
        return synchronizedSet;
    }

    protected SynchronizedMultiSet(r<E> rVar, Object obj) {
        super(rVar, obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.collection.SynchronizedCollection
    public r<E> decorated() {
        return (r) super.decorated();
    }
}
