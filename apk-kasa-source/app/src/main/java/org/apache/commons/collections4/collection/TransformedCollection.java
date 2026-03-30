package org.apache.commons.collections4.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedCollection<E> extends AbstractCollectionDecorator<E> {
    private static final long serialVersionUID = 8692300188161871514L;
    protected final d0<? super E, ? extends E> transformer;

    protected TransformedCollection(Collection<E> collection, d0<? super E, ? extends E> d0Var) {
        super(collection);
        if (d0Var == null) {
            throw new NullPointerException("Transformer must not be null");
        }
        this.transformer = d0Var;
    }

    public static <E> TransformedCollection<E> transformedCollection(Collection<E> collection, d0<? super E, ? extends E> d0Var) {
        TransformedCollection<E> transformedCollection = new TransformedCollection<>(collection, d0Var);
        if (collection.size() > 0) {
            Object[] array = collection.toArray();
            collection.clear();
            for (Object obj : array) {
                transformedCollection.decorated().add(d0Var.transform(obj));
            }
        }
        return transformedCollection;
    }

    public static <E> TransformedCollection<E> transformingCollection(Collection<E> collection, d0<? super E, ? extends E> d0Var) {
        return new TransformedCollection<>(collection, d0Var);
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean add(E e11) {
        return decorated().add(transform(e11));
    }

    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return decorated().addAll(transform((Collection) collection));
    }

    protected E transform(E e11) {
        return this.transformer.transform(e11);
    }

    protected Collection<E> transform(Collection<? extends E> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(transform(it.next()));
        }
        return arrayList;
    }
}
