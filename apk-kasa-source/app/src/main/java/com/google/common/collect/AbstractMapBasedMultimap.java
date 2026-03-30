package com.google.common.collect;

import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.common.collect.c;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractMapBasedMultimap<K, V> extends com.google.common.collect.c<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;
    private transient Map<K, Collection<V>> map;
    private transient int totalSize;

    class b extends AbstractMapBasedMultimap<K, V>.d<Map.Entry<K, V>> {
        b(final AbstractMapBasedMultimap this$0) {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(K key, V value) {
            return Maps.i(key, value);
        }
    }

    private class c extends Maps.q<K, Collection<V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final transient Map<K, Collection<V>> f7316d;

        class a extends Maps.i<K, Collection<V>> {
            a() {
            }

            @Override // com.google.common.collect.Maps.i
            Map<K, Collection<V>> a() {
                return c.this;
            }

            @Override // com.google.common.collect.Maps.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o11) {
                return com.google.common.collect.m.c(c.this.f7316d.entrySet(), o11);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // com.google.common.collect.Maps.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o11) {
                if (!contains(o11)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o11;
                Objects.requireNonNull(entry);
                AbstractMapBasedMultimap.this.removeValuesForKey(entry.getKey());
                return true;
            }
        }

        class b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator<Map.Entry<K, Collection<V>>> f7319a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Collection<V> f7320b;

            b() {
                this.f7319a = c.this.f7316d.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f7319a.next();
                this.f7320b = next.getValue();
                return c.this.f(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f7319a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                com.google.common.base.l.x(this.f7320b != null, "no calls to next() since the last call to remove()");
                this.f7319a.remove();
                AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, this.f7320b.size());
                this.f7320b.clear();
                this.f7320b = null;
            }
        }

        c(Map<K, Collection<V>> submap) {
            this.f7316d = submap;
        }

        @Override // com.google.common.collect.Maps.q
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f7316d == AbstractMapBasedMultimap.this.map) {
                AbstractMapBasedMultimap.this.clear();
            } else {
                Iterators.d(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return Maps.u(this.f7316d, key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object key) {
            Collection<V> collection = (Collection) Maps.v(this.f7316d, key);
            if (collection == null) {
                return null;
            }
            return AbstractMapBasedMultimap.this.wrapCollection(key, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object key) {
            Collection<V> collectionRemove = this.f7316d.remove(key);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionCreateCollection = AbstractMapBasedMultimap.this.createCollection();
            collectionCreateCollection.addAll(collectionRemove);
            AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionCreateCollection;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object object) {
            return this == object || this.f7316d.equals(object);
        }

        Map.Entry<K, Collection<V>> f(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return Maps.i(key, AbstractMapBasedMultimap.this.wrapCollection(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f7316d.hashCode();
        }

        @Override // com.google.common.collect.Maps.q, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet */
        public Set<K> h() {
            return AbstractMapBasedMultimap.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f7316d.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f7316d.toString();
        }
    }

    private abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<Map.Entry<K, Collection<V>>> f7322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        K f7323b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Collection<V> f7324c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Iterator<V> f7325d = Iterators.j();

        d() {
            this.f7322a = AbstractMapBasedMultimap.this.map.entrySet().iterator();
        }

        abstract T a(K key, V value);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7322a.hasNext() || this.f7325d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f7325d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f7322a.next();
                this.f7323b = next.getKey();
                Collection<V> value = next.getValue();
                this.f7324c = value;
                this.f7325d = value.iterator();
            }
            return a(k0.a(this.f7323b), this.f7325d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f7325d.remove();
            Collection<V> collection = this.f7324c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f7322a.remove();
            }
            AbstractMapBasedMultimap.access$210(AbstractMapBasedMultimap.this);
        }
    }

    private class e extends Maps.l<K, Collection<V>> {

        class a implements Iterator<K> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Map.Entry<K, Collection<V>> f7328a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Iterator f7329b;

            a(final Iterator val$entryIterator) {
                this.f7329b = val$entryIterator;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f7329b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f7329b.next();
                this.f7328a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                com.google.common.base.l.x(this.f7328a != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.f7328a.getValue();
                this.f7329b.remove();
                AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, value.size());
                value.clear();
                this.f7328a = null;
            }
        }

        e(final Map<K, Collection<V>> subMap) {
            super(subMap);
        }

        @Override // com.google.common.collect.Maps.l, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterators.d(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c11) {
            return b().keySet().containsAll(c11);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object object) {
            return this == object || b().keySet().equals(object);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return b().keySet().hashCode();
        }

        @Override // com.google.common.collect.Maps.l, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(b().entrySet().iterator());
        }

        @Override // com.google.common.collect.Maps.l, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object key) {
            int size;
            Collection<V> collectionRemove = b().remove(key);
            if (collectionRemove != null) {
                size = collectionRemove.size();
                collectionRemove.clear();
                AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    class f extends AbstractMapBasedMultimap<K, V>.i implements NavigableMap<K, Collection<V>> {
        f(NavigableMap<K, Collection<V>> submap) {
            super(submap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K key) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = i().ceilingEntry(key);
            if (entryCeilingEntry == null) {
                return null;
            }
            return f(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K key) {
            return i().ceilingKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(i().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = i().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return f(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K key) {
            Map.Entry<K, Collection<V>> entryFloorEntry = i().floorEntry(key);
            if (entryFloorEntry == null) {
                return null;
            }
            return f(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K key) {
            return i().floorKey(key);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K key) {
            Map.Entry<K, Collection<V>> entryHigherEntry = i().higherEntry(key);
            if (entryHigherEntry == null) {
                return null;
            }
            return f(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K key) {
            return i().higherKey(key);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.i
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> g() {
            return new g(i());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> headMap(K toKey) {
            return headMap(toKey, false);
        }

        Map.Entry<K, Collection<V>> l(Iterator<Map.Entry<K, Collection<V>>> entryIterator) {
            if (!entryIterator.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = entryIterator.next();
            Collection<V> collectionCreateCollection = AbstractMapBasedMultimap.this.createCollection();
            collectionCreateCollection.addAll(next.getValue());
            entryIterator.remove();
            return Maps.i(next.getKey(), AbstractMapBasedMultimap.this.unmodifiableCollectionSubclass(collectionCreateCollection));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = i().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return f(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K key) {
            Map.Entry<K, Collection<V>> entryLowerEntry = i().lowerEntry(key);
            if (entryLowerEntry == null) {
                return null;
            }
            return f(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K key) {
            return i().lowerKey(key);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.i
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> i() {
            return (NavigableMap) super.i();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> subMap(K fromKey, K toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return h();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> tailMap(K fromKey) {
            return tailMap(fromKey, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return l(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return l(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K toKey, boolean inclusive) {
            return new f(i().headMap(toKey, inclusive));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, com.google.common.collect.AbstractMapBasedMultimap.c, com.google.common.collect.Maps.q, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> h() {
            return (NavigableSet) super.h();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
            return new f(i().subMap(fromKey, fromInclusive, toKey, toInclusive));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K fromKey, boolean inclusive) {
            return new f(i().tailMap(fromKey, inclusive));
        }
    }

    class g extends AbstractMapBasedMultimap<K, V>.j implements NavigableSet<K> {
        g(NavigableMap<K, Collection<V>> subMap) {
            super(subMap);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> headSet(K toElement) {
            return headSet(toElement, false);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k11) {
            return b().ceilingKey(k11);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(b().descendingMap());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> b() {
            return (NavigableMap) super.b();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> subSet(K fromElement, K toElement) {
            return subSet(fromElement, true, toElement, false);
        }

        @Override // java.util.NavigableSet
        public K floor(K k11) {
            return b().floorKey(k11);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> tailSet(K fromElement) {
            return tailSet(fromElement, true);
        }

        @Override // java.util.NavigableSet
        public K higher(K k11) {
            return b().higherKey(k11);
        }

        @Override // java.util.NavigableSet
        public K lower(K k11) {
            return b().lowerKey(k11);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) Iterators.r(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) Iterators.r(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K toElement, boolean inclusive) {
            return new g(b().headMap(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K fromElement, boolean fromInclusive, K toElement, boolean toInclusive) {
            return new g(b().subMap(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K fromElement, boolean inclusive) {
            return new g(b().tailMap(fromElement, inclusive));
        }
    }

    private class h extends AbstractMapBasedMultimap<K, V>.l implements RandomAccess {
        h(final AbstractMapBasedMultimap this$0, K key, List<V> delegate, AbstractMapBasedMultimap<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }
    }

    private class i extends AbstractMapBasedMultimap<K, V>.c implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        SortedSet<K> f7333f;

        i(SortedMap<K, Collection<V>> submap) {
            super(submap);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return i().comparator();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return i().firstKey();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.q
        public SortedSet<K> g() {
            return new j(i());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.c, com.google.common.collect.Maps.q, java.util.AbstractMap, java.util.Map
        public SortedSet<K> h() {
            SortedSet<K> sortedSet = this.f7333f;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetG = g();
            this.f7333f = sortedSetG;
            return sortedSetG;
        }

        public SortedMap<K, Collection<V>> headMap(K toKey) {
            return new i(i().headMap(toKey));
        }

        SortedMap<K, Collection<V>> i() {
            return (SortedMap) this.f7316d;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return i().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K fromKey, K toKey) {
            return new i(i().subMap(fromKey, toKey));
        }

        public SortedMap<K, Collection<V>> tailMap(K fromKey) {
            return new i(i().tailMap(fromKey));
        }
    }

    private class j extends AbstractMapBasedMultimap<K, V>.e implements SortedSet<K> {
        j(SortedMap<K, Collection<V>> subMap) {
            super(subMap);
        }

        SortedMap<K, Collection<V>> b() {
            return (SortedMap) super.b();
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return b().firstKey();
        }

        public SortedSet<K> headSet(K toElement) {
            return new j(b().headMap(toElement));
        }

        @Override // java.util.SortedSet
        public K last() {
            return b().lastKey();
        }

        public SortedSet<K> subSet(K fromElement, K toElement) {
            return new j(b().subMap(fromElement, toElement));
        }

        public SortedSet<K> tailSet(K fromElement) {
            return new j(b().tailMap(fromElement));
        }
    }

    class m extends AbstractMapBasedMultimap<K, V>.o implements NavigableSet<V> {
        m(K key, NavigableSet<V> delegate, AbstractMapBasedMultimap<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }

        private NavigableSet<V> j(NavigableSet<V> wrapped) {
            return new m(this.f7336a, wrapped, b() == null ? this : b());
        }

        @Override // java.util.NavigableSet
        public V ceiling(V v11) {
            return h().ceiling(v11);
        }

        @Override // java.util.NavigableSet
        public Iterator<V> descendingIterator() {
            return new k.a(h().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> descendingSet() {
            return j(h().descendingSet());
        }

        @Override // java.util.NavigableSet
        public V floor(V v11) {
            return h().floor(v11);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> headSet(V toElement, boolean inclusive) {
            return j(h().headSet(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public V higher(V v11) {
            return h().higher(v11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.o
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableSet<V> h() {
            return (NavigableSet) super.h();
        }

        @Override // java.util.NavigableSet
        public V lower(V v11) {
            return h().lower(v11);
        }

        @Override // java.util.NavigableSet
        public V pollFirst() {
            return (V) Iterators.r(iterator());
        }

        @Override // java.util.NavigableSet
        public V pollLast() {
            return (V) Iterators.r(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> subSet(V fromElement, boolean fromInclusive, V toElement, boolean toInclusive) {
            return j(h().subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> tailSet(V fromElement, boolean inclusive) {
            return j(h().tailSet(fromElement, inclusive));
        }
    }

    class n extends AbstractMapBasedMultimap<K, V>.k implements Set<V> {
        n(K key, Set<V> delegate) {
            super(key, delegate, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.k, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c11) {
            if (c11.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zH = Sets.h((Set) this.f7337b, c11);
            if (zH) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, this.f7337b.size() - size);
                g();
            }
            return zH;
        }
    }

    class o extends AbstractMapBasedMultimap<K, V>.k implements SortedSet<V> {
        o(K key, SortedSet<V> delegate, AbstractMapBasedMultimap<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }

        @Override // java.util.SortedSet
        public Comparator<? super V> comparator() {
            return h().comparator();
        }

        @Override // java.util.SortedSet
        public V first() {
            f();
            return h().first();
        }

        SortedSet<V> h() {
            return (SortedSet) c();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> headSet(V toElement) {
            f();
            return new o(e(), h().headSet(toElement), b() == null ? this : b());
        }

        @Override // java.util.SortedSet
        public V last() {
            f();
            return h().last();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> subSet(V fromElement, V toElement) {
            f();
            return new o(e(), h().subSet(fromElement, toElement), b() == null ? this : b());
        }

        @Override // java.util.SortedSet
        public SortedSet<V> tailSet(V fromElement) {
            f();
            return new o(e(), h().tailSet(fromElement), b() == null ? this : b());
        }
    }

    protected AbstractMapBasedMultimap(Map<K, Collection<V>> map) {
        com.google.common.base.l.d(map.isEmpty());
        this.map = map;
    }

    static /* synthetic */ int access$208(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i11 = abstractMapBasedMultimap.totalSize;
        abstractMapBasedMultimap.totalSize = i11 + 1;
        return i11;
    }

    static /* synthetic */ int access$210(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i11 = abstractMapBasedMultimap.totalSize;
        abstractMapBasedMultimap.totalSize = i11 - 1;
        return i11;
    }

    static /* synthetic */ int access$212(AbstractMapBasedMultimap abstractMapBasedMultimap, int i11) {
        int i12 = abstractMapBasedMultimap.totalSize + i11;
        abstractMapBasedMultimap.totalSize = i12;
        return i12;
    }

    static /* synthetic */ int access$220(AbstractMapBasedMultimap abstractMapBasedMultimap, int i11) {
        int i12 = abstractMapBasedMultimap.totalSize - i11;
        abstractMapBasedMultimap.totalSize = i12;
        return i12;
    }

    private Collection<V> getOrCreateCollection(K key) {
        Collection<V> collection = this.map.get(key);
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateCollection = createCollection(key);
        this.map.put(key, collectionCreateCollection);
        return collectionCreateCollection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> iteratorOrListIterator(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValuesForKey(Object key) {
        Collection collection = (Collection) Maps.w(this.map, key);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.totalSize -= size;
        }
    }

    Map<K, Collection<V>> backingMap() {
        return this.map;
    }

    @Override // com.google.common.collect.h0
    public void clear() {
        Iterator<Collection<V>> it = this.map.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.map.clear();
        this.totalSize = 0;
    }

    @Override // com.google.common.collect.h0
    public boolean containsKey(Object key) {
        return this.map.containsKey(key);
    }

    @Override // com.google.common.collect.c
    Map<K, Collection<V>> createAsMap() {
        return new c(this.map);
    }

    abstract Collection<V> createCollection();

    Collection<V> createCollection(K key) {
        return createCollection();
    }

    @Override // com.google.common.collect.c
    Collection<Map.Entry<K, V>> createEntries() {
        return this instanceof v0 ? new c.b(this) : new c.a();
    }

    @Override // com.google.common.collect.c
    Set<K> createKeySet() {
        return new e(this.map);
    }

    @Override // com.google.common.collect.c
    j0<K> createKeys() {
        return new Multimaps.c(this);
    }

    final Map<K, Collection<V>> createMaybeNavigableAsMap() {
        Map<K, Collection<V>> map = this.map;
        return map instanceof NavigableMap ? new f((NavigableMap) this.map) : map instanceof SortedMap ? new i((SortedMap) this.map) : new c(this.map);
    }

    final Set<K> createMaybeNavigableKeySet() {
        Map<K, Collection<V>> map = this.map;
        return map instanceof NavigableMap ? new g((NavigableMap) this.map) : map instanceof SortedMap ? new j((SortedMap) this.map) : new e(this.map);
    }

    Collection<V> createUnmodifiableEmptyCollection() {
        return (Collection<V>) unmodifiableCollectionSubclass(createCollection());
    }

    @Override // com.google.common.collect.c
    Collection<V> createValues() {
        return new c.C0157c();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public Collection<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.c
    Iterator<Map.Entry<K, V>> entryIterator() {
        return new b(this);
    }

    @Override // com.google.common.collect.h0
    public Collection<V> get(K key) {
        Collection<V> collectionCreateCollection = this.map.get(key);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(key);
        }
        return wrapCollection(key, collectionCreateCollection);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public boolean put(K key, V value) {
        Collection<V> collection = this.map.get(key);
        if (collection != null) {
            if (!collection.add(value)) {
                return false;
            }
            this.totalSize++;
            return true;
        }
        Collection<V> collectionCreateCollection = createCollection(key);
        if (!collectionCreateCollection.add(value)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.totalSize++;
        this.map.put(key, collectionCreateCollection);
        return true;
    }

    @Override // com.google.common.collect.h0
    public Collection<V> removeAll(Object obj) {
        Collection<V> collectionRemove = this.map.remove(obj);
        if (collectionRemove == null) {
            return createUnmodifiableEmptyCollection();
        }
        Collection collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(collectionRemove);
        this.totalSize -= collectionRemove.size();
        collectionRemove.clear();
        return (Collection<V>) unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    @Override // com.google.common.collect.c
    public Collection<V> replaceValues(K k11, Iterable<? extends V> iterable) {
        Iterator<? extends V> it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(k11);
        }
        Collection<V> orCreateCollection = getOrCreateCollection(k11);
        Collection<V> collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(orCreateCollection);
        this.totalSize -= orCreateCollection.size();
        orCreateCollection.clear();
        while (it.hasNext()) {
            if (orCreateCollection.add(it.next())) {
                this.totalSize++;
            }
        }
        return (Collection<V>) unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    final void setMap(Map<K, Collection<V>> map) {
        this.map = map;
        this.totalSize = 0;
        for (Collection<V> collection : map.values()) {
            com.google.common.base.l.d(!collection.isEmpty());
            this.totalSize += collection.size();
        }
    }

    @Override // com.google.common.collect.h0
    public int size() {
        return this.totalSize;
    }

    <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    @Override // com.google.common.collect.c
    Iterator<V> valueIterator() {
        return new a(this);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public Collection<V> values() {
        return super.values();
    }

    Collection<V> wrapCollection(K key, Collection<V> collection) {
        return new k(key, collection, null);
    }

    final List<V> wrapList(K key, List<V> list, AbstractMapBasedMultimap<K, V>.k ancestor) {
        return list instanceof RandomAccess ? new h(this, key, list, ancestor) : new l(key, list, ancestor);
    }

    class k extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f7336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection<V> f7337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AbstractMapBasedMultimap<K, V>.k f7338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Collection<V> f7339d;

        k(K key, Collection<V> delegate, AbstractMapBasedMultimap<K, V>.k ancestor) {
            this.f7336a = key;
            this.f7337b = delegate;
            this.f7338c = ancestor;
            this.f7339d = ancestor == null ? null : ancestor.c();
        }

        void a() {
            AbstractMapBasedMultimap<K, V>.k kVar = this.f7338c;
            if (kVar != null) {
                kVar.a();
            } else {
                AbstractMapBasedMultimap.this.map.put(this.f7336a, this.f7337b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V value) {
            f();
            boolean zIsEmpty = this.f7337b.isEmpty();
            boolean zAdd = this.f7337b.add(value);
            if (zAdd) {
                AbstractMapBasedMultimap.access$208(AbstractMapBasedMultimap.this);
                if (zIsEmpty) {
                    a();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f7337b.addAll(collection);
            if (zAddAll) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, this.f7337b.size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        AbstractMapBasedMultimap<K, V>.k b() {
            return this.f7338c;
        }

        Collection<V> c() {
            return this.f7337b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f7337b.clear();
            AbstractMapBasedMultimap.access$220(AbstractMapBasedMultimap.this, size);
            g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o11) {
            f();
            return this.f7337b.contains(o11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> c11) {
            f();
            return this.f7337b.containsAll(c11);
        }

        K e() {
            return this.f7336a;
        }

        @Override // java.util.Collection
        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            f();
            return this.f7337b.equals(object);
        }

        void f() {
            Collection<V> collection;
            AbstractMapBasedMultimap<K, V>.k kVar = this.f7338c;
            if (kVar != null) {
                kVar.f();
                if (this.f7338c.c() != this.f7339d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f7337b.isEmpty() || (collection = (Collection) AbstractMapBasedMultimap.this.map.get(this.f7336a)) == null) {
                    return;
                }
                this.f7337b = collection;
            }
        }

        void g() {
            AbstractMapBasedMultimap<K, V>.k kVar = this.f7338c;
            if (kVar != null) {
                kVar.g();
            } else if (this.f7337b.isEmpty()) {
                AbstractMapBasedMultimap.this.map.remove(this.f7336a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            f();
            return this.f7337b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            f();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object o11) {
            f();
            boolean zRemove = this.f7337b.remove(o11);
            if (zRemove) {
                AbstractMapBasedMultimap.access$210(AbstractMapBasedMultimap.this);
                g();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c11) {
            if (c11.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f7337b.removeAll(c11);
            if (zRemoveAll) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, this.f7337b.size() - size);
                g();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> c11) {
            com.google.common.base.l.r(c11);
            int size = size();
            boolean zRetainAll = this.f7337b.retainAll(c11);
            if (zRetainAll) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, this.f7337b.size() - size);
                g();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            f();
            return this.f7337b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            f();
            return this.f7337b.toString();
        }

        class a implements Iterator<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator<V> f7341a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final Collection<V> f7342b;

            a() {
                Collection<V> collection = k.this.f7337b;
                this.f7342b = collection;
                this.f7341a = AbstractMapBasedMultimap.iteratorOrListIterator(collection);
            }

            Iterator<V> a() {
                b();
                return this.f7341a;
            }

            void b() {
                k.this.f();
                if (k.this.f7337b != this.f7342b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.f7341a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                b();
                return this.f7341a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f7341a.remove();
                AbstractMapBasedMultimap.access$210(AbstractMapBasedMultimap.this);
                k.this.g();
            }

            a(Iterator<V> delegateIterator) {
                this.f7342b = k.this.f7337b;
                this.f7341a = delegateIterator;
            }
        }
    }

    class l extends AbstractMapBasedMultimap<K, V>.k implements List<V> {

        private class a extends AbstractMapBasedMultimap<K, V>.k.a implements ListIterator<V> {
            a() {
                super();
            }

            private ListIterator<V> c() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(V value) {
                boolean zIsEmpty = l.this.isEmpty();
                c().add(value);
                AbstractMapBasedMultimap.access$208(AbstractMapBasedMultimap.this);
                if (zIsEmpty) {
                    l.this.a();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return c().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V value) {
                c().set(value);
            }

            public a(int index) {
                super(l.this.h().listIterator(index));
            }
        }

        l(K key, List<V> delegate, AbstractMapBasedMultimap<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }

        @Override // java.util.List
        public void add(int index, V element) {
            f();
            boolean zIsEmpty = c().isEmpty();
            h().add(index, element);
            AbstractMapBasedMultimap.access$208(AbstractMapBasedMultimap.this);
            if (zIsEmpty) {
                a();
            }
        }

        @Override // java.util.List
        public boolean addAll(int index, Collection<? extends V> c11) {
            if (c11.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = h().addAll(index, c11);
            if (zAddAll) {
                AbstractMapBasedMultimap.access$212(AbstractMapBasedMultimap.this, c().size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public V get(int index) {
            f();
            return h().get(index);
        }

        List<V> h() {
            return (List) c();
        }

        @Override // java.util.List
        public int indexOf(Object o11) {
            f();
            return h().indexOf(o11);
        }

        @Override // java.util.List
        public int lastIndexOf(Object o11) {
            f();
            return h().lastIndexOf(o11);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            f();
            return new a();
        }

        @Override // java.util.List
        public V remove(int index) {
            f();
            V vRemove = h().remove(index);
            AbstractMapBasedMultimap.access$210(AbstractMapBasedMultimap.this);
            g();
            return vRemove;
        }

        @Override // java.util.List
        public V set(int index, V element) {
            f();
            return h().set(index, element);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int fromIndex, int toIndex) {
            f();
            return AbstractMapBasedMultimap.this.wrapList(e(), h().subList(fromIndex, toIndex), b() == null ? this : b());
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int index) {
            f();
            return new a(index);
        }
    }

    class a extends AbstractMapBasedMultimap<K, V>.d<V> {
        a(final AbstractMapBasedMultimap this$0) {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.d
        V a(K key, V value) {
            return value;
        }
    }
}
