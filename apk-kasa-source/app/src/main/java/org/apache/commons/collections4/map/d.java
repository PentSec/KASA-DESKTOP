package org.apache.commons.collections4.map;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AbstractMapDecorator.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class d<K, V> extends b<K, V> {
    transient Map<K, V> map;

    protected d() {
    }

    @Override // java.util.Map
    public void clear() {
        decorated().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return decorated().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return decorated().containsValue(obj);
    }

    protected Map<K, V> decorated() {
        return this.map;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return decorated().entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return decorated().equals(obj);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return decorated().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return decorated().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return decorated().isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return decorated().keySet();
    }

    @Override // java.util.Map
    public V put(K k11, V v11) {
        return decorated().put(k11, v11);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        decorated().putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        return decorated().remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return decorated().size();
    }

    public String toString() {
        return decorated().toString();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return decorated().values();
    }

    protected d(Map<K, V> map) {
        if (map == null) {
            throw new NullPointerException("Map must not be null.");
        }
        this.map = map;
    }
}
