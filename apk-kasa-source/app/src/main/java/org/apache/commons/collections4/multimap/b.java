package org.apache.commons.collections4.multimap;

import ah0.l;
import ah0.n;
import ah0.q;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections4.multiset.UnmodifiableMultiSet;
import org.apache.commons.collections4.multiset.b;
import zg0.d0;
import zg0.m;
import zg0.p;
import zg0.r;
import zg0.s;

/* JADX INFO: compiled from: AbstractMultiValuedMap.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b<K, V> implements s<K, V> {
    private transient b<K, V>.C0649b asMapView;
    private transient b<K, V>.c entryValuesView;
    private transient r<K> keysMultiSetView;
    private transient Map<K, Collection<V>> map;
    private transient Collection<V> valuesView;

    /* JADX INFO: renamed from: org.apache.commons.collections4.multimap.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
    private class C0649b extends AbstractMap<K, Collection<V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final transient Map<K, Collection<V>> f84464a;

        /* JADX INFO: renamed from: org.apache.commons.collections4.multimap.b$b$a */
        /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
        class a extends AbstractSet<Map.Entry<K, Collection<V>>> {
            a() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                C0649b.this.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C0649b.this.f84464a.entrySet().contains(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                C0649b c0649b = C0649b.this;
                return c0649b.new C0650b(c0649b.f84464a.entrySet().iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                b.this.remove(((Map.Entry) obj).getKey());
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return C0649b.this.size();
            }
        }

        /* JADX INFO: renamed from: org.apache.commons.collections4.multimap.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
        class C0650b extends ah0.c<Map.Entry<K, Collection<V>>> {
            C0650b(Iterator<Map.Entry<K, Collection<V>>> it) {
                super(it);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // ah0.c, java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Object key = ((Map.Entry) super.next()).getKey();
                return new org.apache.commons.collections4.keyvalue.e(key, b.this.wrappedCollection(key));
            }
        }

        C0649b(Map<K, Collection<V>> map) {
            this.f84464a = map;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            if (this.f84464a.get(obj) == null) {
                return null;
            }
            return b.this.wrappedCollection(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            Collection<V> collectionRemove = this.f84464a.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionCreateCollection = b.this.createCollection();
            collectionCreateCollection.addAll(collectionRemove);
            collectionRemove.clear();
            return collectionCreateCollection;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            b.this.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f84464a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, Collection<V>>> entrySet() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f84464a.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f84464a.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return b.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f84464a.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f84464a.toString();
        }
    }

    /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
    private class c extends AbstractCollection<Map.Entry<K, V>> {

        /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
        class a extends n<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final Collection<K> f84469e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final Iterator<K> f84470f;

            /* JADX INFO: renamed from: org.apache.commons.collections4.multimap.b$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
            class C0651a implements d0<V, Map.Entry<K, V>> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f84472a;

                C0651a(Object obj) {
                    this.f84472a = obj;
                }

                @Override // zg0.d0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> transform(V v11) {
                    return new e(this.f84472a, v11);
                }
            }

            a() {
                ArrayList arrayList = new ArrayList(b.this.getMap().keySet());
                this.f84469e = arrayList;
                this.f84470f = arrayList.iterator();
            }

            @Override // ah0.n
            protected Iterator<? extends Map.Entry<K, V>> a(int i11) {
                if (!this.f84470f.hasNext()) {
                    return null;
                }
                K next = this.f84470f.next();
                return new q(new h(next), new C0651a(next));
            }
        }

        private c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return b.this.size();
        }
    }

    /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
    private class d extends org.apache.commons.collections4.multiset.b<K> {

        /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
        private final class a implements d0<Map.Entry<K, Collection<V>>, r.a<K>> {

            /* JADX INFO: renamed from: org.apache.commons.collections4.multimap.b$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
            class C0652a extends b.AbstractC0654b<K> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f84476a;

                C0652a(Map.Entry entry) {
                    this.f84476a = entry;
                }

                @Override // zg0.r.a
                public int getCount() {
                    return ((Collection) this.f84476a.getValue()).size();
                }

                @Override // zg0.r.a
                public K getElement() {
                    return (K) this.f84476a.getKey();
                }
            }

            private a() {
            }

            @Override // zg0.d0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public r.a<K> transform(Map.Entry<K, Collection<V>> entry) {
                return new C0652a(entry);
            }
        }

        private d() {
        }

        @Override // org.apache.commons.collections4.multiset.b, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return b.this.getMap().containsKey(obj);
        }

        @Override // org.apache.commons.collections4.multiset.b
        protected Iterator<r.a<K>> createEntrySetIterator() {
            return m.e(b.this.map.entrySet().iterator(), new a());
        }

        @Override // org.apache.commons.collections4.multiset.b, zg0.r
        public int getCount(Object obj) {
            Collection<V> collection = b.this.getMap().get(obj);
            if (collection != null) {
                return collection.size();
            }
            return 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return b.this.getMap().isEmpty();
        }

        @Override // org.apache.commons.collections4.multiset.b, java.util.AbstractCollection, java.util.Collection, zg0.r
        public int size() {
            return b.this.size();
        }

        @Override // org.apache.commons.collections4.multiset.b
        protected int uniqueElements() {
            return b.this.getMap().size();
        }
    }

    /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
    private class e extends org.apache.commons.collections4.keyvalue.b<K, V> {
        public e(K k11, V v11) {
            super(k11, v11);
        }

        @Override // org.apache.commons.collections4.keyvalue.b, org.apache.commons.collections4.keyvalue.a, java.util.Map.Entry
        public V setValue(V v11) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
    private class f implements p<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<Map.Entry<K, V>> f84479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map.Entry<K, V> f84480b = null;

        public f() {
            this.f84479a = b.this.entries().iterator();
        }

        @Override // zg0.p
        public V getValue() {
            Map.Entry<K, V> entry = this.f84480b;
            if (entry != null) {
                return entry.getValue();
            }
            throw new IllegalStateException();
        }

        @Override // zg0.p, java.util.Iterator
        public boolean hasNext() {
            return this.f84479a.hasNext();
        }

        @Override // zg0.p, java.util.Iterator
        public K next() {
            Map.Entry<K, V> next = this.f84479a.next();
            this.f84480b = next;
            return next.getKey();
        }

        @Override // zg0.p, java.util.Iterator
        public void remove() {
            this.f84479a.remove();
        }
    }

    /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
    private class g extends AbstractCollection<V> {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            b.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            l lVar = new l();
            Iterator<K> it = b.this.keySet().iterator();
            while (it.hasNext()) {
                lVar.a(new h(it.next()));
            }
            return lVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return b.this.size();
        }
    }

    /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
    private class h implements Iterator<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f84483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Collection<V> f84484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Iterator<V> f84485c;

        public h(Object obj) {
            this.f84483a = obj;
            Collection<V> collection = b.this.getMap().get(obj);
            this.f84484b = collection;
            this.f84485c = collection.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84485c.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return this.f84485c.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f84485c.remove();
            if (this.f84484b.isEmpty()) {
                b.this.remove(this.f84483a);
            }
        }
    }

    protected b() {
    }

    @Override // zg0.s
    public Map<K, Collection<V>> asMap() {
        b<K, V>.C0649b c0649b = this.asMapView;
        if (c0649b != null) {
            return c0649b;
        }
        b<K, V>.C0649b c0649b2 = new C0649b(this.map);
        this.asMapView = c0649b2;
        return c0649b2;
    }

    @Override // zg0.s
    public void clear() {
        getMap().clear();
    }

    @Override // zg0.s
    public boolean containsKey(Object obj) {
        return getMap().containsKey(obj);
    }

    @Override // zg0.s
    public boolean containsMapping(Object obj, Object obj2) {
        Collection<V> collection = getMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    @Override // zg0.s
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    protected abstract Collection<V> createCollection();

    /* JADX WARN: Multi-variable type inference failed */
    protected void doReadObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            Collection collection = get(objectInputStream.readObject());
            int i13 = objectInputStream.readInt();
            for (int i14 = 0; i14 < i13; i14++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    protected void doWriteObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.map.size());
        for (Map.Entry<K, Collection<V>> entry : this.map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(entry.getValue().size());
            Iterator<V> it = entry.getValue().iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    @Override // zg0.s
    public Collection<Map.Entry<K, V>> entries() {
        b<K, V>.c cVar = this.entryValuesView;
        if (cVar != null) {
            return cVar;
        }
        b<K, V>.c cVar2 = new c();
        this.entryValuesView = cVar2;
        return cVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return asMap().equals(((s) obj).asMap());
        }
        return false;
    }

    @Override // zg0.s
    public Collection<V> get(K k11) {
        return wrappedCollection(k11);
    }

    protected Map<K, ? extends Collection<V>> getMap() {
        return this.map;
    }

    public int hashCode() {
        return getMap().hashCode();
    }

    @Override // zg0.s
    public boolean isEmpty() {
        return getMap().isEmpty();
    }

    @Override // zg0.s
    public Set<K> keySet() {
        return getMap().keySet();
    }

    @Override // zg0.s
    public r<K> keys() {
        if (this.keysMultiSetView == null) {
            this.keysMultiSetView = UnmodifiableMultiSet.unmodifiableMultiSet(new d());
        }
        return this.keysMultiSetView;
    }

    @Override // zg0.s
    public p<K, V> mapIterator() {
        return size() == 0 ? ah0.h.a() : new f();
    }

    @Override // zg0.s
    public boolean put(K k11, V v11) {
        Collection<V> collection = getMap().get(k11);
        if (collection != null) {
            return collection.add(v11);
        }
        Collection<V> collectionCreateCollection = createCollection();
        if (!collectionCreateCollection.add(v11)) {
            return false;
        }
        this.map.put(k11, collectionCreateCollection);
        return true;
    }

    @Override // zg0.s
    public boolean putAll(Map<? extends K, ? extends V> map) {
        if (map == null) {
            throw new NullPointerException("Map must not be null.");
        }
        boolean zPut = false;
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }

    @Override // zg0.s
    public Collection<V> remove(Object obj) {
        return zg0.e.d(getMap().remove(obj));
    }

    @Override // zg0.s
    public boolean removeMapping(Object obj, Object obj2) {
        Collection<V> collection = getMap().get(obj);
        if (collection == null) {
            return false;
        }
        boolean zRemove = collection.remove(obj2);
        if (collection.isEmpty()) {
            getMap().remove(obj);
        }
        return zRemove;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void setMap(Map<K, ? extends Collection<V>> map) {
        this.map = map;
    }

    @Override // zg0.s
    public int size() {
        Iterator<? extends Collection<V>> it = getMap().values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    public String toString() {
        return getMap().toString();
    }

    @Override // zg0.s
    public Collection<V> values() {
        Collection<V> collection = this.valuesView;
        if (collection != null) {
            return collection;
        }
        g gVar = new g();
        this.valuesView = gVar;
        return gVar;
    }

    Collection<V> wrappedCollection(K k11) {
        return new i(k11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected b(Map<K, ? extends Collection<V>> map) {
        if (map == 0) {
            throw new NullPointerException("Map must not be null.");
        }
        this.map = map;
    }

    /* JADX INFO: compiled from: AbstractMultiValuedMap.java */
    class i implements Collection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final K f84487a;

        public i(K k11) {
            this.f84487a = k11;
        }

        protected Collection<V> a() {
            return b.this.getMap().get(this.f84487a);
        }

        @Override // java.util.Collection
        public boolean add(V v11) {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                collectionA = b.this.createCollection();
                b.this.map.put(this.f84487a, collectionA);
            }
            return collectionA.add(v11);
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                collectionA = b.this.createCollection();
                b.this.map.put(this.f84487a, collectionA);
            }
            return collectionA.addAll(collection);
        }

        @Override // java.util.Collection
        public void clear() {
            Collection<V> collectionA = a();
            if (collectionA != null) {
                collectionA.clear();
                b.this.remove(this.f84487a);
            }
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                return false;
            }
            return collectionA.contains(obj);
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                return false;
            }
            return collectionA.containsAll(collection);
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                return true;
            }
            return collectionA.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return a() == null ? m.f93850a : new h(this.f84487a);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                return false;
            }
            boolean zRemove = collectionA.remove(obj);
            if (collectionA.isEmpty()) {
                b.this.remove(this.f84487a);
            }
            return zRemove;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                return false;
            }
            boolean zRemoveAll = collectionA.removeAll(collection);
            if (collectionA.isEmpty()) {
                b.this.remove(this.f84487a);
            }
            return zRemoveAll;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                return false;
            }
            boolean zRetainAll = collectionA.retainAll(collection);
            if (collectionA.isEmpty()) {
                b.this.remove(this.f84487a);
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public int size() {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                return 0;
            }
            return collectionA.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            Collection<V> collectionA = a();
            return collectionA == null ? zg0.e.f93840a.toArray() : collectionA.toArray();
        }

        public String toString() {
            Collection<V> collectionA = a();
            return collectionA == null ? zg0.e.f93840a.toString() : collectionA.toString();
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            Collection<V> collectionA = a();
            if (collectionA == null) {
                return (T[]) zg0.e.f93840a.toArray(tArr);
            }
            return (T[]) collectionA.toArray(tArr);
        }
    }

    @Override // zg0.s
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

    @Override // zg0.s
    public boolean putAll(K k11, Iterable<? extends V> iterable) {
        if (iterable != null) {
            if (iterable instanceof Collection) {
                Collection<? extends V> collection = (Collection) iterable;
                return !collection.isEmpty() && get(k11).addAll(collection);
            }
            Iterator<? extends V> it = iterable.iterator();
            return it.hasNext() && zg0.e.b(get(k11), it);
        }
        throw new NullPointerException("Values must not be null.");
    }
}
