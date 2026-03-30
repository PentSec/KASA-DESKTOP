package org.apache.commons.collections4.bag;

import java.util.Comparator;
import zg0.b0;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedSortedBag<E> extends PredicatedBag<E> implements b0<E> {
    private static final long serialVersionUID = 3448581314086406616L;

    protected PredicatedSortedBag(b0<E> b0Var, x<? super E> xVar) {
        super(b0Var, xVar);
    }

    public static <E> PredicatedSortedBag<E> predicatedSortedBag(b0<E> b0Var, x<? super E> xVar) {
        return new PredicatedSortedBag<>(b0Var, xVar);
    }

    @Override // zg0.b0
    public Comparator<? super E> comparator() {
        return decorated().comparator();
    }

    @Override // zg0.b0
    public E first() {
        return decorated().first();
    }

    @Override // zg0.b0
    public E last() {
        return decorated().last();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.bag.PredicatedBag, org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public b0<E> decorated() {
        return (b0) super.decorated();
    }
}
