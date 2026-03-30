package org.apache.commons.collections4.set;

import java.util.Set;
import org.apache.commons.collections4.collection.PredicatedCollection;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedSet<E> extends PredicatedCollection<E> implements Set<E> {
    private static final long serialVersionUID = -684521469108685117L;

    protected PredicatedSet(Set<E> set, x<? super E> xVar) {
        super(set, xVar);
    }

    public static <E> PredicatedSet<E> predicatedSet(Set<E> set, x<? super E> xVar) {
        return new PredicatedSet<>(set, xVar);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || decorated().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return decorated().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public Set<E> decorated() {
        return (Set) super.decorated();
    }
}
