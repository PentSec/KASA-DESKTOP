package io.netty.util.collection;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface IntObjectMap<V> extends Map<Integer, V> {

    public interface PrimitiveEntry<V> {
        int key();

        void setValue(V v11);

        V value();
    }

    boolean containsKey(int i11);

    Iterable<PrimitiveEntry<V>> entries();

    V get(int i11);

    V put(int i11, V v11);

    V remove(int i11);
}
