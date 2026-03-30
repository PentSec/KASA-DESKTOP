package org.apache.commons.collections4.set;

import java.util.Set;
import org.apache.commons.collections4.collection.TransformedCollection;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedSet<E> extends TransformedCollection<E> implements Set<E> {
    private static final long serialVersionUID = 306127383500410386L;

    protected TransformedSet(Set<E> set, d0<? super E, ? extends E> d0Var) {
        super(set, d0Var);
    }

    public static <E> Set<E> transformedSet(Set<E> set, d0<? super E, ? extends E> d0Var) {
        TransformedSet transformedSet = new TransformedSet(set, d0Var);
        if (set.size() > 0) {
            Object[] array = set.toArray();
            set.clear();
            for (Object obj : array) {
                transformedSet.decorated().add(d0Var.transform(obj));
            }
        }
        return transformedSet;
    }

    public static <E> TransformedSet<E> transformingSet(Set<E> set, d0<? super E, ? extends E> d0Var) {
        return new TransformedSet<>(set, d0Var);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || decorated().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return decorated().hashCode();
    }
}
