package org.apache.commons.collections4.list;

import ah0.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections4.collection.PredicatedCollection;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedList<E> extends PredicatedCollection<E> implements List<E> {
    private static final long serialVersionUID = -5722039223898659102L;

    protected class a extends d<E> {
        protected a(ListIterator<E> listIterator) {
            super(listIterator);
        }

        @Override // ah0.d, java.util.ListIterator
        public void add(E e11) {
            PredicatedList.this.validate(e11);
            a().add(e11);
        }

        @Override // ah0.d, java.util.ListIterator
        public void set(E e11) {
            PredicatedList.this.validate(e11);
            a().set(e11);
        }
    }

    protected PredicatedList(List<E> list, x<? super E> xVar) {
        super(list, xVar);
    }

    public static <T> PredicatedList<T> predicatedList(List<T> list, x<? super T> xVar) {
        return new PredicatedList<>(list, xVar);
    }

    @Override // java.util.List
    public void add(int i11, E e11) {
        validate(e11);
        decorated().add(i11, e11);
    }

    @Override // java.util.List
    public boolean addAll(int i11, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            validate(it.next());
        }
        return decorated().addAll(i11, collection);
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return obj == this || decorated().equals(obj);
    }

    @Override // java.util.List
    public E get(int i11) {
        return decorated().get(i11);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return decorated().hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return decorated().indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return decorated().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public E remove(int i11) {
        return decorated().remove(i11);
    }

    @Override // java.util.List
    public E set(int i11, E e11) {
        validate(e11);
        return decorated().set(i11, e11);
    }

    @Override // java.util.List
    public List<E> subList(int i11, int i12) {
        return new PredicatedList(decorated().subList(i11, i12), this.predicate);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator
    public List<E> decorated() {
        return (List) super.decorated();
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i11) {
        return new a(decorated().listIterator(i11));
    }
}
