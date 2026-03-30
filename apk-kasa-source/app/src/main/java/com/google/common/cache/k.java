package com.google.common.cache;

import com.google.common.cache.LocalCache;

/* JADX INFO: compiled from: ReferenceEntry.java */
/* JADX INFO: loaded from: classes2.dex */
interface k<K, V> {
    long getAccessTime();

    int getHash();

    K getKey();

    k<K, V> getNext();

    k<K, V> getNextInAccessQueue();

    k<K, V> getNextInWriteQueue();

    k<K, V> getPreviousInAccessQueue();

    k<K, V> getPreviousInWriteQueue();

    LocalCache.s<K, V> getValueReference();

    long getWriteTime();

    void setAccessTime(long time);

    void setNextInAccessQueue(k<K, V> next);

    void setNextInWriteQueue(k<K, V> next);

    void setPreviousInAccessQueue(k<K, V> previous);

    void setPreviousInWriteQueue(k<K, V> previous);

    void setValueReference(LocalCache.s<K, V> valueReference);

    void setWriteTime(long time);
}
