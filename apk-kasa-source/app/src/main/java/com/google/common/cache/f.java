package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.x;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: ForwardingCache.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f<K, V> extends x implements c<K, V> {
    protected f() {
    }

    @Override // com.google.common.cache.c
    public ConcurrentMap<K, V> asMap() {
        return delegate().asMap();
    }

    @Override // com.google.common.cache.c
    public void cleanUp() {
        delegate().cleanUp();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.x
    public abstract c<K, V> delegate();

    @Override // com.google.common.cache.c
    public V get(K key, Callable<? extends V> valueLoader) throws ExecutionException {
        return delegate().get(key, valueLoader);
    }

    @Override // com.google.common.cache.c
    public ImmutableMap<K, V> getAllPresent(Iterable<? extends Object> keys) {
        return delegate().getAllPresent(keys);
    }

    @Override // com.google.common.cache.c
    public V getIfPresent(Object key) {
        return delegate().getIfPresent(key);
    }

    @Override // com.google.common.cache.c
    public void invalidate(Object key) {
        delegate().invalidate(key);
    }

    @Override // com.google.common.cache.c
    public void invalidateAll(Iterable<? extends Object> keys) {
        delegate().invalidateAll(keys);
    }

    @Override // com.google.common.cache.c
    public void put(K key, V value) {
        delegate().put(key, value);
    }

    @Override // com.google.common.cache.c
    public void putAll(Map<? extends K, ? extends V> m11) {
        delegate().putAll(m11);
    }

    @Override // com.google.common.cache.c
    public long size() {
        return delegate().size();
    }

    @Override // com.google.common.cache.c
    public e stats() {
        return delegate().stats();
    }

    @Override // com.google.common.cache.c
    public void invalidateAll() {
        delegate().invalidateAll();
    }
}
