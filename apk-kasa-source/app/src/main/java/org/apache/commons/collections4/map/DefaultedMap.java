package org.apache.commons.collections4.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.collections4.functors.ConstantTransformer;
import org.apache.commons.collections4.functors.FactoryTransformer;
import zg0.d0;
import zg0.h;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultedMap<K, V> extends d<K, V> implements Serializable {
    private static final long serialVersionUID = 19698628745827L;
    private final d0<? super K, ? extends V> value;

    public DefaultedMap(V v11) {
        this(ConstantTransformer.constantTransformer(v11));
    }

    public static <K, V> DefaultedMap<K, V> defaultedMap(Map<K, V> map, V v11) {
        return new DefaultedMap<>(map, ConstantTransformer.constantTransformer(v11));
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.map = (Map) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.map);
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public V get(Object obj) {
        V v11 = this.map.get(obj);
        return (v11 != null || this.map.containsKey(obj)) ? v11 : this.value.transform(obj);
    }

    public DefaultedMap(d0<? super K, ? extends V> d0Var) {
        this(new HashMap(), d0Var);
    }

    public static <K, V> DefaultedMap<K, V> defaultedMap(Map<K, V> map, h<? extends V> hVar) {
        if (hVar != null) {
            return new DefaultedMap<>(map, FactoryTransformer.factoryTransformer(hVar));
        }
        throw new IllegalArgumentException("Factory must not be null");
    }

    protected DefaultedMap(Map<K, V> map, d0<? super K, ? extends V> d0Var) {
        super(map);
        if (d0Var != null) {
            this.value = d0Var;
            return;
        }
        throw new NullPointerException("Transformer must not be null.");
    }

    public static <K, V> Map<K, V> defaultedMap(Map<K, V> map, d0<? super K, ? extends V> d0Var) {
        if (d0Var != null) {
            return new DefaultedMap(map, d0Var);
        }
        throw new IllegalArgumentException("Transformer must not be null");
    }
}
