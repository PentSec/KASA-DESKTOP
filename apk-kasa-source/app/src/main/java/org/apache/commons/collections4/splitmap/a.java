package org.apache.commons.collections4.splitmap;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections4.map.g;
import zg0.j;
import zg0.p;

/* JADX INFO: compiled from: AbstractIterableGetMapDecorator.java */
/* JADX INFO: loaded from: classes8.dex */
public class a<K, V> implements j<K, V> {
    transient Map<K, V> map;

    public a(Map<K, V> map) {
        if (map == null) {
            throw new NullPointerException("Map must not be null.");
        }
        this.map = map;
    }

    public boolean containsKey(Object obj) {
        return decorated().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return decorated().containsValue(obj);
    }

    protected Map<K, V> decorated() {
        return this.map;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return decorated().entrySet();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return decorated().equals(obj);
    }

    public V get(Object obj) {
        return decorated().get(obj);
    }

    public int hashCode() {
        return decorated().hashCode();
    }

    public boolean isEmpty() {
        return decorated().isEmpty();
    }

    public Set<K> keySet() {
        return decorated().keySet();
    }

    @Override // zg0.j
    public p<K, V> mapIterator() {
        return new g(entrySet());
    }

    public V remove(Object obj) {
        return decorated().remove(obj);
    }

    public int size() {
        return decorated().size();
    }

    public String toString() {
        return decorated().toString();
    }

    public Collection<V> values() {
        return decorated().values();
    }

    protected a() {
    }
}
