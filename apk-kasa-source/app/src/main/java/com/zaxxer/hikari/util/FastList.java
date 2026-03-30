package com.zaxxer.hikari.util;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public final class FastList<T> implements List<T>, RandomAccess, Serializable {
    private static final long serialVersionUID = -4598088075242913858L;
    private final Class<?> clazz;
    private T[] elementData;
    private int size;

    public FastList(Class<?> cls) {
        this.elementData = (T[]) ((Object[]) Array.newInstance(cls, 32));
        this.clazz = cls;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T t11) {
        try {
            T[] tArr = this.elementData;
            int i11 = this.size;
            this.size = i11 + 1;
            tArr[i11] = t11;
        } catch (ArrayIndexOutOfBoundsException unused) {
            int length = this.elementData.length;
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(this.clazz, length << 1));
            System.arraycopy(this.elementData, 0, tArr2, 0, length);
            tArr2[this.size - 1] = t11;
            this.elementData = tArr2;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        for (int i11 = 0; i11 < this.size; i11++) {
            this.elementData[i11] = null;
        }
        this.size = 0;
    }

    public Object clone() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public T get(int i11) {
        return this.elementData[i11];
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return new a();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public ListIterator<T> listIterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        for (int i11 = this.size - 1; i11 >= 0; i11--) {
            T[] tArr = this.elementData;
            if (obj == tArr[i11]) {
                int i12 = (this.size - i11) - 1;
                if (i12 > 0) {
                    System.arraycopy(tArr, i11 + 1, tArr, i11, i12);
                }
                T[] tArr2 = this.elementData;
                int i13 = this.size - 1;
                this.size = i13;
                tArr2[i13] = null;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    public T removeLast() {
        T[] tArr = this.elementData;
        int i11 = this.size - 1;
        this.size = i11;
        T t11 = tArr[i11];
        tArr[i11] = null;
        return t11;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public T set(int i11, T t11) {
        T[] tArr = this.elementData;
        T t12 = tArr[i11];
        tArr[i11] = t11;
        return t12;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.size;
    }

    @Override // java.util.List
    public List<T> subList(int i11, int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public boolean addAll(int i11, Collection<? extends T> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public ListIterator<T> listIterator(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        throw new UnsupportedOperationException();
    }

    public FastList(Class<?> cls, int i11) {
        this.elementData = (T[]) ((Object[]) Array.newInstance(cls, i11));
        this.clazz = cls;
    }

    @Override // java.util.List
    public T remove(int i11) {
        int i12 = this.size;
        if (i12 == 0) {
            return null;
        }
        T[] tArr = this.elementData;
        T t11 = tArr[i11];
        int i13 = (i12 - i11) - 1;
        if (i13 > 0) {
            System.arraycopy(tArr, i11 + 1, tArr, i11, i13);
        }
        T[] tArr2 = this.elementData;
        int i14 = this.size - 1;
        this.size = i14;
        tArr2[i14] = null;
        return t11;
    }

    @Override // java.util.List
    public void add(int i11, T t11) {
        throw new UnsupportedOperationException();
    }

    class a implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f74024a;

        a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f74024a < FastList.this.size;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f74024a >= FastList.this.size) {
                throw new NoSuchElementException("No more elements in FastList");
            }
            Object[] objArr = FastList.this.elementData;
            int i11 = this.f74024a;
            this.f74024a = i11 + 1;
            return (T) objArr[i11];
        }

        @Override // java.util.Iterator
        public void remove() {
        }
    }
}
