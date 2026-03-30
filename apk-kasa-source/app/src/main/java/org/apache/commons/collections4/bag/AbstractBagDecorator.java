package org.apache.commons.collections4.bag;

import java.util.Set;
import org.apache.commons.collections4.collection.AbstractCollectionDecorator;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractBagDecorator<E> extends AbstractCollectionDecorator<E> implements zg0.a<E> {
    private static final long serialVersionUID = -3768146017343785417L;

    protected AbstractBagDecorator() {
    }

    @Override // zg0.a
    public boolean add(E e11, int i11) {
        return decorated().add(e11, i11);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return obj == this || decorated().equals(obj);
    }

    @Override // zg0.a
    public int getCount(Object obj) {
        return decorated().getCount(obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return decorated().hashCode();
    }

    @Override // zg0.a
    public boolean remove(Object obj, int i11) {
        return decorated().remove(obj, i11);
    }

    @Override // zg0.a
    public Set<E> uniqueSet() {
        return decorated().uniqueSet();
    }

    protected AbstractBagDecorator(zg0.a<E> aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public zg0.a<E> decorated() {
        return (zg0.a) super.decorated();
    }
}
