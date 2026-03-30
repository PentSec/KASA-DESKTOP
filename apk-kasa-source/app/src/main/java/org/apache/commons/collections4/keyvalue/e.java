package org.apache.commons.collections4.keyvalue;

import zg0.g0;

/* JADX INFO: compiled from: UnmodifiableMapEntry.java */
/* JADX INFO: loaded from: classes8.dex */
public final class e<K, V> extends b<K, V> implements g0 {
    public e(K k11, V v11) {
        super(k11, v11);
    }

    @Override // org.apache.commons.collections4.keyvalue.b, org.apache.commons.collections4.keyvalue.a, java.util.Map.Entry
    public V setValue(V v11) {
        throw new UnsupportedOperationException("setValue() is not supported");
    }
}
