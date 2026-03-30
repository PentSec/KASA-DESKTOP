package org.apache.commons.collections4.map;

import ah0.o;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import zg0.v;
import zg0.w;

/* JADX INFO: compiled from: AbstractSortedMapDecorator.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class f<K, V> extends d<K, V> implements SortedMap, v {

    /* JADX INFO: compiled from: AbstractSortedMapDecorator.java */
    protected static class a<K, V> extends g<K, V> implements w<K, V> {
        protected a(Set<Map.Entry<K, V>> set) {
            super(set);
        }

        @Override // org.apache.commons.collections4.map.g
        public synchronized void c() {
            super.c();
            this.f84457b = new o(this.f84457b);
        }
    }

    protected f() {
    }

    public Comparator<? super K> comparator() {
        return decorated().comparator();
    }

    public K firstKey() {
        return decorated().firstKey();
    }

    public SortedMap<K, V> headMap(K k11) {
        return decorated().headMap(k11);
    }

    public K lastKey() {
        return decorated().lastKey();
    }

    public K nextKey(K k11) {
        Iterator<K> it = tailMap(k11).keySet().iterator();
        it.next();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public K previousKey(K k11) {
        SortedMap<K, V> sortedMapHeadMap = headMap(k11);
        if (sortedMapHeadMap.isEmpty()) {
            return null;
        }
        return sortedMapHeadMap.lastKey();
    }

    public SortedMap<K, V> subMap(K k11, K k12) {
        return decorated().subMap(k11, k12);
    }

    public SortedMap<K, V> tailMap(K k11) {
        return decorated().tailMap(k11);
    }

    public f(SortedMap<K, V> sortedMap) {
        super(sortedMap);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.map.d
    public SortedMap<K, V> decorated() {
        return (SortedMap) super.decorated();
    }

    @Override // org.apache.commons.collections4.map.b, zg0.j
    public w<K, V> mapIterator() {
        return new a(entrySet());
    }
}
