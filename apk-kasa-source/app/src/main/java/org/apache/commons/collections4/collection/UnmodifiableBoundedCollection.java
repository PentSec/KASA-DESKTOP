package org.apache.commons.collections4.collection;

import ah0.r;
import java.util.Collection;
import java.util.Iterator;
import zg0.c;
import zg0.g0;

/* JADX INFO: loaded from: classes8.dex */
public final class UnmodifiableBoundedCollection<E> extends AbstractCollectionDecorator<E> implements c<E>, g0 {
    private static final long serialVersionUID = -7112672385450340330L;

    private UnmodifiableBoundedCollection(c<? extends E> cVar) {
        super(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> c<E> unmodifiableBoundedCollection(c<? extends E> cVar) {
        return cVar instanceof g0 ? cVar : new UnmodifiableBoundedCollection(cVar);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean add(E e11) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // zg0.c
    public boolean isFull() {
        return decorated().isFull();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable, zg0.a
    public Iterator<E> iterator() {
        return r.a(decorated().iterator());
    }

    @Override // zg0.c
    public int maxSize() {
        return decorated().maxSize();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, zg0.a
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, zg0.a
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public c<E> decorated() {
        return (c) super.decorated();
    }

    public static <E> c<E> unmodifiableBoundedCollection(Collection<? extends E> collection) {
        if (collection != null) {
            for (int i11 = 0; i11 < 1000 && !(collection instanceof c); i11++) {
                if (collection instanceof AbstractCollectionDecorator) {
                    collection = ((AbstractCollectionDecorator) collection).decorated();
                } else if (collection instanceof SynchronizedCollection) {
                    collection = ((SynchronizedCollection) collection).decorated();
                }
            }
            if (collection instanceof c) {
                return new UnmodifiableBoundedCollection((c) collection);
            }
            throw new IllegalArgumentException("Collection is not a bounded collection.");
        }
        throw new NullPointerException("Collection must not be null.");
    }
}
