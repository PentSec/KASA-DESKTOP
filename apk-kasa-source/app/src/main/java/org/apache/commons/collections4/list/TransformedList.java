package org.apache.commons.collections4.list;

import ah0.d;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections4.collection.TransformedCollection;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedList<E> extends TransformedCollection<E> implements List<E> {
    private static final long serialVersionUID = 1077193035000013141L;

    protected class a extends d<E> {
        protected a(ListIterator<E> listIterator) {
            super(listIterator);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ah0.d, java.util.ListIterator
        public void add(E e11) {
            a().add(TransformedList.this.transform(e11));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ah0.d, java.util.ListIterator
        public void set(E e11) {
            a().set(TransformedList.this.transform(e11));
        }
    }

    protected TransformedList(List<E> list, d0<? super E, ? extends E> d0Var) {
        super(list, d0Var);
    }

    public static <E> TransformedList<E> transformedList(List<E> list, d0<? super E, ? extends E> d0Var) {
        TransformedList<E> transformedList = new TransformedList<>(list, d0Var);
        if (list.size() > 0) {
            Object[] array = list.toArray();
            list.clear();
            for (Object obj : array) {
                transformedList.decorated().add(d0Var.transform(obj));
            }
        }
        return transformedList;
    }

    public static <E> TransformedList<E> transformingList(List<E> list, d0<? super E, ? extends E> d0Var) {
        return new TransformedList<>(list, d0Var);
    }

    @Override // java.util.List
    public void add(int i11, E e11) {
        getList().add(i11, transform(e11));
    }

    @Override // java.util.List
    public boolean addAll(int i11, Collection<? extends E> collection) {
        return getList().addAll(i11, transform((Collection) collection));
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return obj == this || decorated().equals(obj);
    }

    @Override // java.util.List
    public E get(int i11) {
        return getList().get(i11);
    }

    protected List<E> getList() {
        return (List) decorated();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return decorated().hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return getList().indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return getList().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public E remove(int i11) {
        return getList().remove(i11);
    }

    @Override // java.util.List
    public E set(int i11, E e11) {
        return getList().set(i11, transform(e11));
    }

    @Override // java.util.List
    public List<E> subList(int i11, int i12) {
        return new TransformedList(getList().subList(i11, i12), this.transformer);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i11) {
        return new a(getList().listIterator(i11));
    }
}
