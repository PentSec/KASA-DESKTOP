package org.apache.commons.collections4.set;

import java.util.Comparator;
import java.util.SortedSet;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedSortedSet<E> extends PredicatedSet<E> implements SortedSet<E> {
    private static final long serialVersionUID = -9110948148132275052L;

    protected PredicatedSortedSet(SortedSet<E> sortedSet, x<? super E> xVar) {
        super(sortedSet, xVar);
    }

    public static <E> PredicatedSortedSet<E> predicatedSortedSet(SortedSet<E> sortedSet, x<? super E> xVar) {
        return new PredicatedSortedSet<>(sortedSet, xVar);
    }

    @Override // java.util.SortedSet
    public Comparator<? super E> comparator() {
        return decorated().comparator();
    }

    @Override // java.util.SortedSet
    public E first() {
        return decorated().first();
    }

    @Override // java.util.SortedSet
    public SortedSet<E> headSet(E e11) {
        return new PredicatedSortedSet(decorated().headSet(e11), this.predicate);
    }

    @Override // java.util.SortedSet
    public E last() {
        return decorated().last();
    }

    @Override // java.util.SortedSet
    public SortedSet<E> subSet(E e11, E e12) {
        return new PredicatedSortedSet(decorated().subSet(e11, e12), this.predicate);
    }

    @Override // java.util.SortedSet
    public SortedSet<E> tailSet(E e11) {
        return new PredicatedSortedSet(decorated().tailSet(e11), this.predicate);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.set.PredicatedSet, org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public SortedSet<E> decorated() {
        return (SortedSet) super.decorated();
    }
}
