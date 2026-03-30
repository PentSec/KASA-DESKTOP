package com.bumptech.glide.util;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3209a;

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public void clear() {
        this.f3209a = 0;
        super.clear();
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public int hashCode() {
        if (this.f3209a == 0) {
            this.f3209a = super.hashCode();
        }
        return this.f3209a;
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public V put(K k11, V v11) {
        this.f3209a = 0;
        return (V) super.put(k11, v11);
    }

    @Override // androidx.collection.SimpleArrayMap
    public void putAll(SimpleArrayMap<? extends K, ? extends V> simpleArrayMap) {
        this.f3209a = 0;
        super.putAll(simpleArrayMap);
    }

    @Override // androidx.collection.SimpleArrayMap
    public V removeAt(int i11) {
        this.f3209a = 0;
        return (V) super.removeAt(i11);
    }

    @Override // androidx.collection.SimpleArrayMap
    public V setValueAt(int i11, V v11) {
        this.f3209a = 0;
        return (V) super.setValueAt(i11, v11);
    }
}
