package org.apache.commons.collections4.set;

import java.util.Iterator;
import java.util.NavigableSet;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedNavigableSet<E> extends TransformedSortedSet<E> implements NavigableSet<E> {
    private static final long serialVersionUID = 20150528;

    protected TransformedNavigableSet(NavigableSet<E> navigableSet, d0<? super E, ? extends E> d0Var) {
        super(navigableSet, d0Var);
    }

    public static <E> TransformedNavigableSet<E> transformedNavigableSet(NavigableSet<E> navigableSet, d0<? super E, ? extends E> d0Var) {
        TransformedNavigableSet<E> transformedNavigableSet = new TransformedNavigableSet<>(navigableSet, d0Var);
        if (navigableSet.size() > 0) {
            Object[] array = navigableSet.toArray();
            navigableSet.clear();
            for (Object obj : array) {
                transformedNavigableSet.decorated().add(d0Var.transform(obj));
            }
        }
        return transformedNavigableSet;
    }

    public static <E> TransformedNavigableSet<E> transformingNavigableSet(NavigableSet<E> navigableSet, d0<? super E, ? extends E> d0Var) {
        return new TransformedNavigableSet<>(navigableSet, d0Var);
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
        return transformingNavigableSet(decorated().descendingSet(), this.transformer);
    }

    @Override // java.util.NavigableSet
    public E floor(E e11) {
        return decorated().floor(e11);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> headSet(E e11, boolean z11) {
        return transformingNavigableSet(decorated().headSet(e11, z11), this.transformer);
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
        return transformingNavigableSet(decorated().subSet(e11, z11, e12, z12), this.transformer);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> tailSet(E e11, boolean z11) {
        return transformingNavigableSet(decorated().tailSet(e11, z11), this.transformer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public NavigableSet<E> decorated() {
        return (NavigableSet) super.decorated();
    }
}
