package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractSequentialIterator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g<T> extends g1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f7812a;

    protected g(T firstOrNull) {
        this.f7812a = firstOrNull;
    }

    protected abstract T a(T previous);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7812a != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t11 = this.f7812a;
        if (t11 == null) {
            throw new NoSuchElementException();
        }
        this.f7812a = a(t11);
        return t11;
    }
}
