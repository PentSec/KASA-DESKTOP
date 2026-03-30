package com.google.common.collect;

import com.google.common.collect.Maps;
import com.google.common.collect.Multisets;
import com.google.common.collect.j0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class Multimaps {

    private static class CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.q<? extends List<V>> factory;

        CustomListMultimap(Map<K, Collection<V>> map, com.google.common.base.q<? extends List<V>> factory) {
            super(map);
            this.factory = (com.google.common.base.q) com.google.common.base.l.r(factory);
        }

        private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            this.factory = (com.google.common.base.q) stream.readObject();
            setMap((Map) stream.readObject());
        }

        private void writeObject(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.factory);
            stream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public List<V> createCollection() {
            return this.factory.get();
        }
    }

    static final class a<K, V> extends Maps.q<K, Collection<V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final h0<K, V> f7643d;

        /* JADX INFO: renamed from: com.google.common.collect.Multimaps$a$a, reason: collision with other inner class name */
        class C0151a extends Maps.i<K, Collection<V>> {
            C0151a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ Collection c(Object obj) {
                return a.this.f7643d.get(obj);
            }

            @Override // com.google.common.collect.Maps.i
            Map<K, Collection<V>> a() {
                return a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return Maps.c(a.this.f7643d.keySet(), new com.google.common.base.e() { // from class: com.google.common.collect.i0
                    @Override // com.google.common.base.e
                    public final Object apply(Object obj) {
                        return this.f7816a.c(obj);
                    }
                });
            }

            @Override // com.google.common.collect.Maps.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o11) {
                if (!contains(o11)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o11;
                Objects.requireNonNull(entry);
                a.this.g(entry.getKey());
                return true;
            }
        }

        a(h0<K, V> multimap) {
            this.f7643d = (h0) com.google.common.base.l.r(multimap);
        }

        @Override // com.google.common.collect.Maps.q
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new C0151a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f7643d.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return this.f7643d.containsKey(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object key) {
            if (containsKey(key)) {
                return this.f7643d.get(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object key) {
            if (containsKey(key)) {
                return this.f7643d.removeAll(key);
            }
            return null;
        }

        void g(Object key) {
            this.f7643d.keySet().remove(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f7643d.isEmpty();
        }

        @Override // com.google.common.collect.Maps.q, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet */
        public Set<K> h() {
            return this.f7643d.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f7643d.keySet().size();
        }
    }

    static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        b() {
        }

        abstract h0<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o11) {
            if (!(o11 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o11;
            return a().containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object o11) {
            if (!(o11 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o11;
            return a().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    static class c<K, V> extends d<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h0<K, V> f7645a;

        class a extends d1<Map.Entry<K, Collection<V>>, j0.a<K>> {

            /* JADX INFO: renamed from: com.google.common.collect.Multimaps$c$a$a, reason: collision with other inner class name */
            class C0152a extends Multisets.b<K> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f7646a;

                C0152a(final a this$1, final Map.Entry val$backingEntry) {
                    this.f7646a = val$backingEntry;
                }

                @Override // com.google.common.collect.j0.a
                public int getCount() {
                    return ((Collection) this.f7646a.getValue()).size();
                }

                @Override // com.google.common.collect.j0.a
                public K getElement() {
                    return (K) this.f7646a.getKey();
                }
            }

            a(final c this$0, Iterator backingIterator) {
                super(backingIterator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.d1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public j0.a<K> a(final Map.Entry<K, Collection<V>> backingEntry) {
                return new C0152a(this, backingEntry);
            }
        }

        c(h0<K, V> multimap) {
            this.f7645a = multimap;
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f7645a.clear();
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
        public boolean contains(Object element) {
            return this.f7645a.containsKey(element);
        }

        @Override // com.google.common.collect.j0
        public int count(Object element) {
            Collection collection = (Collection) Maps.v(this.f7645a.asMap(), element);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.d
        int distinctElements() {
            return this.f7645a.asMap().size();
        }

        @Override // com.google.common.collect.d
        Iterator<K> elementIterator() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.d, com.google.common.collect.j0
        public Set<K> elementSet() {
            return this.f7645a.keySet();
        }

        @Override // com.google.common.collect.d
        Iterator<j0.a<K>> entryIterator() {
            return new a(this, this.f7645a.asMap().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return Maps.l(this.f7645a.entries().iterator());
        }

        @Override // com.google.common.collect.d, com.google.common.collect.j0
        public int remove(Object element, int occurrences) {
            l.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return count(element);
            }
            Collection collection = (Collection) Maps.v(this.f7645a.asMap(), element);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (occurrences >= size) {
                collection.clear();
            } else {
                Iterator it = collection.iterator();
                for (int i11 = 0; i11 < occurrences; i11++) {
                    it.next();
                    it.remove();
                }
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
        public int size() {
            return this.f7645a.size();
        }
    }

    static boolean a(h0<?, ?> multimap, Object object) {
        if (object == multimap) {
            return true;
        }
        if (object instanceof h0) {
            return multimap.asMap().equals(((h0) object).asMap());
        }
        return false;
    }

    public static <K, V> g0<K, V> b(Map<K, Collection<V>> map, final com.google.common.base.q<? extends List<V>> factory) {
        return new CustomListMultimap(map, factory);
    }
}
