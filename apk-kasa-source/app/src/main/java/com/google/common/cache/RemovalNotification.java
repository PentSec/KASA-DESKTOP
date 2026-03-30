package com.google.common.cache;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes2.dex */
public final class RemovalNotification<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
    private static final long serialVersionUID = 0;
    private final RemovalCause cause;

    private RemovalNotification(K key, V value, RemovalCause cause) {
        super(key, value);
        this.cause = (RemovalCause) com.google.common.base.l.r(cause);
    }

    public static <K, V> RemovalNotification<K, V> create(K key, V value, RemovalCause cause) {
        return new RemovalNotification<>(key, value, cause);
    }

    public RemovalCause getCause() {
        return this.cause;
    }

    public boolean wasEvicted() {
        return this.cause.wasEvicted();
    }
}
