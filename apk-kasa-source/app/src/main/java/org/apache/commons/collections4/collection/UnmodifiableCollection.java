package org.apache.commons.collections4.collection;

import ah0.r;
import java.util.Collection;
import java.util.Iterator;
import zg0.g0;

/* JADX INFO: loaded from: classes8.dex */
public final class UnmodifiableCollection<E> extends AbstractCollectionDecorator<E> implements g0 {
    private static final long serialVersionUID = -239892006883819945L;

    private UnmodifiableCollection(Collection<? extends E> collection) {
        super(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Collection<T> unmodifiableCollection(Collection<? extends T> collection) {
        return collection instanceof g0 ? collection : new UnmodifiableCollection(collection);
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

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable, zg0.a
    public Iterator<E> iterator() {
        return r.a(decorated().iterator());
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
}
