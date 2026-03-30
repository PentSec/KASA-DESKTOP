package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class Lists {

    private static class OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;
        final E first;
        final E[] rest;

        OnePlusArrayList(E e11, E[] eArr) {
            this.first = e11;
            this.rest = (E[]) ((Object[]) com.google.common.base.l.r(eArr));
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int index) {
            com.google.common.base.l.p(index, size());
            return index == 0 ? this.first : this.rest[index - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.math.c.f(this.rest.length, 1);
        }
    }

    private static class TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final List<F> fromList;
        final com.google.common.base.e<? super F, ? extends T> function;

        class a extends e1<F, T> {
            a(ListIterator backingIterator) {
                super(backingIterator);
            }

            @Override // com.google.common.collect.d1
            T a(F from) {
                return TransformingRandomAccessList.this.function.apply(from);
            }
        }

        TransformingRandomAccessList(List<F> fromList, com.google.common.base.e<? super F, ? extends T> function) {
            this.fromList = (List) com.google.common.base.l.r(fromList);
            this.function = (com.google.common.base.e) com.google.common.base.l.r(function);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i11) {
            return this.function.apply(this.fromList.get(i11));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int index) {
            return new a(this.fromList.listIterator(index));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i11) {
            return this.function.apply(this.fromList.remove(i11));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    private static class TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;
        final List<F> fromList;
        final com.google.common.base.e<? super F, ? extends T> function;

        class a extends e1<F, T> {
            a(ListIterator backingIterator) {
                super(backingIterator);
            }

            @Override // com.google.common.collect.d1
            T a(F from) {
                return TransformingSequentialList.this.function.apply(from);
            }
        }

        TransformingSequentialList(List<F> fromList, com.google.common.base.e<? super F, ? extends T> function) {
            this.fromList = (List) com.google.common.base.l.r(fromList);
            this.function = (com.google.common.base.e) com.google.common.base.l.r(function);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(final int index) {
            return new a(this.fromList.listIterator(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    public static <E> List<E> a(E first, E[] rest) {
        return new OnePlusArrayList(first, rest);
    }

    static <T> List<T> b(Iterable<T> iterable) {
        return (List) iterable;
    }

    static int c(int arraySize) {
        l.b(arraySize, "arraySize");
        return Ints.k(((long) arraySize) + 5 + ((long) (arraySize / 10)));
    }

    static boolean d(List<?> thisList, Object other) {
        if (other == com.google.common.base.l.r(thisList)) {
            return true;
        }
        if (!(other instanceof List)) {
            return false;
        }
        List list = (List) other;
        int size = thisList.size();
        if (size != list.size()) {
            return false;
        }
        if (!(thisList instanceof RandomAccess) || !(list instanceof RandomAccess)) {
            return Iterators.g(thisList.iterator(), list.iterator());
        }
        for (int i11 = 0; i11 < size; i11++) {
            if (!com.google.common.base.i.a(thisList.get(i11), list.get(i11))) {
                return false;
            }
        }
        return true;
    }

    static int e(List<?> list, Object element) {
        if (list instanceof RandomAccess) {
            return f(list, element);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (com.google.common.base.i.a(element, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    private static int f(List<?> list, Object element) {
        int size = list.size();
        int i11 = 0;
        if (element == null) {
            while (i11 < size) {
                if (list.get(i11) == null) {
                    return i11;
                }
                i11++;
            }
            return -1;
        }
        while (i11 < size) {
            if (element.equals(list.get(i11))) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    static int g(List<?> list, Object element) {
        if (list instanceof RandomAccess) {
            return h(list, element);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (com.google.common.base.i.a(element, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    private static int h(List<?> list, Object element) {
        if (element == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (element.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    public static <E> ArrayList<E> i() {
        return new ArrayList<>();
    }

    public static <E> ArrayList<E> j(Iterable<? extends E> elements) {
        com.google.common.base.l.r(elements);
        return elements instanceof Collection ? new ArrayList<>((Collection) elements) : k(elements.iterator());
    }

    public static <E> ArrayList<E> k(Iterator<? extends E> elements) {
        ArrayList<E> arrayListI = i();
        Iterators.a(arrayListI, elements);
        return arrayListI;
    }

    public static <E> ArrayList<E> l(int initialArraySize) {
        l.b(initialArraySize, "initialArraySize");
        return new ArrayList<>(initialArraySize);
    }

    public static <E> ArrayList<E> m(int estimatedSize) {
        return new ArrayList<>(c(estimatedSize));
    }

    public static <F, T> List<T> n(List<F> fromList, com.google.common.base.e<? super F, ? extends T> function) {
        return fromList instanceof RandomAccess ? new TransformingRandomAccessList(fromList, function) : new TransformingSequentialList(fromList, function);
    }
}
