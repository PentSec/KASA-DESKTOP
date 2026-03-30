package io.netty.util.collection;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface ShortObjectMap<V> extends Map<Short, V> {

    public interface PrimitiveEntry<V> {
        short key();

        void setValue(V v11);

        V value();
    }

    boolean containsKey(short s11);

    Iterable<PrimitiveEntry<V>> entries();

    V get(short s11);

    V put(short s11, V v11);

    V remove(short s11);
}
