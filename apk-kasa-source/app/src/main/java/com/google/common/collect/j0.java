package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: Multiset.java */
/* JADX INFO: loaded from: classes2.dex */
public interface j0<E> extends Collection<E> {

    /* JADX INFO: compiled from: Multiset.java */
    public interface a<E> {
        int getCount();

        E getElement();

        String toString();
    }

    int add(E element, int occurrences);

    boolean contains(Object element);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> elements);

    int count(Object element);

    Set<E> elementSet();

    Set<a<E>> entrySet();

    boolean equals(Object object);

    int hashCode();

    int remove(Object element, int occurrences);

    boolean remove(Object element);

    int setCount(E element, int count);

    boolean setCount(E element, int oldCount, int newCount);

    int size();
}
