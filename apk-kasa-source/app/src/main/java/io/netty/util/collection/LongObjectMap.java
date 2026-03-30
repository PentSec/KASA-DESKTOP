package io.netty.util.collection;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface LongObjectMap<V> extends Map<Long, V> {

    public interface PrimitiveEntry<V> {
        long key();

        void setValue(V v11);

        V value();
    }

    boolean containsKey(long j11);

    Iterable<PrimitiveEntry<V>> entries();

    V get(long j11);

    V put(long j11, V v11);

    V remove(long j11);
}
