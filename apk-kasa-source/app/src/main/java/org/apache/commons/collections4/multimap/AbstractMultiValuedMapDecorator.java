package org.apache.commons.collections4.multimap;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import zg0.p;
import zg0.r;
import zg0.s;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractMultiValuedMapDecorator<K, V> implements s<K, V>, Serializable {
    private static final long serialVersionUID = 20150612;
    private final s<K, V> map;

    protected AbstractMultiValuedMapDecorator(s<K, V> sVar) {
        if (sVar == null) {
            throw new NullPointerException("MultiValuedMap must not be null.");
        }
        this.map = sVar;
    }

    @Override // zg0.s
    public Map<K, Collection<V>> asMap() {
        return decorated().asMap();
    }

    @Override // zg0.s
    public void clear() {
        decorated().clear();
    }

    @Override // zg0.s
    public boolean containsKey(Object obj) {
        return decorated().containsKey(obj);
    }

    @Override // zg0.s
    public boolean containsMapping(Object obj, Object obj2) {
        return decorated().containsMapping(obj, obj2);
    }

    @Override // zg0.s
    public boolean containsValue(Object obj) {
        return decorated().containsValue(obj);
    }

    protected s<K, V> decorated() {
        return this.map;
    }

    @Override // zg0.s
    public Collection<Map.Entry<K, V>> entries() {
        return decorated().entries();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return decorated().equals(obj);
    }

    @Override // zg0.s
    public Collection<V> get(K k11) {
        return decorated().get(k11);
    }

    public int hashCode() {
        return decorated().hashCode();
    }

    @Override // zg0.s
    public boolean isEmpty() {
        return decorated().isEmpty();
    }

    @Override // zg0.s
    public Set<K> keySet() {
        return decorated().keySet();
    }

    @Override // zg0.s
    public r<K> keys() {
        return decorated().keys();
    }

    @Override // zg0.s
    public p<K, V> mapIterator() {
        return decorated().mapIterator();
    }

    @Override // zg0.s
    public boolean put(K k11, V v11) {
        return decorated().put(k11, v11);
    }

    @Override // zg0.s
    public boolean putAll(K k11, Iterable<? extends V> iterable) {
        return decorated().putAll(k11, iterable);
    }

    @Override // zg0.s
    public Collection<V> remove(Object obj) {
        return decorated().remove(obj);
    }

    @Override // zg0.s
    public boolean removeMapping(Object obj, Object obj2) {
        return decorated().removeMapping(obj, obj2);
    }

    @Override // zg0.s
    public int size() {
        return decorated().size();
    }

    public String toString() {
        return decorated().toString();
    }

    @Override // zg0.s
    public Collection<V> values() {
        return decorated().values();
    }

    @Override // zg0.s
    public boolean putAll(Map<? extends K, ? extends V> map) {
        return decorated().putAll(map);
    }

    @Override // zg0.s
    public boolean putAll(s<? extends K, ? extends V> sVar) {
        return decorated().putAll(sVar);
    }
}
