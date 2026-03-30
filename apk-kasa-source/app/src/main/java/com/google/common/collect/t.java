package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: ForwardingIterator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t<T> extends x implements Iterator<T> {
    protected t() {
    }

    protected abstract Iterator<T> a();

    @Override // java.util.Iterator
    public boolean hasNext() {
        return a().hasNext();
    }

    public T next() {
        return a().next();
    }
}
