package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {
    private static final h1<Object> EMPTY_ITR = new b(RegularImmutableList.EMPTY, 0);

    private static class ReverseImmutableList<E> extends ImmutableList<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final transient ImmutableList<E> f7453a;

        ReverseImmutableList(ImmutableList<E> backingList) {
            this.f7453a = backingList;
        }

        private int a(int index) {
            return (size() - 1) - index;
        }

        private int b(int index) {
            return size() - index;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            return this.f7453a.contains(object);
        }

        @Override // java.util.List
        public E get(int index) {
            com.google.common.base.l.p(index, size());
            return this.f7453a.get(a(index));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object object) {
            int iLastIndexOf = this.f7453a.lastIndexOf(object);
            if (iLastIndexOf >= 0) {
                return a(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return this.f7453a.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object object) {
            int iIndexOf = this.f7453a.indexOf(object);
            if (iIndexOf >= 0) {
                return a(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList<E> reverse() {
            return this.f7453a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f7453a.size();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int index) {
            return super.listIterator(index);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<E> subList(int fromIndex, int toIndex) {
            com.google.common.base.l.v(fromIndex, toIndex, size());
            return this.f7453a.subList(b(toIndex), b(fromIndex)).reverse();
        }
    }

    static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        SerializedForm(Object[] elements) {
            this.elements = elements;
        }

        Object readResolve() {
            return ImmutableList.copyOf(this.elements);
        }
    }

    class SubList extends ImmutableList<E> {
        final transient int length;
        final transient int offset;

        SubList(int offset, int length) {
            this.offset = offset;
            this.length = length;
        }

        @Override // java.util.List
        public E get(int index) {
            com.google.common.base.l.p(index, this.length);
            return ImmutableList.this.get(index + this.offset);
        }

        @Override // com.google.common.collect.ImmutableCollection
        Object[] internalArray() {
            return ImmutableList.this.internalArray();
        }

        @Override // com.google.common.collect.ImmutableCollection
        int internalArrayEnd() {
            return ImmutableList.this.internalArrayStart() + this.offset + this.length;
        }

        @Override // com.google.common.collect.ImmutableCollection
        int internalArrayStart() {
            return ImmutableList.this.internalArrayStart() + this.offset;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.length;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int index) {
            return super.listIterator(index);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<E> subList(int fromIndex, int toIndex) {
            com.google.common.base.l.v(fromIndex, toIndex, this.length);
            ImmutableList immutableList = ImmutableList.this;
            int i11 = this.offset;
            return immutableList.subList(fromIndex + i11, toIndex + i11);
        }
    }

    public static final class a<E> extends ImmutableCollection.a<E> {
        public a() {
            this(4);
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a<E> a(E element) {
            super.f(element);
            return this;
        }

        public a<E> j(Iterator<? extends E> elements) {
            super.d(elements);
            return this;
        }

        public ImmutableList<E> k() {
            this.f7452c = true;
            return ImmutableList.asImmutableList(this.f7450a, this.f7451b);
        }

        a(int capacity) {
            super(capacity);
        }
    }

    static class b<E> extends com.google.common.collect.a<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImmutableList<E> f7454c;

        b(ImmutableList<E> list, int index) {
            super(list.size(), index);
            this.f7454c = list;
        }

        @Override // com.google.common.collect.a
        protected E a(int index) {
            return this.f7454c.get(index);
        }
    }

    ImmutableList() {
    }

    static <E> ImmutableList<E> asImmutableList(Object[] elements) {
        return asImmutableList(elements, elements.length);
    }

    public static <E> a<E> builder() {
        return new a<>();
    }

    public static <E> a<E> builderWithExpectedSize(int expectedSize) {
        l.b(expectedSize, "expectedSize");
        return new a<>(expectedSize);
    }

    private static <E> ImmutableList<E> construct(Object... elements) {
        return asImmutableList(l0.b(elements));
    }

    public static <E> ImmutableList<E> copyOf(Iterable<? extends E> elements) {
        com.google.common.base.l.r(elements);
        return elements instanceof Collection ? copyOf((Collection) elements) : copyOf(elements.iterator());
    }

    public static <E> ImmutableList<E> of() {
        return (ImmutableList<E>) RegularImmutableList.EMPTY;
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> ImmutableList<E> sortedCopyOf(Iterable<? extends E> elements) {
        Comparable[] comparableArr = (Comparable[]) e0.m(elements, new Comparable[0]);
        l0.b(comparableArr);
        Arrays.sort(comparableArr);
        return asImmutableList(comparableArr);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int index, E element) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int index, Collection<? extends E> newElements) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        return indexOf(object) >= 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int copyIntoArray(Object[] dst, int offset) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            dst[offset + i11] = get(i11);
        }
        return offset + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return Lists.d(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i11 = 1;
        for (int i12 = 0; i12 < size; i12++) {
            i11 = ~(~((i11 * 31) + get(i12).hashCode()));
        }
        return i11;
    }

    @Override // java.util.List
    public int indexOf(Object object) {
        if (object == null) {
            return -1;
        }
        return Lists.e(this, object);
    }

    @Override // java.util.List
    public int lastIndexOf(Object object) {
        if (object == null) {
            return -1;
        }
        return Lists.g(this, object);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int index) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<E> reverse() {
        return size() <= 1 ? this : new ReverseImmutableList(this);
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int index, E element) {
        throw new UnsupportedOperationException();
    }

    ImmutableList<E> subListUnchecked(int fromIndex, int toIndex) {
        return new SubList(fromIndex, toIndex - fromIndex);
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(toArray());
    }

    static <E> ImmutableList<E> asImmutableList(Object[] elements, int length) {
        return length == 0 ? of() : new RegularImmutableList(elements, length);
    }

    public static <E> ImmutableList<E> of(E element) {
        return construct(element);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public g1<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public ImmutableList<E> subList(int fromIndex, int toIndex) {
        com.google.common.base.l.v(fromIndex, toIndex, size());
        int i11 = toIndex - fromIndex;
        return i11 == size() ? this : i11 == 0 ? of() : subListUnchecked(fromIndex, toIndex);
    }

    public static <E> ImmutableList<E> of(E e12, E e22) {
        return construct(e12, e22);
    }

    @Override // java.util.List
    public h1<E> listIterator() {
        return listIterator(0);
    }

    public static <E> ImmutableList<E> of(E e12, E e22, E e32) {
        return construct(e12, e22, e32);
    }

    @Override // java.util.List
    public h1<E> listIterator(int i11) {
        com.google.common.base.l.t(i11, size());
        if (isEmpty()) {
            return (h1<E>) EMPTY_ITR;
        }
        return new b(this, i11);
    }

    public static <E> ImmutableList<E> copyOf(Collection<? extends E> elements) {
        if (elements instanceof ImmutableCollection) {
            ImmutableList<E> immutableListAsList = ((ImmutableCollection) elements).asList();
            return immutableListAsList.isPartialView() ? asImmutableList(immutableListAsList.toArray()) : immutableListAsList;
        }
        return construct(elements.toArray());
    }

    public static <E> ImmutableList<E> of(E e12, E e22, E e32, E e42) {
        return construct(e12, e22, e32, e42);
    }

    public static <E> ImmutableList<E> sortedCopyOf(Comparator<? super E> comparator, Iterable<? extends E> elements) {
        com.google.common.base.l.r(comparator);
        Object[] objArrL = e0.l(elements);
        l0.b(objArrL);
        Arrays.sort(objArrL, comparator);
        return asImmutableList(objArrL);
    }

    public static <E> ImmutableList<E> of(E e12, E e22, E e32, E e42, E e52) {
        return construct(e12, e22, e32, e42, e52);
    }

    public static <E> ImmutableList<E> of(E e12, E e22, E e32, E e42, E e52, E e62) {
        return construct(e12, e22, e32, e42, e52, e62);
    }

    public static <E> ImmutableList<E> of(E e12, E e22, E e32, E e42, E e52, E e62, E e72) {
        return construct(e12, e22, e32, e42, e52, e62, e72);
    }

    public static <E> ImmutableList<E> copyOf(Iterator<? extends E> elements) {
        if (!elements.hasNext()) {
            return of();
        }
        E next = elements.next();
        if (!elements.hasNext()) {
            return of((Object) next);
        }
        return new a().a(next).j(elements).k();
    }

    public static <E> ImmutableList<E> of(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82) {
        return construct(e12, e22, e32, e42, e52, e62, e72, e82);
    }

    public static <E> ImmutableList<E> of(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82, E e92) {
        return construct(e12, e22, e32, e42, e52, e62, e72, e82, e92);
    }

    public static <E> ImmutableList<E> of(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82, E e92, E e102) {
        return construct(e12, e22, e32, e42, e52, e62, e72, e82, e92, e102);
    }

    public static <E> ImmutableList<E> of(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82, E e92, E e102, E e11) {
        return construct(e12, e22, e32, e42, e52, e62, e72, e82, e92, e102, e11);
    }

    @SafeVarargs
    public static <E> ImmutableList<E> of(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82, E e92, E e102, E e11, E e122, E... others) {
        com.google.common.base.l.e(others.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[others.length + 12];
        objArr[0] = e12;
        objArr[1] = e22;
        objArr[2] = e32;
        objArr[3] = e42;
        objArr[4] = e52;
        objArr[5] = e62;
        objArr[6] = e72;
        objArr[7] = e82;
        objArr[8] = e92;
        objArr[9] = e102;
        objArr[10] = e11;
        objArr[11] = e122;
        System.arraycopy(others, 0, objArr, 12, others.length);
        return construct(objArr);
    }

    public static <E> ImmutableList<E> copyOf(E[] elements) {
        if (elements.length == 0) {
            return of();
        }
        return construct((Object[]) elements.clone());
    }

    @Override // com.google.common.collect.ImmutableCollection
    @Deprecated
    public final ImmutableList<E> asList() {
        return this;
    }
}
