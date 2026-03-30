package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.j0;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: AbstractMultiset.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class d<E> extends AbstractCollection<E> implements j0<E> {
    private transient Set<E> elementSet;
    private transient Set<j0.a<E>> entrySet;

    /* JADX INFO: compiled from: AbstractMultiset.java */
    class a extends Multisets.c<E> {
        a() {
        }

        @Override // com.google.common.collect.Multisets.c
        j0<E> a() {
            return d.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return d.this.elementIterator();
        }
    }

    /* JADX INFO: compiled from: AbstractMultiset.java */
    class b extends Multisets.d<E> {
        b() {
        }

        @Override // com.google.common.collect.Multisets.d
        j0<E> a() {
            return d.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<j0.a<E>> iterator() {
            return d.this.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return d.this.distinctElements();
        }
    }

    d() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E element) {
        add(element, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> elementsToAdd) {
        return Multisets.c(this, elementsToAdd);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract void clear();

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public boolean contains(Object element) {
        return count(element) > 0;
    }

    Set<E> createElementSet() {
        return new a();
    }

    Set<j0.a<E>> createEntrySet() {
        return new b();
    }

    abstract int distinctElements();

    abstract Iterator<E> elementIterator();

    public Set<E> elementSet() {
        Set<E> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<E> setCreateElementSet = createElementSet();
        this.elementSet = setCreateElementSet;
        return setCreateElementSet;
    }

    abstract Iterator<j0.a<E>> entryIterator();

    public Set<j0.a<E>> entrySet() {
        Set<j0.a<E>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<j0.a<E>> setCreateEntrySet = createEntrySet();
        this.entrySet = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection, com.google.common.collect.j0
    public final boolean equals(Object object) {
        return Multisets.f(this, object);
    }

    @Override // java.util.Collection, com.google.common.collect.j0
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public final boolean remove(Object element) {
        return remove(element, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> elementsToRemove) {
        return Multisets.j(this, elementsToRemove);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> elementsToRetain) {
        return Multisets.k(this, elementsToRetain);
    }

    public int setCount(E element, int count) {
        return Multisets.l(this, element, count);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    public int add(E element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    public int remove(Object element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    public boolean setCount(E element, int oldCount, int newCount) {
        return Multisets.m(this, element, oldCount, newCount);
    }
}
