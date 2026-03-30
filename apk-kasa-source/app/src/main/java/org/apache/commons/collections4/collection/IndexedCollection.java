package org.apache.commons.collections4.collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.commons.collections4.map.MultiValueMap;
import zg0.d0;
import zg0.q;

/* JADX INFO: loaded from: classes8.dex */
public class IndexedCollection<K, C> extends AbstractCollectionDecorator<C> {
    private static final long serialVersionUID = -5512610452568370038L;
    private final q<K, C> index;
    private final d0<C, K> keyTransformer;
    private final boolean uniqueIndex;

    public IndexedCollection(Collection<C> collection, d0<C, K> d0Var, q<K, C> qVar, boolean z11) {
        super(collection);
        this.keyTransformer = d0Var;
        this.index = qVar;
        this.uniqueIndex = z11;
        reindex();
    }

    private void addToIndex(C c11) {
        K kTransform = this.keyTransformer.transform(c11);
        if (this.uniqueIndex && this.index.containsKey(kTransform)) {
            throw new IllegalArgumentException("Duplicate key in uniquely indexed collection.");
        }
        this.index.put(kTransform, c11);
    }

    public static <K, C> IndexedCollection<K, C> nonUniqueIndexedCollection(Collection<C> collection, d0<C, K> d0Var) {
        return new IndexedCollection<>(collection, d0Var, MultiValueMap.multiValueMap(new HashMap()), false);
    }

    private void removeFromIndex(C c11) {
        this.index.remove(this.keyTransformer.transform(c11));
    }

    public static <K, C> IndexedCollection<K, C> uniqueIndexedCollection(Collection<C> collection, d0<C, K> d0Var) {
        return new IndexedCollection<>(collection, d0Var, MultiValueMap.multiValueMap(new HashMap()), true);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean add(C c11) {
        boolean zAdd = super.add(c11);
        if (zAdd) {
            addToIndex(c11);
        }
        return zAdd;
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean addAll(Collection<? extends C> collection) {
        Iterator<? extends C> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public void clear() {
        super.clear();
        this.index.clear();
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.index.containsKey(this.keyTransformer.transform(obj));
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public C get(K k11) {
        Collection collection = (Collection) this.index.get(k11);
        if (collection == null) {
            return null;
        }
        return (C) collection.iterator().next();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reindex() {
        this.index.clear();
        Iterator it = decorated().iterator();
        while (it.hasNext()) {
            addToIndex(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove = super.remove(obj);
        if (zRemove) {
            removeFromIndex(obj);
        }
        return zRemove;
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, zg0.a
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, zg0.a
    public boolean retainAll(Collection<?> collection) {
        boolean zRetainAll = super.retainAll(collection);
        if (zRetainAll) {
            reindex();
        }
        return zRetainAll;
    }

    public Collection<C> values(K k11) {
        return (Collection) this.index.get(k11);
    }
}
