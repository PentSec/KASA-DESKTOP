package org.apache.commons.collections4.multiset;

import java.util.Set;
import org.apache.commons.collections4.collection.PredicatedCollection;
import zg0.r;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedMultiSet<E> extends PredicatedCollection<E> implements r<E> {
    private static final long serialVersionUID = 20150629;

    protected PredicatedMultiSet(r<E> rVar, x<? super E> xVar) {
        super(rVar, xVar);
    }

    public static <E> PredicatedMultiSet<E> predicatedMultiSet(r<E> rVar, x<? super E> xVar) {
        return new PredicatedMultiSet<>(rVar, xVar);
    }

    @Override // zg0.r
    public int add(E e11, int i11) {
        validate(e11);
        return decorated().add(e11, i11);
    }

    @Override // zg0.r
    public Set<r.a<E>> entrySet() {
        return decorated().entrySet();
    }

    @Override // java.util.Collection, zg0.r
    public boolean equals(Object obj) {
        return obj == this || decorated().equals(obj);
    }

    @Override // zg0.r
    public int getCount(Object obj) {
        return decorated().getCount(obj);
    }

    @Override // java.util.Collection, zg0.r
    public int hashCode() {
        return decorated().hashCode();
    }

    @Override // zg0.r
    public int remove(Object obj, int i11) {
        return decorated().remove(obj, i11);
    }

    @Override // zg0.r
    public int setCount(E e11, int i11) {
        validate(e11);
        return decorated().setCount(e11, i11);
    }

    @Override // zg0.r
    public Set<E> uniqueSet() {
        return decorated().uniqueSet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public r<E> decorated() {
        return (r) super.decorated();
    }
}
