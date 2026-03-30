package org.apache.commons.collections4.map;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedSortedMap<K, V> extends TransformedMap<K, V> implements SortedMap<K, V> {
    private static final long serialVersionUID = -8751771676410385778L;

    protected TransformedSortedMap(SortedMap<K, V> sortedMap, d0<? super K, ? extends K> d0Var, d0<? super V, ? extends V> d0Var2) {
        super(sortedMap, d0Var, d0Var2);
    }

    public static <K, V> TransformedSortedMap<K, V> transformedSortedMap(SortedMap<K, V> sortedMap, d0<? super K, ? extends K> d0Var, d0<? super V, ? extends V> d0Var2) {
        TransformedSortedMap<K, V> transformedSortedMap = new TransformedSortedMap<>(sortedMap, d0Var, d0Var2);
        if (sortedMap.size() > 0) {
            Map<K, V> mapTransformMap = transformedSortedMap.transformMap(sortedMap);
            transformedSortedMap.clear();
            transformedSortedMap.decorated().putAll(mapTransformMap);
        }
        return transformedSortedMap;
    }

    public static <K, V> TransformedSortedMap<K, V> transformingSortedMap(SortedMap<K, V> sortedMap, d0<? super K, ? extends K> d0Var, d0<? super V, ? extends V> d0Var2) {
        return new TransformedSortedMap<>(sortedMap, d0Var, d0Var2);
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
        return new TransformedSortedMap(getSortedMap().headMap(k11), this.keyTransformer, this.valueTransformer);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return getSortedMap().lastKey();
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> subMap(K k11, K k12) {
        return new TransformedSortedMap(getSortedMap().subMap(k11, k12), this.keyTransformer, this.valueTransformer);
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> tailMap(K k11) {
        return new TransformedSortedMap(getSortedMap().tailMap(k11), this.keyTransformer, this.valueTransformer);
    }
}
