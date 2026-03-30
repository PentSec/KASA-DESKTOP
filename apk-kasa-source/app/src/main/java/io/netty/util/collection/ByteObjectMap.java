package io.netty.util.collection;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface ByteObjectMap<V> extends Map<Byte, V> {

    public interface PrimitiveEntry<V> {
        byte key();

        void setValue(V v11);

        V value();
    }

    boolean containsKey(byte b11);

    Iterable<PrimitiveEntry<V>> entries();

    V get(byte b11);

    V put(byte b11, V v11);

    V remove(byte b11);
}
