package org.apache.commons.collections4.multimap;

import java.util.Iterator;
import java.util.Map;
import zg0.d0;
import zg0.e;
import zg0.i;
import zg0.s;

/* JADX INFO: loaded from: classes8.dex */
public class TransformedMultiValuedMap<K, V> extends AbstractMultiValuedMapDecorator<K, V> {
    private static final long serialVersionUID = 20150612;
    private final d0<? super K, ? extends K> keyTransformer;
    private final d0<? super V, ? extends V> valueTransformer;

    protected TransformedMultiValuedMap(s<K, V> sVar, d0<? super K, ? extends K> d0Var, d0<? super V, ? extends V> d0Var2) {
        super(sVar);
        this.keyTransformer = d0Var;
        this.valueTransformer = d0Var2;
    }

    public static <K, V> TransformedMultiValuedMap<K, V> transformedMap(s<K, V> sVar, d0<? super K, ? extends K> d0Var, d0<? super V, ? extends V> d0Var2) {
        TransformedMultiValuedMap<K, V> transformedMultiValuedMap = new TransformedMultiValuedMap<>(sVar, d0Var, d0Var2);
        if (!sVar.isEmpty()) {
            ArrayListValuedHashMap arrayListValuedHashMap = new ArrayListValuedHashMap(sVar);
            transformedMultiValuedMap.clear();
            transformedMultiValuedMap.putAll(arrayListValuedHashMap);
        }
        return transformedMultiValuedMap;
    }

    public static <K, V> TransformedMultiValuedMap<K, V> transformingMap(s<K, V> sVar, d0<? super K, ? extends K> d0Var, d0<? super V, ? extends V> d0Var2) {
        return new TransformedMultiValuedMap<>(sVar, d0Var, d0Var2);
    }

    @Override // org.apache.commons.collections4.multimap.AbstractMultiValuedMapDecorator, zg0.s
    public boolean put(K k11, V v11) {
        return decorated().put(transformKey(k11), transformValue(v11));
    }

    @Override // org.apache.commons.collections4.multimap.AbstractMultiValuedMapDecorator, zg0.s
    public boolean putAll(K k11, Iterable<? extends V> iterable) {
        if (iterable == null) {
            throw new NullPointerException("Values must not be null.");
        }
        Iterator<E> it = i.a(iterable).b(this.valueTransformer).iterator();
        return it.hasNext() && e.b(decorated().get(transformKey(k11)), it);
    }

    protected K transformKey(K k11) {
        d0<? super K, ? extends K> d0Var = this.keyTransformer;
        return d0Var == null ? k11 : d0Var.transform(k11);
    }

    protected V transformValue(V v11) {
        d0<? super V, ? extends V> d0Var = this.valueTransformer;
        return d0Var == null ? v11 : d0Var.transform(v11);
    }

    @Override // org.apache.commons.collections4.multimap.AbstractMultiValuedMapDecorator, zg0.s
    public boolean putAll(Map<? extends K, ? extends V> map) {
        if (map != null) {
            boolean zPut = false;
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                zPut |= put(entry.getKey(), entry.getValue());
            }
            return zPut;
        }
        throw new NullPointerException("Map must not be null.");
    }

    @Override // org.apache.commons.collections4.multimap.AbstractMultiValuedMapDecorator, zg0.s
    public boolean putAll(s<? extends K, ? extends V> sVar) {
        if (sVar != null) {
            boolean zPut = false;
            for (Map.Entry<? extends K, ? extends V> entry : sVar.entries()) {
                zPut |= put(entry.getKey(), entry.getValue());
            }
            return zPut;
        }
        throw new NullPointerException("Map must not be null.");
    }
}
