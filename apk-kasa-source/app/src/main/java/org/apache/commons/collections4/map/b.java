package org.apache.commons.collections4.map;

import zg0.k;
import zg0.p;

/* JADX INFO: compiled from: AbstractIterableMap.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b<K, V> implements k<K, V> {
    public p<K, V> mapIterator() {
        return new g(entrySet());
    }
}
