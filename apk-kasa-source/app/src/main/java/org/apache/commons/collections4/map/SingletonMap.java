package org.apache.commons.collections4.map;

import ah0.p;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.commons.collections4.keyvalue.TiedMapEntry;
import zg0.k;
import zg0.n;
import zg0.v;
import zg0.w;
import zg0.y;

/* JADX INFO: loaded from: classes8.dex */
public class SingletonMap<K, V> implements v<K, V>, k, n<K, V>, Serializable, Cloneable {
    private static final long serialVersionUID = -8931271118676803261L;
    private final K key;
    private V value;

    static class SingletonValues<V> extends AbstractSet<V> implements Serializable {
        private static final long serialVersionUID = -3689524741863047872L;
        private final SingletonMap<?, V> parent;

        SingletonValues(SingletonMap<?, V> singletonMap) {
            this.parent = singletonMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.parent.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new p(this.parent.getValue(), false);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return 1;
        }
    }

    static class a<K, V> implements w<K, V>, y<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SingletonMap<K, V> f84433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f84434b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f84435c = false;

        a(SingletonMap<K, V> singletonMap) {
            this.f84433a = singletonMap;
        }

        public K a() {
            if (this.f84435c) {
                return this.f84433a.getKey();
            }
            throw new IllegalStateException("getKey() can only be called after next() and before remove()");
        }

        @Override // zg0.p
        public V getValue() {
            if (this.f84435c) {
                return this.f84433a.getValue();
            }
            throw new IllegalStateException("getValue() can only be called after next() and before remove()");
        }

        @Override // zg0.p, java.util.Iterator
        public boolean hasNext() {
            return this.f84434b;
        }

        @Override // zg0.p, java.util.Iterator
        public K next() {
            if (!this.f84434b) {
                throw new NoSuchElementException("No next() entry in the iteration");
            }
            this.f84434b = false;
            this.f84435c = true;
            return this.f84433a.getKey();
        }

        @Override // zg0.p, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public String toString() {
            if (this.f84434b) {
                return "Iterator[]";
            }
            return "Iterator[" + a() + "=" + getValue() + "]";
        }
    }

    public SingletonMap() {
        this.key = null;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return isEqualKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return isEqualValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return Collections.singleton(new TiedMapEntry(this, getKey()));
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (map.size() != 1) {
            return false;
        }
        Map.Entry<K, V> next = map.entrySet().iterator().next();
        return isEqualKey(next.getKey()) && isEqualValue(next.getValue());
    }

    @Override // zg0.v, java.util.SortedMap
    public K firstKey() {
        return getKey();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        if (isEqualKey(obj)) {
            return this.value;
        }
        return null;
    }

    @Override // zg0.n
    public K getKey() {
        return this.key;
    }

    @Override // zg0.n
    public V getValue() {
        return this.value;
    }

    @Override // java.util.Map
    public int hashCode() {
        return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() != null ? getValue().hashCode() : 0);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return false;
    }

    protected boolean isEqualKey(Object obj) {
        return obj == null ? getKey() == null : obj.equals(getKey());
    }

    protected boolean isEqualValue(Object obj) {
        return obj == null ? getValue() == null : obj.equals(getValue());
    }

    public boolean isFull() {
        return true;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return Collections.singleton(this.key);
    }

    @Override // zg0.v, java.util.SortedMap
    public K lastKey() {
        return getKey();
    }

    public int maxSize() {
        return 1;
    }

    @Override // zg0.v
    public K nextKey(K k11) {
        return null;
    }

    @Override // zg0.v
    public K previousKey(K k11) {
        return null;
    }

    @Override // java.util.Map
    public V put(K k11, V v11) {
        if (isEqualKey(k11)) {
            return setValue(v11);
        }
        throw new IllegalArgumentException("Cannot put new key/value pair - Map is fixed size singleton");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        int size = map.size();
        if (size != 0) {
            if (size != 1) {
                throw new IllegalArgumentException("The map size must be 0 or 1");
            }
            Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
            put(next.getKey(), next.getValue());
        }
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public V setValue(V v11) {
        V v12 = this.value;
        this.value = v11;
        return v12;
    }

    @Override // java.util.Map
    public int size() {
        return 1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append('{');
        sb2.append(getKey() == this ? "(this Map)" : getKey());
        sb2.append('=');
        sb2.append(getValue() != this ? getValue() : "(this Map)");
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return new SingletonValues(this);
    }

    public SingletonMap<K, V> clone() {
        try {
            return (SingletonMap) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // zg0.v, zg0.j
    public w<K, V> mapIterator() {
        return new a(this);
    }

    public SingletonMap(K k11, V v11) {
        this.key = k11;
        this.value = v11;
    }

    public SingletonMap(n<K, V> nVar) {
        this.key = nVar.getKey();
        this.value = nVar.getValue();
    }

    public SingletonMap(Map.Entry<? extends K, ? extends V> entry) {
        this.key = entry.getKey();
        this.value = entry.getValue();
    }

    public SingletonMap(Map<? extends K, ? extends V> map) {
        if (map.size() == 1) {
            Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
            this.key = next.getKey();
            this.value = next.getValue();
            return;
        }
        throw new IllegalArgumentException("The map size must be 1");
    }
}
