package org.apache.commons.collections4.bag;

import java.util.Set;
import org.apache.commons.collections4.collection.PredicatedCollection;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedBag<E> extends PredicatedCollection<E> implements zg0.a<E> {
    private static final long serialVersionUID = -2575833140344736876L;

    protected PredicatedBag(zg0.a<E> aVar, x<? super E> xVar) {
        super(aVar, xVar);
    }

    public static <E> PredicatedBag<E> predicatedBag(zg0.a<E> aVar, x<? super E> xVar) {
        return new PredicatedBag<>(aVar, xVar);
    }

    @Override // zg0.a
    public boolean add(E e11, int i11) {
        validate(e11);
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public zg0.a<E> decorated() {
        return (zg0.a) super.decorated();
    }
}
