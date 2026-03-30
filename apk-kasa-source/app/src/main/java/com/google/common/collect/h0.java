package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Multimap.java */
/* JADX INFO: loaded from: classes2.dex */
public interface h0<K, V> {
    Map<K, Collection<V>> asMap();

    void clear();

    boolean containsEntry(Object key, Object value);

    boolean containsKey(Object key);

    Collection<Map.Entry<K, V>> entries();

    Collection<V> get(K key);

    boolean isEmpty();

    Set<K> keySet();

    boolean put(K key, V value);

    boolean remove(Object key, Object value);

    Collection<V> removeAll(Object key);

    int size();

    Collection<V> values();
}
