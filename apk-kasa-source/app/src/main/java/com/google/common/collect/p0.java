package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes2.dex */
final class p0 {
    static <T> T[] a(Object[] objArr, int i11, int i12, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i11, i12, tArr.getClass());
    }

    static <E extends Enum<E>> Class<E> b(E e11) {
        return e11.getDeclaringClass();
    }

    static <T> T[] c(T[] tArr, int i11) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i11);
    }

    static <K, V> Map<K, V> d(int expectedSize) {
        return CompactHashMap.createWithExpectedSize(expectedSize);
    }

    static <E> Set<E> e(int expectedSize) {
        return CompactHashSet.createWithExpectedSize(expectedSize);
    }

    static <K, V> Map<K, V> f(int expectedSize) {
        return CompactLinkedHashMap.createWithExpectedSize(expectedSize);
    }

    static <E> Set<E> g(int expectedSize) {
        return CompactLinkedHashSet.createWithExpectedSize(expectedSize);
    }

    static <E> Set<E> h() {
        return CompactHashSet.create();
    }

    static <K, V> Map<K, V> i() {
        return CompactHashMap.create();
    }

    static MapMaker j(MapMaker mapMaker) {
        return mapMaker.l();
    }
}
