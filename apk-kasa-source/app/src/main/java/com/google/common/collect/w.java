package com.google.common.collect;

import com.google.common.collect.j0;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingMultiset.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w<E> extends r<E> implements j0<E> {
    protected w() {
    }

    protected abstract j0<E> a();

    @Override // com.google.common.collect.j0
    public int add(E element, int occurrences) {
        return a().add(element, occurrences);
    }

    @Override // com.google.common.collect.j0
    public int count(Object element) {
        return a().count(element);
    }

    public abstract Set<j0.a<E>> entrySet();

    @Override // java.util.Collection, com.google.common.collect.j0
    public boolean equals(Object object) {
        return object == this || a().equals(object);
    }

    @Override // java.util.Collection, com.google.common.collect.j0
    public int hashCode() {
        return a().hashCode();
    }

    @Override // com.google.common.collect.j0
    public int remove(Object element, int occurrences) {
        return a().remove(element, occurrences);
    }

    @Override // com.google.common.collect.j0
    public int setCount(E element, int count) {
        return a().setCount(element, count);
    }

    @Override // com.google.common.collect.r
    protected boolean standardAddAll(Collection<? extends E> elementsToAdd) {
        return Multisets.c(this, elementsToAdd);
    }

    @Override // com.google.common.collect.r
    protected void standardClear() {
        Iterators.d(entrySet().iterator());
    }

    @Override // com.google.common.collect.r
    protected boolean standardContains(Object object) {
        return count(object) > 0;
    }

    @Override // com.google.common.collect.r
    protected boolean standardRemove(Object element) {
        return remove(element, 1) > 0;
    }

    @Override // com.google.common.collect.r
    protected boolean standardRemoveAll(Collection<?> elementsToRemove) {
        return Multisets.j(this, elementsToRemove);
    }

    @Override // com.google.common.collect.r
    protected boolean standardRetainAll(Collection<?> elementsToRetain) {
        return Multisets.k(this, elementsToRetain);
    }

    @Override // com.google.common.collect.r
    protected String standardToString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.j0
    public boolean setCount(E element, int oldCount, int newCount) {
        return a().setCount(element, oldCount, newCount);
    }
}
