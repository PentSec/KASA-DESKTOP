package org.apache.commons.collections4.map;

import java.util.Comparator;
import java.util.SortedMap;
import zg0.d0;
import zg0.h;

/* JADX INFO: loaded from: classes8.dex */
public class LazySortedMap<K, V> extends LazyMap<K, V> implements SortedMap<K, V> {
    private static final long serialVersionUID = 2715322183617658933L;

    protected LazySortedMap(SortedMap<K, V> sortedMap, h<? extends V> hVar) {
        super(sortedMap, hVar);
    }

    public static <K, V> LazySortedMap<K, V> lazySortedMap(SortedMap<K, V> sortedMap, h<? extends V> hVar) {
        return new LazySortedMap<>(sortedMap, hVar);
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return getSortedMap().comparator();
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return getSortedMap().firstKey();
    }

    protected SortedMap<K, V> getSortedMap() {
        return (SortedMap) this.map;
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> headMap(K k11) {
        return new LazySortedMap(getSortedMap().headMap(k11), this.factory);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return getSortedMap().lastKey();
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> subMap(K k11, K k12) {
        return new LazySortedMap(getSortedMap().subMap(k11, k12), this.factory);
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> tailMap(K k11) {
        return new LazySortedMap(getSortedMap().tailMap(k11), this.factory);
    }

    protected LazySortedMap(SortedMap<K, V> sortedMap, d0<? super K, ? extends V> d0Var) {
        super(sortedMap, d0Var);
    }

    public static <K, V> LazySortedMap<K, V> lazySortedMap(SortedMap<K, V> sortedMap, d0<? super K, ? extends V> d0Var) {
        return new LazySortedMap<>(sortedMap, d0Var);
    }
}
