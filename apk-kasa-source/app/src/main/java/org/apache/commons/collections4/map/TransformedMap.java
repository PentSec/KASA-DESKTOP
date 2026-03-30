package org.apache.commons.collections4.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedMap<K, V> extends AbstractInputCheckedMapDecorator<K, V> implements Serializable {
    private static final long serialVersionUID = 7023152376788900464L;
    protected final d0<? super K, ? extends K> keyTransformer;
    protected final d0<? super V, ? extends V> valueTransformer;

    protected TransformedMap(Map<K, V> map, d0<? super K, ? extends K> d0Var, d0<? super V, ? extends V> d0Var2) {
        super(map);
        this.keyTransformer = d0Var;
        this.valueTransformer = d0Var2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.map = (Map) objectInputStream.readObject();
    }

    public static <K, V> TransformedMap<K, V> transformedMap(Map<K, V> map, d0<? super K, ? extends K> d0Var, d0<? super V, ? extends V> d0Var2) {
        TransformedMap<K, V> transformedMap = new TransformedMap<>(map, d0Var, d0Var2);
        if (map.size() > 0) {
            Map<K, V> mapTransformMap = transformedMap.transformMap(map);
            transformedMap.clear();
            transformedMap.decorated().putAll(mapTransformMap);
        }
        return transformedMap;
    }

    public static <K, V> TransformedMap<K, V> transformingMap(Map<K, V> map, d0<? super K, ? extends K> d0Var, d0<? super V, ? extends V> d0Var2) {
        return new TransformedMap<>(map, d0Var, d0Var2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.map);
    }

    @Override // org.apache.commons.collections4.map.AbstractInputCheckedMapDecorator
    protected V checkSetValue(V v11) {
        return this.valueTransformer.transform(v11);
    }

    @Override // org.apache.commons.collections4.map.AbstractInputCheckedMapDecorator, org.apache.commons.collections4.map.d, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // org.apache.commons.collections4.map.AbstractInputCheckedMapDecorator
    protected boolean isSetValueChecking() {
        return this.valueTransformer != null;
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public V put(K k11, V v11) {
        return decorated().put(transformKey(k11), transformValue(v11));
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        decorated().putAll(transformMap(map));
    }

    protected K transformKey(K k11) {
        d0<? super K, ? extends K> d0Var = this.keyTransformer;
        return d0Var == null ? k11 : d0Var.transform(k11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected Map<K, V> transformMap(Map<? extends K, ? extends V> map) {
        if (map.isEmpty()) {
            return map;
        }
        LinkedMap linkedMap = new LinkedMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            linkedMap.put(transformKey(entry.getKey()), transformValue(entry.getValue()));
        }
        return linkedMap;
    }

    protected V transformValue(V v11) {
        d0<? super V, ? extends V> d0Var = this.valueTransformer;
        return d0Var == null ? v11 : d0Var.transform(v11);
    }
}
