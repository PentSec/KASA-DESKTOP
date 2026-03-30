package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: TransformedIterator.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class d1<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator<? extends F> f7801a;

    d1(Iterator<? extends F> backingIterator) {
        this.f7801a = (Iterator) com.google.common.base.l.r(backingIterator);
    }

    abstract T a(F from);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7801a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f7801a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f7801a.remove();
    }
}
