package com.google.common.cache;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CacheLoader<K, V> {

    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String message) {
            super(message);
        }
    }

    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
        UnsupportedLoadingOperationException() {
        }
    }

    protected CacheLoader() {
    }

    public abstract V a(K key) throws Exception;

    public Map<K, V> b(Iterable<? extends K> keys) throws Exception {
        throw new UnsupportedLoadingOperationException();
    }

    public com.google.common.util.concurrent.l<V> c(K key, V oldValue) throws Exception {
        com.google.common.base.l.r(key);
        com.google.common.base.l.r(oldValue);
        return com.google.common.util.concurrent.h.d(a(key));
    }
}
