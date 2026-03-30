package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;

/* JADX INFO: compiled from: ForwardingSortedMap.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0<K, V> extends u<K, V> implements SortedMap<K, V> {
    static int a(Comparator<?> comparator, Object o12, Object o22) {
        return comparator == null ? ((Comparable) o12).compareTo(o22) : comparator.compare(o12, o22);
    }
}
