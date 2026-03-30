package org.apache.commons.collections4.bidimap;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections4.collection.AbstractCollectionDecorator;
import zg0.p;
import zg0.y;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractDualBidiMap<K, V> implements zg0.b<K, V> {
    transient Set<Map.Entry<K, V>> entrySet;
    transient zg0.b<V, K> inverseBidiMap;
    transient Set<K> keySet;
    transient Map<K, V> normalMap;
    transient Map<V, K> reverseMap;
    transient Set<V> values;

    protected static class EntrySet<K, V> extends View<K, V, Map.Entry<K, V>> implements Set<Map.Entry<K, V>> {
        private static final long serialVersionUID = 4040410962603292348L;

        protected EntrySet(AbstractDualBidiMap<K, V> abstractDualBidiMap) {
            super(abstractDualBidiMap.normalMap.entrySet(), abstractDualBidiMap);
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable, zg0.a
        public Iterator<Map.Entry<K, V>> iterator() {
            return this.parent.createEntrySetIterator(super.iterator());
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            if (this.parent.containsKey(key)) {
                V v11 = this.parent.normalMap.get(key);
                Object value = entry.getValue();
                if (v11 != null ? v11.equals(value) : value == null) {
                    this.parent.normalMap.remove(key);
                    this.parent.reverseMap.remove(v11);
                    return true;
                }
            }
            return false;
        }
    }

    protected static class KeySet<K> extends View<K, Object, K> implements Set<K> {
        private static final long serialVersionUID = -7107935777385040694L;

        protected KeySet(AbstractDualBidiMap<K, ?> abstractDualBidiMap) {
            super(abstractDualBidiMap.normalMap.keySet(), abstractDualBidiMap);
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.parent.normalMap.containsKey(obj);
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable, zg0.a
        public Iterator<K> iterator() {
            return this.parent.createKeySetIterator(super.iterator());
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
        public boolean remove(Object obj) {
            if (!this.parent.normalMap.containsKey(obj)) {
                return false;
            }
            this.parent.reverseMap.remove(this.parent.normalMap.remove(obj));
            return true;
        }
    }

    protected static class Values<V> extends View<Object, V, V> implements Set<V> {
        private static final long serialVersionUID = 4023777119829639864L;

        protected Values(AbstractDualBidiMap<?, V> abstractDualBidiMap) {
            super(abstractDualBidiMap.normalMap.values(), abstractDualBidiMap);
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.parent.reverseMap.containsKey(obj);
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable, zg0.a
        public Iterator<V> iterator() {
            return this.parent.createValuesIterator(super.iterator());
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
        public boolean remove(Object obj) {
            if (!this.parent.reverseMap.containsKey(obj)) {
                return false;
            }
            this.parent.normalMap.remove(this.parent.reverseMap.remove(obj));
            return true;
        }
    }

    protected static abstract class View<K, V, E> extends AbstractCollectionDecorator<E> {
        private static final long serialVersionUID = 4621510560119690639L;
        protected final AbstractDualBidiMap<K, V> parent;

        protected View(Collection<E> collection, AbstractDualBidiMap<K, V> abstractDualBidiMap) {
            super(collection);
            this.parent = abstractDualBidiMap;
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection
        public void clear() {
            this.parent.clear();
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            return obj == this || decorated().equals(obj);
        }

        @Override // java.util.Collection
        public int hashCode() {
            return decorated().hashCode();
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, zg0.a
        public boolean removeAll(Collection<?> collection) {
            boolean zRemove = false;
            if (!this.parent.isEmpty() && !collection.isEmpty()) {
                Iterator<?> it = collection.iterator();
                while (it.hasNext()) {
                    zRemove |= remove(it.next());
                }
            }
            return zRemove;
        }

        @Override // org.apache.commons.collections4.collection.AbstractCollectionDecorator, java.util.Collection, zg0.a
        public boolean retainAll(Collection<?> collection) {
            boolean z11 = false;
            if (this.parent.isEmpty()) {
                return false;
            }
            if (collection.isEmpty()) {
                this.parent.clear();
                return true;
            }
            Iterator<E> it = iterator();
            while (it.hasNext()) {
                if (!collection.contains(it.next())) {
                    it.remove();
                    z11 = true;
                }
            }
            return z11;
        }
    }

    protected static class a<K, V> implements p<K, V>, y<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final AbstractDualBidiMap<K, V> f84300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected Iterator<Map.Entry<K, V>> f84301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected Map.Entry<K, V> f84302c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected boolean f84303d = false;

        protected a(AbstractDualBidiMap<K, V> abstractDualBidiMap) {
            this.f84300a = abstractDualBidiMap;
            this.f84301b = abstractDualBidiMap.normalMap.entrySet().iterator();
        }

        public K a() {
            Map.Entry<K, V> entry = this.f84302c;
            if (entry != null) {
                return entry.getKey();
            }
            throw new IllegalStateException("Iterator getKey() can only be called after next() and before remove()");
        }

        @Override // zg0.p
        public V getValue() {
            Map.Entry<K, V> entry = this.f84302c;
            if (entry != null) {
                return entry.getValue();
            }
            throw new IllegalStateException("Iterator getValue() can only be called after next() and before remove()");
        }

        @Override // zg0.p, java.util.Iterator
        public boolean hasNext() {
            return this.f84301b.hasNext();
        }

        @Override // zg0.p, java.util.Iterator
        public K next() {
            Map.Entry<K, V> next = this.f84301b.next();
            this.f84302c = next;
            this.f84303d = true;
            return next.getKey();
        }

        @Override // zg0.p, java.util.Iterator
        public void remove() {
            if (!this.f84303d) {
                throw new IllegalStateException("Iterator remove() can only be called once after next()");
            }
            V value = this.f84302c.getValue();
            this.f84301b.remove();
            this.f84300a.reverseMap.remove(value);
            this.f84302c = null;
            this.f84303d = false;
        }

        public String toString() {
            if (this.f84302c == null) {
                return "MapIterator[]";
            }
            return "MapIterator[" + a() + "=" + getValue() + "]";
        }
    }

    protected static class b<K, V> extends ah0.c<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final AbstractDualBidiMap<K, V> f84304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected Map.Entry<K, V> f84305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected boolean f84306d;

        protected b(Iterator<Map.Entry<K, V>> it, AbstractDualBidiMap<K, V> abstractDualBidiMap) {
            super(it);
            this.f84305c = null;
            this.f84306d = false;
            this.f84304b = abstractDualBidiMap;
        }

        @Override // ah0.c, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            d dVar = new d((Map.Entry) super.next(), this.f84304b);
            this.f84305c = dVar;
            this.f84306d = true;
            return dVar;
        }

        @Override // ah0.e, java.util.Iterator
        public void remove() {
            if (!this.f84306d) {
                throw new IllegalStateException("Iterator remove() can only be called once after next()");
            }
            V value = this.f84305c.getValue();
            super.remove();
            this.f84304b.reverseMap.remove(value);
            this.f84305c = null;
            this.f84306d = false;
        }
    }

    protected static class c<K> extends ah0.c<K> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final AbstractDualBidiMap<K, ?> f84307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected K f84308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected boolean f84309d;

        protected c(Iterator<K> it, AbstractDualBidiMap<K, ?> abstractDualBidiMap) {
            super(it);
            this.f84308c = null;
            this.f84309d = false;
            this.f84307b = abstractDualBidiMap;
        }

        @Override // ah0.c, java.util.Iterator
        public K next() {
            K k11 = (K) super.next();
            this.f84308c = k11;
            this.f84309d = true;
            return k11;
        }

        @Override // ah0.e, java.util.Iterator
        public void remove() {
            if (!this.f84309d) {
                throw new IllegalStateException("Iterator remove() can only be called once after next()");
            }
            Object obj = this.f84307b.normalMap.get(this.f84308c);
            super.remove();
            this.f84307b.reverseMap.remove(obj);
            this.f84308c = null;
            this.f84309d = false;
        }
    }

    protected static class d<K, V> extends org.apache.commons.collections4.keyvalue.c<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final AbstractDualBidiMap<K, V> f84310b;

        protected d(Map.Entry<K, V> entry, AbstractDualBidiMap<K, V> abstractDualBidiMap) {
            super(entry);
            this.f84310b = abstractDualBidiMap;
        }

        @Override // org.apache.commons.collections4.keyvalue.c, java.util.Map.Entry
        public V setValue(V v11) {
            K key = getKey();
            if (this.f84310b.reverseMap.containsKey(v11) && this.f84310b.reverseMap.get(v11) != key) {
                throw new IllegalArgumentException("Cannot use setValue() when the object being set is already in the map");
            }
            this.f84310b.put(key, v11);
            return (V) super.setValue(v11);
        }
    }

    protected static class e<V> extends ah0.c<V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final AbstractDualBidiMap<Object, V> f84311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected V f84312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected boolean f84313d;

        protected e(Iterator<V> it, AbstractDualBidiMap<?, V> abstractDualBidiMap) {
            super(it);
            this.f84312c = null;
            this.f84313d = false;
            this.f84311b = abstractDualBidiMap;
        }

        @Override // ah0.c, java.util.Iterator
        public V next() {
            V v11 = (V) super.next();
            this.f84312c = v11;
            this.f84313d = true;
            return v11;
        }

        @Override // ah0.e, java.util.Iterator
        public void remove() {
            if (!this.f84313d) {
                throw new IllegalStateException("Iterator remove() can only be called once after next()");
            }
            super.remove();
            this.f84311b.reverseMap.remove(this.f84312c);
            this.f84312c = null;
            this.f84313d = false;
        }
    }

    protected AbstractDualBidiMap() {
        this.inverseBidiMap = null;
        this.keySet = null;
        this.values = null;
        this.entrySet = null;
    }

    @Override // java.util.Map
    public void clear() {
        this.normalMap.clear();
        this.reverseMap.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.normalMap.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.reverseMap.containsKey(obj);
    }

    protected abstract zg0.b<V, K> createBidiMap(Map<V, K> map, Map<K, V> map2, zg0.b<K, V> bVar);

    protected Iterator<Map.Entry<K, V>> createEntrySetIterator(Iterator<Map.Entry<K, V>> it) {
        return new b(it, this);
    }

    protected Iterator<K> createKeySetIterator(Iterator<K> it) {
        return new c(it, this);
    }

    protected Iterator<V> createValuesIterator(Iterator<V> it) {
        return new e(it, this);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new EntrySet(this);
        }
        return this.entrySet;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.normalMap.equals(obj);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return this.normalMap.get(obj);
    }

    public K getKey(Object obj) {
        return this.reverseMap.get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.normalMap.hashCode();
    }

    public zg0.b<V, K> inverseBidiMap() {
        if (this.inverseBidiMap == null) {
            this.inverseBidiMap = createBidiMap(this.reverseMap, this.normalMap, this);
        }
        return this.inverseBidiMap;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.normalMap.isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        if (this.keySet == null) {
            this.keySet = new KeySet(this);
        }
        return this.keySet;
    }

    @Override // zg0.j
    public p<K, V> mapIterator() {
        return new a(this);
    }

    @Override // java.util.Map
    public V put(K k11, V v11) {
        if (this.normalMap.containsKey(k11)) {
            this.reverseMap.remove(this.normalMap.get(k11));
        }
        if (this.reverseMap.containsKey(v11)) {
            this.normalMap.remove(this.reverseMap.get(v11));
        }
        V vPut = this.normalMap.put(k11, v11);
        this.reverseMap.put(v11, k11);
        return vPut;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        if (!this.normalMap.containsKey(obj)) {
            return null;
        }
        V vRemove = this.normalMap.remove(obj);
        this.reverseMap.remove(vRemove);
        return vRemove;
    }

    public K removeValue(Object obj) {
        if (!this.reverseMap.containsKey(obj)) {
            return null;
        }
        K kRemove = this.reverseMap.remove(obj);
        this.normalMap.remove(kRemove);
        return kRemove;
    }

    @Override // java.util.Map
    public int size() {
        return this.normalMap.size();
    }

    public String toString() {
        return this.normalMap.toString();
    }

    @Override // java.util.Map
    public Set<V> values() {
        if (this.values == null) {
            this.values = new Values(this);
        }
        return this.values;
    }

    protected AbstractDualBidiMap(Map<K, V> map, Map<V, K> map2) {
        this.inverseBidiMap = null;
        this.keySet = null;
        this.values = null;
        this.entrySet = null;
        this.normalMap = map;
        this.reverseMap = map2;
    }

    protected AbstractDualBidiMap(Map<K, V> map, Map<V, K> map2, zg0.b<V, K> bVar) {
        this.keySet = null;
        this.values = null;
        this.entrySet = null;
        this.normalMap = map;
        this.reverseMap = map2;
        this.inverseBidiMap = bVar;
    }
}
