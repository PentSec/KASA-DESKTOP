package org.apache.commons.collections4.map;

import java.util.Comparator;
import java.util.SortedMap;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedSortedMap<K, V> extends PredicatedMap<K, V> implements SortedMap<K, V> {
    private static final long serialVersionUID = 3359846175935304332L;

    protected PredicatedSortedMap(SortedMap<K, V> sortedMap, x<? super K> xVar, x<? super V> xVar2) {
        super(sortedMap, xVar, xVar2);
    }

    public static <K, V> PredicatedSortedMap<K, V> predicatedSortedMap(SortedMap<K, V> sortedMap, x<? super K> xVar, x<? super V> xVar2) {
        return new PredicatedSortedMap<>(sortedMap, xVar, xVar2);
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
        return new PredicatedSortedMap(getSortedMap().headMap(k11), this.keyPredicate, this.valuePredicate);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return getSortedMap().lastKey();
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> subMap(K k11, K k12) {
        return new PredicatedSortedMap(getSortedMap().subMap(k11, k12), this.keyPredicate, this.valuePredicate);
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> tailMap(K k11) {
        return new PredicatedSortedMap(getSortedMap().tailMap(k11), this.keyPredicate, this.valuePredicate);
    }
}
