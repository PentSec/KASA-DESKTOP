package org.apache.commons.collections4.bag;

import java.util.Comparator;
import zg0.b0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractSortedBagDecorator<E> extends AbstractBagDecorator<E> implements b0<E> {
    private static final long serialVersionUID = -8223473624050467718L;

    protected AbstractSortedBagDecorator() {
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

    protected AbstractSortedBagDecorator(b0<E> b0Var) {
        super(b0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.bag.AbstractBagDecorator, org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public b0<E> decorated() {
        return (b0) super.decorated();
    }
}
