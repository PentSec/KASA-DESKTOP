package org.apache.commons.collections4.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import org.apache.commons.collections4.functors.FactoryTransformer;
import zg0.d0;
import zg0.h;

/* JADX INFO: loaded from: classes8.dex */
public class LazyMap<K, V> extends d<K, V> implements Serializable {
    private static final long serialVersionUID = 7990956402564206740L;
    protected final d0<? super K, ? extends V> factory;

    protected LazyMap(Map<K, V> map, h<? extends V> hVar) {
        super(map);
        if (hVar == null) {
            throw new NullPointerException("Factory must not be null");
        }
        this.factory = FactoryTransformer.factoryTransformer(hVar);
    }

    public static <K, V> LazyMap<K, V> lazyMap(Map<K, V> map, h<? extends V> hVar) {
        return new LazyMap<>(map, hVar);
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
        if (this.map.containsKey(obj)) {
            return this.map.get(obj);
        }
        V vTransform = this.factory.transform(obj);
        this.map.put(obj, vTransform);
        return vTransform;
    }

    public static <V, K> LazyMap<K, V> lazyMap(Map<K, V> map, d0<? super K, ? extends V> d0Var) {
        return new LazyMap<>(map, d0Var);
    }

    protected LazyMap(Map<K, V> map, d0<? super K, ? extends V> d0Var) {
        super(map);
        if (d0Var != null) {
            this.factory = d0Var;
            return;
        }
        throw new NullPointerException("Factory must not be null");
    }
}
