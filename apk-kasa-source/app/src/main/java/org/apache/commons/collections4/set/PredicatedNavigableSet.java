package org.apache.commons.collections4.set;

import java.util.Iterator;
import java.util.NavigableSet;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedNavigableSet<E> extends PredicatedSortedSet<E> implements NavigableSet<E> {
    private static final long serialVersionUID = 20150528;

    protected PredicatedNavigableSet(NavigableSet<E> navigableSet, x<? super E> xVar) {
        super(navigableSet, xVar);
    }

    public static <E> PredicatedNavigableSet<E> predicatedNavigableSet(NavigableSet<E> navigableSet, x<? super E> xVar) {
        return new PredicatedNavigableSet<>(navigableSet, xVar);
    }

    @Override // java.util.NavigableSet
    public E ceiling(E e11) {
        return decorated().ceiling(e11);
    }

    @Override // java.util.NavigableSet
    public Iterator<E> descendingIterator() {
        return decorated().descendingIterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> descendingSet() {
        return predicatedNavigableSet(decorated().descendingSet(), this.predicate);
    }

    @Override // java.util.NavigableSet
    public E floor(E e11) {
        return decorated().floor(e11);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> headSet(E e11, boolean z11) {
        return predicatedNavigableSet(decorated().headSet(e11, z11), this.predicate);
    }

    @Override // java.util.NavigableSet
    public E higher(E e11) {
        return decorated().higher(e11);
    }

    @Override // java.util.NavigableSet
    public E lower(E e11) {
        return decorated().lower(e11);
    }

    @Override // java.util.NavigableSet
    public E pollFirst() {
        return decorated().pollFirst();
    }

    @Override // java.util.NavigableSet
    public E pollLast() {
        return decorated().pollLast();
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> subSet(E e11, boolean z11, E e12, boolean z12) {
        return predicatedNavigableSet(decorated().subSet(e11, z11, e12, z12), this.predicate);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> tailSet(E e11, boolean z11) {
        return predicatedNavigableSet(decorated().tailSet(e11, z11), this.predicate);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.set.PredicatedSortedSet, org.apache.commons.collections4.set.PredicatedSet, org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public NavigableSet<E> decorated() {
        return (NavigableSet) super.decorated();
    }
}
