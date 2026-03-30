package org.apache.commons.collections4.set;

import java.util.Comparator;
import java.util.SortedSet;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedSortedSet<E> extends TransformedSet<E> implements SortedSet<E> {
    private static final long serialVersionUID = -1675486811351124386L;

    protected TransformedSortedSet(SortedSet<E> sortedSet, d0<? super E, ? extends E> d0Var) {
        super(sortedSet, d0Var);
    }

    public static <E> TransformedSortedSet<E> transformedSortedSet(SortedSet<E> sortedSet, d0<? super E, ? extends E> d0Var) {
        TransformedSortedSet<E> transformedSortedSet = new TransformedSortedSet<>(sortedSet, d0Var);
        if (sortedSet.size() > 0) {
            Object[] array = sortedSet.toArray();
            sortedSet.clear();
            for (Object obj : array) {
                transformedSortedSet.decorated().add(d0Var.transform(obj));
            }
        }
        return transformedSortedSet;
    }

    public static <E> TransformedSortedSet<E> transformingSortedSet(SortedSet<E> sortedSet, d0<? super E, ? extends E> d0Var) {
        return new TransformedSortedSet<>(sortedSet, d0Var);
    }

    @Override // java.util.SortedSet
    public Comparator<? super E> comparator() {
        return getSortedSet().comparator();
    }

    @Override // java.util.SortedSet
    public E first() {
        return getSortedSet().first();
    }

    protected SortedSet<E> getSortedSet() {
        return (SortedSet) decorated();
    }

    @Override // java.util.SortedSet
    public SortedSet<E> headSet(E e11) {
        return new TransformedSortedSet(getSortedSet().headSet(e11), this.transformer);
    }

    @Override // java.util.SortedSet
    public E last() {
        return getSortedSet().last();
    }

    @Override // java.util.SortedSet
    public SortedSet<E> subSet(E e11, E e12) {
        return new TransformedSortedSet(getSortedSet().subSet(e11, e12), this.transformer);
    }

    @Override // java.util.SortedSet
    public SortedSet<E> tailSet(E e11) {
        return new TransformedSortedSet(getSortedSet().tailSet(e11), this.transformer);
    }
}
