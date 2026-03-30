package org.apache.commons.collections4.splitmap;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import org.apache.commons.collections4.map.LinkedMap;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedSplitMap<J, K, U, V> extends a<K, V> implements Serializable {
    private static final long serialVersionUID = 5966875321133456994L;
    private final d0<? super J, ? extends K> keyTransformer;
    private final d0<? super U, ? extends V> valueTransformer;

    protected TransformedSplitMap(Map<K, V> map, d0<? super J, ? extends K> d0Var, d0<? super U, ? extends V> d0Var2) {
        super(map);
        if (d0Var == null) {
            throw new NullPointerException("KeyTransformer must not be null.");
        }
        this.keyTransformer = d0Var;
        if (d0Var2 == null) {
            throw new NullPointerException("ValueTransformer must not be null.");
        }
        this.valueTransformer = d0Var2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.map = (Map) objectInputStream.readObject();
    }

    public static <J, K, U, V> TransformedSplitMap<J, K, U, V> transformingMap(Map<K, V> map, d0<? super J, ? extends K> d0Var, d0<? super U, ? extends V> d0Var2) {
        return new TransformedSplitMap<>(map, d0Var, d0Var2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(decorated());
    }

    protected V checkSetValue(U u11) {
        return this.valueTransformer.transform(u11);
    }

    public void clear() {
        decorated().clear();
    }

    public V put(J j11, U u11) {
        return decorated().put(transformKey(j11), transformValue(u11));
    }

    public void putAll(Map<? extends J, ? extends U> map) {
        decorated().putAll(transformMap(map));
    }

    protected K transformKey(J j11) {
        return this.keyTransformer.transform(j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected Map<K, V> transformMap(Map<? extends J, ? extends U> map) {
        if (map.isEmpty()) {
            return map;
        }
        LinkedMap linkedMap = new LinkedMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            linkedMap.put(transformKey(entry.getKey()), transformValue(entry.getValue()));
        }
        return linkedMap;
    }

    protected V transformValue(U u11) {
        return this.valueTransformer.transform(u11);
    }
}
