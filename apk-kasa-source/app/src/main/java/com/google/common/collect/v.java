package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: ForwardingMapEntry.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v<K, V> extends x implements Map.Entry<K, V> {
    protected v() {
    }

    protected abstract Map.Entry<K, V> a();

    public boolean equals(Object object) {
        return a().equals(object);
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return a().getKey();
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return a().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return a().hashCode();
    }

    public V setValue(V value) {
        return a().setValue(value);
    }

    protected boolean standardEquals(Object object) {
        if (!(object instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) object;
        return com.google.common.base.i.a(getKey(), entry.getKey()) && com.google.common.base.i.a(getValue(), entry.getValue());
    }
}
