package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: LoadingCache.java */
/* JADX INFO: loaded from: classes2.dex */
public interface g<K, V> extends c<K, V>, com.google.common.base.e<K, V> {
    @Override // com.google.common.base.e
    @Deprecated
    V apply(K key);

    V get(K key) throws ExecutionException;

    ImmutableMap<K, V> getAll(Iterable<? extends K> keys) throws ExecutionException;

    V getUnchecked(K key);

    void refresh(K key);
}
