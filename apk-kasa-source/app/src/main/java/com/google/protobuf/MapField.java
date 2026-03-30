package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class MapField<K, V> implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f8844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile StorageMode f8845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c<K, V> f8846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<e0> f8847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<K, V> f8848e;

    private enum StorageMode {
        MAP,
        LIST,
        BOTH
    }

    private interface a<K, V> {
        e0 a(K k11, V v11);

        e0 b();

        void c(e0 e0Var, Map<K, V> map);
    }

    private static class b<K, V> implements a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c0<K, V> f8850a;

        public b(c0<K, V> c0Var) {
            this.f8850a = c0Var;
        }

        @Override // com.google.protobuf.MapField.a
        public e0 a(K k11, V v11) {
            return this.f8850a.newBuilderForType().N(k11).P(v11).b();
        }

        @Override // com.google.protobuf.MapField.a
        public e0 b() {
            return this.f8850a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.MapField.a
        public void c(e0 e0Var, Map<K, V> map) {
            c0 c0Var = (c0) e0Var;
            map.put(c0Var.h(), c0Var.i());
        }
    }

    private static class c<K, V> implements Map<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k0 f8851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<K, V> f8852b;

        private static class a<E> implements Collection<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k0 f8853a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Collection<E> f8854b;

            a(k0 k0Var, Collection<E> collection) {
                this.f8853a = k0Var;
                this.f8854b = collection;
            }

            @Override // java.util.Collection
            public boolean add(E e11) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public boolean addAll(Collection<? extends E> collection) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public void clear() {
                this.f8853a.a();
                this.f8854b.clear();
            }

            @Override // java.util.Collection
            public boolean contains(Object obj) {
                return this.f8854b.contains(obj);
            }

            @Override // java.util.Collection
            public boolean containsAll(Collection<?> collection) {
                return this.f8854b.containsAll(collection);
            }

            @Override // java.util.Collection
            public boolean equals(Object obj) {
                return this.f8854b.equals(obj);
            }

            @Override // java.util.Collection
            public int hashCode() {
                return this.f8854b.hashCode();
            }

            @Override // java.util.Collection
            public boolean isEmpty() {
                return this.f8854b.isEmpty();
            }

            @Override // java.util.Collection, java.lang.Iterable
            public Iterator<E> iterator() {
                return new b(this.f8853a, this.f8854b.iterator());
            }

            @Override // java.util.Collection
            public boolean remove(Object obj) {
                this.f8853a.a();
                return this.f8854b.remove(obj);
            }

            @Override // java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                this.f8853a.a();
                return this.f8854b.removeAll(collection);
            }

            @Override // java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                this.f8853a.a();
                return this.f8854b.retainAll(collection);
            }

            @Override // java.util.Collection
            public int size() {
                return this.f8854b.size();
            }

            @Override // java.util.Collection
            public Object[] toArray() {
                return this.f8854b.toArray();
            }

            public String toString() {
                return this.f8854b.toString();
            }

            @Override // java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                return (T[]) this.f8854b.toArray(tArr);
            }
        }

        private static class b<E> implements Iterator<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k0 f8855a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Iterator<E> f8856b;

            b(k0 k0Var, Iterator<E> it) {
                this.f8855a = k0Var;
                this.f8856b = it;
            }

            public boolean equals(Object obj) {
                return this.f8856b.equals(obj);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f8856b.hasNext();
            }

            public int hashCode() {
                return this.f8856b.hashCode();
            }

            @Override // java.util.Iterator
            public E next() {
                return this.f8856b.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f8855a.a();
                this.f8856b.remove();
            }

            public String toString() {
                return this.f8856b.toString();
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.MapField$c$c, reason: collision with other inner class name */
        private static class C0171c<E> implements Set<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k0 f8857a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Set<E> f8858b;

            C0171c(k0 k0Var, Set<E> set) {
                this.f8857a = k0Var;
                this.f8858b = set;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(E e11) {
                this.f8857a.a();
                return this.f8858b.add(e11);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(Collection<? extends E> collection) {
                this.f8857a.a();
                return this.f8858b.addAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.f8857a.a();
                this.f8858b.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object obj) {
                return this.f8858b.contains(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(Collection<?> collection) {
                return this.f8858b.containsAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean equals(Object obj) {
                return this.f8858b.equals(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public int hashCode() {
                return this.f8858b.hashCode();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.f8858b.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public Iterator<E> iterator() {
                return new b(this.f8857a, this.f8858b.iterator());
            }

            @Override // java.util.Set, java.util.Collection
            public boolean remove(Object obj) {
                this.f8857a.a();
                return this.f8858b.remove(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                this.f8857a.a();
                return this.f8858b.removeAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                this.f8857a.a();
                return this.f8858b.retainAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public int size() {
                return this.f8858b.size();
            }

            @Override // java.util.Set, java.util.Collection
            public Object[] toArray() {
                return this.f8858b.toArray();
            }

            public String toString() {
                return this.f8858b.toString();
            }

            @Override // java.util.Set, java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                return (T[]) this.f8858b.toArray(tArr);
            }
        }

        c(k0 k0Var, Map<K, V> map) {
            this.f8851a = k0Var;
            this.f8852b = map;
        }

        @Override // java.util.Map
        public void clear() {
            this.f8851a.a();
            this.f8852b.clear();
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return this.f8852b.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return this.f8852b.containsValue(obj);
        }

        @Override // java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new C0171c(this.f8851a, this.f8852b.entrySet());
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return this.f8852b.equals(obj);
        }

        @Override // java.util.Map
        public V get(Object obj) {
            return this.f8852b.get(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return this.f8852b.hashCode();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.f8852b.isEmpty();
        }

        @Override // java.util.Map
        public Set<K> keySet() {
            return new C0171c(this.f8851a, this.f8852b.keySet());
        }

        @Override // java.util.Map
        public V put(K k11, V v11) {
            this.f8851a.a();
            w.a(k11);
            w.a(v11);
            return this.f8852b.put(k11, v11);
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            this.f8851a.a();
            for (K k11 : map.keySet()) {
                w.a(k11);
                w.a(map.get(k11));
            }
            this.f8852b.putAll(map);
        }

        @Override // java.util.Map
        public V remove(Object obj) {
            this.f8851a.a();
            return this.f8852b.remove(obj);
        }

        @Override // java.util.Map
        public int size() {
            return this.f8852b.size();
        }

        public String toString() {
            return this.f8852b.toString();
        }

        @Override // java.util.Map
        public Collection<V> values() {
            return new a(this.f8851a, this.f8852b.values());
        }
    }

    private MapField(a<K, V> aVar, StorageMode storageMode, Map<K, V> map) {
        this.f8848e = aVar;
        this.f8844a = true;
        this.f8845b = storageMode;
        this.f8846c = new c<>(this, map);
        this.f8847d = null;
    }

    private e0 b(K k11, V v11) {
        return this.f8848e.a(k11, v11);
    }

    private c<K, V> c(List<e0> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<e0> it = list.iterator();
        while (it.hasNext()) {
            e(it.next(), linkedHashMap);
        }
        return new c<>(this, linkedHashMap);
    }

    private List<e0> d(c<K, V> cVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<K, V> entry : cVar.entrySet()) {
            arrayList.add(b(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    private void e(e0 e0Var, Map<K, V> map) {
        this.f8848e.c(e0Var, map);
    }

    public static <K, V> MapField<K, V> g(c0<K, V> c0Var) {
        return new MapField<>(c0Var, StorageMode.MAP, Collections.emptyMap());
    }

    public static <K, V> MapField<K, V> p(c0<K, V> c0Var) {
        return new MapField<>(c0Var, StorageMode.MAP, new LinkedHashMap());
    }

    @Override // com.google.protobuf.k0
    public void a() {
        if (!m()) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof MapField) {
            return MapFieldLite.equals((Map) i(), (Map) ((MapField) obj).i());
        }
        return false;
    }

    public MapField<K, V> f() {
        return new MapField<>(this.f8848e, StorageMode.MAP, MapFieldLite.copy((Map) i()));
    }

    List<e0> h() {
        StorageMode storageMode = this.f8845b;
        StorageMode storageMode2 = StorageMode.MAP;
        if (storageMode == storageMode2) {
            synchronized (this) {
                if (this.f8845b == storageMode2) {
                    this.f8847d = d(this.f8846c);
                    this.f8845b = StorageMode.BOTH;
                }
            }
        }
        return Collections.unmodifiableList(this.f8847d);
    }

    public int hashCode() {
        return MapFieldLite.calculateHashCodeForMap(i());
    }

    public Map<K, V> i() {
        StorageMode storageMode = this.f8845b;
        StorageMode storageMode2 = StorageMode.LIST;
        if (storageMode == storageMode2) {
            synchronized (this) {
                if (this.f8845b == storageMode2) {
                    this.f8846c = c(this.f8847d);
                    this.f8845b = StorageMode.BOTH;
                }
            }
        }
        return Collections.unmodifiableMap(this.f8846c);
    }

    e0 j() {
        return this.f8848e.b();
    }

    List<e0> k() {
        StorageMode storageMode = this.f8845b;
        StorageMode storageMode2 = StorageMode.LIST;
        if (storageMode != storageMode2) {
            if (this.f8845b == StorageMode.MAP) {
                this.f8847d = d(this.f8846c);
            }
            this.f8846c = null;
            this.f8845b = storageMode2;
        }
        return this.f8847d;
    }

    public Map<K, V> l() {
        StorageMode storageMode = this.f8845b;
        StorageMode storageMode2 = StorageMode.MAP;
        if (storageMode != storageMode2) {
            if (this.f8845b == StorageMode.LIST) {
                this.f8846c = c(this.f8847d);
            }
            this.f8847d = null;
            this.f8845b = storageMode2;
        }
        return this.f8846c;
    }

    public boolean m() {
        return this.f8844a;
    }

    public void n() {
        this.f8844a = false;
    }

    public void o(MapField<K, V> mapField) {
        l().putAll(MapFieldLite.copy((Map) mapField.i()));
    }

    private MapField(c0<K, V> c0Var, StorageMode storageMode, Map<K, V> map) {
        this(new b(c0Var), storageMode, map);
    }
}
