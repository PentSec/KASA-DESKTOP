package org.apache.commons.collections4.map;

import zg0.v;
import zg0.w;

/* JADX INFO: compiled from: AbstractOrderedMapDecorator.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e<K, V> extends d<K, V> implements v<K, V> {
    protected e() {
    }

    @Override // zg0.v, java.util.SortedMap
    public K firstKey() {
        return decorated().firstKey();
    }

    @Override // zg0.v, java.util.SortedMap
    public K lastKey() {
        return decorated().lastKey();
    }

    @Override // zg0.v
    public K nextKey(K k11) {
        return decorated().nextKey(k11);
    }

    @Override // zg0.v
    public K previousKey(K k11) {
        return decorated().previousKey(k11);
    }

    public e(v<K, V> vVar) {
        super(vVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.map.d
    public v<K, V> decorated() {
        return (v) super.decorated();
    }

    @Override // org.apache.commons.collections4.map.b, zg0.j
    public w<K, V> mapIterator() {
        return decorated().mapIterator();
    }
}
