package org.apache.commons.collections4.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicatedMap<K, V> extends AbstractInputCheckedMapDecorator<K, V> implements Serializable {
    private static final long serialVersionUID = 7412622456128415156L;
    protected final x<? super K> keyPredicate;
    protected final x<? super V> valuePredicate;

    protected PredicatedMap(Map<K, V> map, x<? super K> xVar, x<? super V> xVar2) {
        super(map);
        this.keyPredicate = xVar;
        this.valuePredicate = xVar2;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            validate(entry.getKey(), entry.getValue());
        }
    }

    public static <K, V> PredicatedMap<K, V> predicatedMap(Map<K, V> map, x<? super K> xVar, x<? super V> xVar2) {
        return new PredicatedMap<>(map, xVar, xVar2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.map = (Map) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.map);
    }

    @Override // org.apache.commons.collections4.map.AbstractInputCheckedMapDecorator
    protected V checkSetValue(V v11) {
        if (this.valuePredicate.evaluate(v11)) {
            return v11;
        }
        throw new IllegalArgumentException("Cannot set value - Predicate rejected it");
    }

    @Override // org.apache.commons.collections4.map.AbstractInputCheckedMapDecorator, org.apache.commons.collections4.map.d, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // org.apache.commons.collections4.map.AbstractInputCheckedMapDecorator
    protected boolean isSetValueChecking() {
        return this.valuePredicate != null;
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public V put(K k11, V v11) {
        validate(k11, v11);
        return this.map.put(k11, v11);
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            validate(entry.getKey(), entry.getValue());
        }
        super.putAll(map);
    }

    protected void validate(K k11, V v11) {
        x<? super K> xVar = this.keyPredicate;
        if (xVar != null && !xVar.evaluate(k11)) {
            throw new IllegalArgumentException("Cannot add key - Predicate rejected it");
        }
        x<? super V> xVar2 = this.valuePredicate;
        if (xVar2 != null && !xVar2.evaluate(v11)) {
            throw new IllegalArgumentException("Cannot add value - Predicate rejected it");
        }
    }
}
