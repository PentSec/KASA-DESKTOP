package org.apache.commons.collections4.multimap;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import zg0.a0;

/* JADX INFO: compiled from: AbstractSetValuedMap.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class c<K, V> extends b<K, V> {

    /* JADX INFO: compiled from: AbstractSetValuedMap.java */
    private class a extends b<K, V>.i implements Set<V> {
        public a(K k11) {
            super(k11);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            Set set = (Set) a();
            if (set == null) {
                return Collections.emptySet().equals(obj);
            }
            if (obj instanceof Set) {
                return a0.c(set, (Set) obj);
            }
            return false;
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return a0.b((Set) a());
        }
    }

    protected c() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.multimap.b
    public abstract Set<V> createCollection();

    @Override // org.apache.commons.collections4.multimap.b
    protected Map<K, Set<V>> getMap() {
        return super.getMap();
    }

    protected c(Map<K, ? extends Set<V>> map) {
        super(map);
    }

    @Override // org.apache.commons.collections4.multimap.b, zg0.s
    public Set<V> get(K k11) {
        return wrappedCollection((Object) k11);
    }

    @Override // org.apache.commons.collections4.multimap.b, zg0.s
    public Set<V> remove(Object obj) {
        return a0.a(getMap().remove(obj));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.commons.collections4.multimap.b
    public Set<V> wrappedCollection(K k11) {
        return new a(k11);
    }
}
