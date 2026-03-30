package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: ObjectArrays.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 {
    static Object a(Object element, int index) {
        if (element != null) {
            return element;
        }
        throw new NullPointerException("at index " + index);
    }

    static Object[] b(Object... array) {
        c(array, array.length);
        return array;
    }

    static Object[] c(Object[] array, int length) {
        for (int i11 = 0; i11 < length; i11++) {
            a(array[i11], i11);
        }
        return array;
    }

    private static Object[] d(Iterable<?> elements, Object[] array) {
        Iterator<?> it = elements.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            array[i11] = it.next();
            i11++;
        }
        return array;
    }

    public static <T> T[] e(T[] tArr, int i11) {
        return (T[]) p0.c(tArr, i11);
    }

    static Object[] f(Collection<?> c11) {
        return d(c11, new Object[c11.size()]);
    }

    static <T> T[] g(Collection<?> collection, T[] tArr) {
        int size = collection.size();
        if (tArr.length < size) {
            tArr = (T[]) e(tArr, size);
        }
        d(collection, tArr);
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }

    static <T> T[] h(Object[] objArr, int i11, int i12, T[] tArr) {
        com.google.common.base.l.v(i11, i11 + i12, objArr.length);
        if (tArr.length < i12) {
            tArr = (T[]) e(tArr, i12);
        } else if (tArr.length > i12) {
            tArr[i12] = null;
        }
        System.arraycopy(objArr, i11, tArr, 0, i12);
        return tArr;
    }
}
