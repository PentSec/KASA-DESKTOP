package org.apache.commons.collections4.keyvalue;

import java.util.Map;
import zg0.n;

/* JADX INFO: compiled from: AbstractMapEntryDecorator.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class c<K, V> implements Map.Entry<K, V>, n<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map.Entry<K, V> f84354a;

    public c(Map.Entry<K, V> entry) {
        if (entry == null) {
            throw new NullPointerException("Map Entry must not be null.");
        }
        this.f84354a = entry;
    }

    protected Map.Entry<K, V> a() {
        return this.f84354a;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f84354a.equals(obj);
    }

    @Override // java.util.Map.Entry, zg0.n
    public K getKey() {
        return this.f84354a.getKey();
    }

    @Override // java.util.Map.Entry, zg0.n
    public V getValue() {
        return this.f84354a.getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return this.f84354a.hashCode();
    }

    @Override // java.util.Map.Entry
    public V setValue(V v11) {
        return this.f84354a.setValue(v11);
    }

    public String toString() {
        return this.f84354a.toString();
    }
}
