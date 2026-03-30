package org.apache.commons.collections4.trie;

import ah0.u;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import zg0.f0;
import zg0.g0;
import zg0.w;

/* JADX INFO: loaded from: classes8.dex */
public class UnmodifiableTrie<K, V> implements f0<K, V>, Serializable, g0 {
    private static final long serialVersionUID = -7156426030315945159L;
    private final f0<K, V> delegate;

    /* JADX WARN: Multi-variable type inference failed */
    public UnmodifiableTrie(f0<K, ? extends V> f0Var) {
        if (f0Var == 0) {
            throw new NullPointerException("Trie must not be null");
        }
        this.delegate = f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> f0<K, V> unmodifiableTrie(f0<K, ? extends V> f0Var) {
        return f0Var instanceof g0 ? f0Var : new UnmodifiableTrie(f0Var);
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return this.delegate.comparator();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.delegate.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.delegate.containsValue(obj);
    }

    @Override // java.util.SortedMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return Collections.unmodifiableSet(this.delegate.entrySet());
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.delegate.equals(obj);
    }

    @Override // java.util.SortedMap, zg0.v
    public K firstKey() {
        return this.delegate.firstKey();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return this.delegate.get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.delegate.hashCode();
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> headMap(K k11) {
        return Collections.unmodifiableSortedMap(this.delegate.headMap(k11));
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    @Override // java.util.SortedMap, java.util.Map
    public Set<K> keySet() {
        return Collections.unmodifiableSet(this.delegate.keySet());
    }

    @Override // java.util.SortedMap, zg0.v
    public K lastKey() {
        return this.delegate.lastKey();
    }

    @Override // zg0.v
    public K nextKey(K k11) {
        return this.delegate.nextKey(k11);
    }

    @Override // zg0.f0
    public SortedMap<K, V> prefixMap(K k11) {
        return Collections.unmodifiableSortedMap(this.delegate.prefixMap(k11));
    }

    @Override // zg0.v
    public K previousKey(K k11) {
        return this.delegate.previousKey(k11);
    }

    @Override // java.util.Map
    public V put(K k11, V v11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return this.delegate.size();
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> subMap(K k11, K k12) {
        return Collections.unmodifiableSortedMap(this.delegate.subMap(k11, k12));
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> tailMap(K k11) {
        return Collections.unmodifiableSortedMap(this.delegate.tailMap(k11));
    }

    public String toString() {
        return this.delegate.toString();
    }

    @Override // java.util.SortedMap, java.util.Map
    public Collection<V> values() {
        return Collections.unmodifiableCollection(this.delegate.values());
    }

    @Override // zg0.v, zg0.j
    public w<K, V> mapIterator() {
        return u.a(this.delegate.mapIterator());
    }
}
