package org.apache.commons.collections4.bag;

import java.util.Set;
import org.apache.commons.collections4.collection.TransformedCollection;
import org.apache.commons.collections4.set.TransformedSet;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedBag<E> extends TransformedCollection<E> implements zg0.a<E> {
    private static final long serialVersionUID = 5421170911299074185L;

    protected TransformedBag(zg0.a<E> aVar, d0<? super E, ? extends E> d0Var) {
        super(aVar, d0Var);
    }

    public static <E> zg0.a<E> transformedBag(zg0.a<E> aVar, d0<? super E, ? extends E> d0Var) {
        TransformedBag transformedBag = new TransformedBag(aVar, d0Var);
        if (aVar.size() > 0) {
            Object[] array = aVar.toArray();
            aVar.clear();
            for (Object obj : array) {
                transformedBag.decorated().add(d0Var.transform(obj));
            }
        }
        return transformedBag;
    }

    public static <E> zg0.a<E> transformingBag(zg0.a<E> aVar, d0<? super E, ? extends E> d0Var) {
        return new TransformedBag(aVar, d0Var);
    }

    @Override // zg0.a
    public boolean add(E e11, int i11) {
        return getBag().add(transform(e11), i11);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return obj == this || decorated().equals(obj);
    }

    protected zg0.a<E> getBag() {
        return (zg0.a) decorated();
    }

    @Override // zg0.a
    public int getCount(Object obj) {
        return getBag().getCount(obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return decorated().hashCode();
    }

    @Override // zg0.a
    public boolean remove(Object obj, int i11) {
        return getBag().remove(obj, i11);
    }

    @Override // zg0.a
    public Set<E> uniqueSet() {
        return TransformedSet.transformingSet(getBag().uniqueSet(), this.transformer);
    }
}
