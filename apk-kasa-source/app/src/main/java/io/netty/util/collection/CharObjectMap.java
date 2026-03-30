package io.netty.util.collection;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface CharObjectMap<V> extends Map<Character, V> {

    public interface PrimitiveEntry<V> {
        char key();

        void setValue(V v11);

        V value();
    }

    boolean containsKey(char c11);

    Iterable<PrimitiveEntry<V>> entries();

    V get(char c11);

    V put(char c11, V v11);

    V remove(char c11);
}
