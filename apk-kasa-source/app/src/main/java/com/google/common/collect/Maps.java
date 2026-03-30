package com.google.common.collect;

import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Maps {

    private enum EntryFunction implements com.google.common.base.e<Map.Entry<?, ?>, Object> {
        KEY { // from class: com.google.common.collect.Maps.EntryFunction.1
            @Override // com.google.common.collect.Maps.EntryFunction, com.google.common.base.e
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        },
        VALUE { // from class: com.google.common.collect.Maps.EntryFunction.2
            @Override // com.google.common.collect.Maps.EntryFunction, com.google.common.base.e
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        };

        @Override // com.google.common.base.e
        public abstract /* synthetic */ Object apply(Map.Entry<?, ?> input);

        /* synthetic */ EntryFunction(c cVar) {
            this();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V2] */
    class a<K, V2> extends com.google.common.collect.b<K, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map.Entry f7621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f7622b;

        a(final Map.Entry val$entry, final j val$transformer) {
            this.f7621a = val$entry;
            this.f7622b = val$transformer;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return (K) this.f7621a.getKey();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V2 getValue() {
            return (V2) this.f7622b.a(this.f7621a.getKey(), this.f7621a.getValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    class b<K, V1, V2> implements com.google.common.base.e<Map.Entry<K, V1>, Map.Entry<K, V2>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f7623a;

        b(final j val$transformer) {
            this.f7623a = val$transformer;
        }

        @Override // com.google.common.base.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V2> apply(final Map.Entry<K, V1> entry) {
            return Maps.z(this.f7623a, entry);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class c<K, V> extends d1<Map.Entry<K, V>, K> {
        c(Iterator backingIterator) {
            super(backingIterator);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K a(Map.Entry<K, V> entry) {
            return entry.getKey();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class d<K, V> extends d1<Map.Entry<K, V>, V> {
        d(Iterator backingIterator) {
            super(backingIterator);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class e<K, V> extends d1<K, Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.e f7624b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Iterator backingIterator, final com.google.common.base.e val$function) {
            super(backingIterator);
            this.f7624b = val$function;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(final K key) {
            return Maps.i(key, this.f7624b.apply(key));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    class f<K, V> extends com.google.common.collect.b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map.Entry f7625a;

        f(final Map.Entry val$entry) {
            this.f7625a = val$entry;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return (K) this.f7625a.getKey();
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            return (V) this.f7625a.getValue();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    class g<K, V1, V2> implements j<K, V1, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.e f7626a;

        g(final com.google.common.base.e val$function) {
            this.f7626a = val$function;
        }

        @Override // com.google.common.collect.Maps.j
        public V2 a(K k11, V1 v12) {
            return (V2) this.f7626a.apply(v12);
        }
    }

    static abstract class h<K, V> extends u<K, V> implements NavigableMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Comparator<? super K> f7627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private transient Set<Map.Entry<K, V>> f7628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient NavigableSet<K> f7629c;

        class a extends i<K, V> {
            a() {
            }

            @Override // com.google.common.collect.Maps.i
            Map<K, V> a() {
                return h.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return h.this.b();
            }
        }

        h() {
        }

        private static <T> Ordering<T> h(Comparator<T> forward) {
            return Ordering.from(forward).reverse();
        }

        Set<Map.Entry<K, V>> a() {
            return new a();
        }

        abstract Iterator<Map.Entry<K, V>> b();

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> ceilingEntry(K key) {
            return g().floorEntry(key);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K key) {
            return g().floorKey(key);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            Comparator<? super K> comparator = this.f7627a;
            if (comparator != null) {
                return comparator;
            }
            Comparator<? super K> comparator2 = g().comparator();
            if (comparator2 == null) {
                comparator2 = Ordering.natural();
            }
            Ordering orderingH = h(comparator2);
            this.f7627a = orderingH;
            return orderingH;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return g().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return g();
        }

        @Override // com.google.common.collect.u, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f7628b;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setA = a();
            this.f7628b = setA;
            return setA;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> firstEntry() {
            return g().lastEntry();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return g().lastKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> floorEntry(K key) {
            return g().ceilingEntry(key);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K key) {
            return g().ceilingKey(key);
        }

        abstract NavigableMap<K, V> g();

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K toKey, boolean inclusive) {
            return g().tailMap(toKey, inclusive).descendingMap();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> higherEntry(K key) {
            return g().lowerEntry(key);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K key) {
            return g().lowerKey(key);
        }

        @Override // com.google.common.collect.u, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lastEntry() {
            return g().firstEntry();
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return g().firstKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lowerEntry(K key) {
            return g().higherEntry(key);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K key) {
            return g().higherKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            NavigableSet<K> navigableSet = this.f7629c;
            if (navigableSet != null) {
                return navigableSet;
            }
            m mVar = new m(this);
            this.f7629c = mVar;
            return mVar;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollFirstEntry() {
            return g().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollLastEntry() {
            return g().pollFirstEntry();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
            return g().subMap(toKey, toInclusive, fromKey, fromInclusive).descendingMap();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K fromKey, boolean inclusive) {
            return g().headMap(fromKey, inclusive).descendingMap();
        }

        @Override // com.google.common.collect.x
        public String toString() {
            return standardToString();
        }

        @Override // com.google.common.collect.u, java.util.Map
        public Collection<V> values() {
            return new p(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.u, com.google.common.collect.x
        public final Map<K, V> delegate() {
            return g();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> headMap(K toKey) {
            return headMap(toKey, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> subMap(K fromKey, K toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> tailMap(K fromKey) {
            return tailMap(fromKey, true);
        }
    }

    static abstract class i<K, V> extends Sets.b<Map.Entry<K, V>> {
        i() {
        }

        abstract Map<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            if (!(o11 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o11;
            Object key = entry.getKey();
            Object objV = Maps.v(a(), key);
            if (com.google.common.base.i.a(objV, entry.getValue())) {
                return objV != null || a().containsKey(key);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            if (contains(o11) && (o11 instanceof Map.Entry)) {
                return a().keySet().remove(((Map.Entry) o11).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.Sets.b, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c11) {
            try {
                return super.removeAll((Collection) com.google.common.base.l.r(c11));
            } catch (UnsupportedOperationException unused) {
                return Sets.i(this, c11.iterator());
            }
        }

        @Override // com.google.common.collect.Sets.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c11) {
            try {
                return super.retainAll((Collection) com.google.common.base.l.r(c11));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetE = Sets.e(c11.size());
                for (Object obj : c11) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetE.add(((Map.Entry) obj).getKey());
                    }
                }
                return a().keySet().retainAll(hashSetE);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().size();
        }
    }

    public interface j<K, V1, V2> {
        V2 a(K key, V1 value);
    }

    static abstract class k<K, V> extends AbstractMap<K, V> {

        class a extends i<K, V> {
            a() {
            }

            @Override // com.google.common.collect.Maps.i
            Map<K, V> a() {
                return k.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return k.this.a();
            }
        }

        k() {
        }

        abstract Iterator<Map.Entry<K, V>> a();

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            Iterators.d(a());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new a();
        }
    }

    static class l<K, V> extends Sets.b<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<K, V> f7632a;

        l(Map<K, V> map) {
            this.f7632a = (Map) com.google.common.base.l.r(map);
        }

        /* JADX INFO: renamed from: a */
        Map<K, V> b() {
            return this.f7632a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            return b().containsKey(o11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return Maps.l(b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            if (!contains(o11)) {
                return false;
            }
            b().remove(o11);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b().size();
        }
    }

    static class m<K, V> extends n<K, V> implements NavigableSet<K> {
        m(NavigableMap<K, V> map) {
            super(map);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.n
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap<K, V> b() {
            return (NavigableMap) this.f7632a;
        }

        @Override // java.util.NavigableSet
        public K ceiling(K e11) {
            return a().ceilingKey(e11);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return a().descendingKeySet();
        }

        @Override // java.util.NavigableSet
        public K floor(K e11) {
            return a().floorKey(e11);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K toElement, boolean inclusive) {
            return a().headMap(toElement, inclusive).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public K higher(K e11) {
            return a().higherKey(e11);
        }

        @Override // java.util.NavigableSet
        public K lower(K e11) {
            return a().lowerKey(e11);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) Maps.m(a().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) Maps.m(a().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K fromElement, boolean fromInclusive, K toElement, boolean toInclusive) {
            return a().subMap(fromElement, fromInclusive, toElement, toInclusive).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K fromElement, boolean inclusive) {
            return a().tailMap(fromElement, inclusive).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.n, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> headSet(K toElement) {
            return headSet(toElement, false);
        }

        @Override // com.google.common.collect.Maps.n, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> subSet(K fromElement, K toElement) {
            return subSet(fromElement, true, toElement, false);
        }

        @Override // com.google.common.collect.Maps.n, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> tailSet(K fromElement) {
            return tailSet(fromElement, true);
        }
    }

    static class n<K, V> extends l<K, V> implements SortedSet<K> {
        n(SortedMap<K, V> map) {
            super(map);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.l
        public SortedMap<K, V> b() {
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
            return new n(b().headMap(toElement));
        }

        @Override // java.util.SortedSet
        public K last() {
            return b().lastKey();
        }

        public SortedSet<K> subSet(K fromElement, K toElement) {
            return new n(b().subMap(fromElement, toElement));
        }

        public SortedSet<K> tailSet(K fromElement) {
            return new n(b().tailMap(fromElement));
        }
    }

    static class o<K, V1, V2> extends k<K, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<K, V1> f7633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j<? super K, ? super V1, V2> f7634b;

        o(Map<K, V1> fromMap, j<? super K, ? super V1, V2> transformer) {
            this.f7633a = (Map) com.google.common.base.l.r(fromMap);
            this.f7634b = (j) com.google.common.base.l.r(transformer);
        }

        @Override // com.google.common.collect.Maps.k
        Iterator<Map.Entry<K, V2>> a() {
            return Iterators.x(this.f7633a.entrySet().iterator(), Maps.a(this.f7634b));
        }

        @Override // com.google.common.collect.Maps.k, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f7633a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return this.f7633a.containsKey(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V2 get(Object obj) {
            V1 v12 = this.f7633a.get(obj);
            if (v12 != null || this.f7633a.containsKey(obj)) {
                return this.f7634b.a(obj, (Object) k0.a(v12));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.f7633a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V2 remove(Object obj) {
            if (this.f7633a.containsKey(obj)) {
                return this.f7634b.a(obj, (Object) k0.a(this.f7633a.remove(obj)));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f7633a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V2> values() {
            return new p(this);
        }
    }

    static class p<K, V> extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<K, V> f7635a;

        p(Map<K, V> map) {
            this.f7635a = (Map) com.google.common.base.l.r(map);
        }

        final Map<K, V> a() {
            return this.f7635a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o11) {
            return a().containsValue(o11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return Maps.D(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object o11) {
            try {
                return super.remove(o11);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (com.google.common.base.i.a(o11, entry.getValue())) {
                        a().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c11) {
            try {
                return super.removeAll((Collection) com.google.common.base.l.r(c11));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetD = Sets.d();
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (c11.contains(entry.getValue())) {
                        hashSetD.add(entry.getKey());
                    }
                }
                return a().keySet().removeAll(hashSetD);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> c11) {
            try {
                return super.retainAll((Collection) com.google.common.base.l.r(c11));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetD = Sets.d();
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (c11.contains(entry.getValue())) {
                        hashSetD.add(entry.getKey());
                    }
                }
                return a().keySet().retainAll(hashSetD);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    static abstract class q<K, V> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Set<Map.Entry<K, V>> f7636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private transient Set<K> f7637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient Collection<V> f7638c;

        q() {
        }

        abstract Set<Map.Entry<K, V>> a();

        /* JADX INFO: renamed from: b */
        Set<K> g() {
            return new l(this);
        }

        Collection<V> c() {
            return new p(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f7636a;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setA = a();
            this.f7636a = setA;
            return setA;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet */
        public Set<K> h() {
            Set<K> set = this.f7637b;
            if (set != null) {
                return set;
            }
            Set<K> setG = g();
            this.f7637b = setG;
            return setG;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.f7638c;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionC = c();
            this.f7638c = collectionC;
            return collectionC;
        }
    }

    public static <K, V1, V2> Map<K, V2> A(Map<K, V1> fromMap, com.google.common.base.e<? super V1, V2> function) {
        return y(fromMap, b(function));
    }

    static <K, V> Map.Entry<K, V> B(final Map.Entry<? extends K, ? extends V> entry) {
        com.google.common.base.l.r(entry);
        return new f(entry);
    }

    static <V> com.google.common.base.e<Map.Entry<?, V>, V> C() {
        return EntryFunction.VALUE;
    }

    static <K, V> Iterator<V> D(Iterator<Map.Entry<K, V>> entryIterator) {
        return new d(entryIterator);
    }

    static <V> V E(Map.Entry<?, V> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    static <V> com.google.common.base.m<Map.Entry<?, V>> F(com.google.common.base.m<? super V> valuePredicate) {
        return Predicates.b(valuePredicate, C());
    }

    static <K, V1, V2> com.google.common.base.e<Map.Entry<K, V1>, Map.Entry<K, V2>> a(final j<? super K, ? super V1, V2> transformer) {
        com.google.common.base.l.r(transformer);
        return new b(transformer);
    }

    static <K, V1, V2> j<K, V1, V2> b(final com.google.common.base.e<? super V1, V2> function) {
        com.google.common.base.l.r(function);
        return new g(function);
    }

    static <K, V> Iterator<Map.Entry<K, V>> c(Set<K> set, final com.google.common.base.e<? super K, V> function) {
        return new e(set.iterator(), function);
    }

    static int d(int expectedSize) {
        if (expectedSize < 3) {
            com.google.common.collect.l.b(expectedSize, "expectedSize");
            return expectedSize + 1;
        }
        if (expectedSize < 1073741824) {
            return (int) Math.ceil(((double) expectedSize) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    static <K, V> boolean e(Collection<Map.Entry<K, V>> c11, Object o11) {
        if (o11 instanceof Map.Entry) {
            return c11.contains(B((Map.Entry) o11));
        }
        return false;
    }

    static boolean f(Map<?, ?> map, Object key) {
        return Iterators.f(l(map.entrySet().iterator()), key);
    }

    static boolean g(Map<?, ?> map, Object value) {
        return Iterators.f(D(map.entrySet().iterator()), value);
    }

    static boolean h(Map<?, ?> map, Object object) {
        if (map == object) {
            return true;
        }
        if (object instanceof Map) {
            return map.entrySet().equals(((Map) object).entrySet());
        }
        return false;
    }

    public static <K, V> Map.Entry<K, V> i(K key, V value) {
        return new ImmutableEntry(key, value);
    }

    static <E> ImmutableMap<E, Integer> j(Collection<E> list) {
        ImmutableMap.b bVar = new ImmutableMap.b(list.size());
        Iterator<E> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            bVar.g(it.next(), Integer.valueOf(i11));
            i11++;
        }
        return bVar.d();
    }

    static <K> com.google.common.base.e<Map.Entry<K, ?>, K> k() {
        return EntryFunction.KEY;
    }

    static <K, V> Iterator<K> l(Iterator<Map.Entry<K, V>> entryIterator) {
        return new c(entryIterator);
    }

    static <K> K m(Map.Entry<K, ?> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    static <K> com.google.common.base.m<Map.Entry<K, ?>> n(com.google.common.base.m<? super K> keyPredicate) {
        return Predicates.b(keyPredicate, k());
    }

    public static <K, V> ConcurrentMap<K, V> o() {
        return new ConcurrentHashMap();
    }

    public static <K, V> HashMap<K, V> p() {
        return new HashMap<>();
    }

    public static <K, V> IdentityHashMap<K, V> q() {
        return new IdentityHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> r() {
        return new LinkedHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> s(int expectedSize) {
        return new LinkedHashMap<>(d(expectedSize));
    }

    static <K, V> void t(Map<K, V> self, Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            self.put(entry.getKey(), entry.getValue());
        }
    }

    static boolean u(Map<?, ?> map, Object key) {
        com.google.common.base.l.r(map);
        try {
            return map.containsKey(key);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static <V> V v(Map<?, V> map, Object key) {
        com.google.common.base.l.r(map);
        try {
            return map.get(key);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static <V> V w(Map<?, V> map, Object key) {
        com.google.common.base.l.r(map);
        try {
            return map.remove(key);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static String x(Map<?, ?> map) {
        StringBuilder sbB = com.google.common.collect.m.b(map.size());
        sbB.append('{');
        boolean z11 = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z11) {
                sbB.append(", ");
            }
            sbB.append(entry.getKey());
            sbB.append('=');
            sbB.append(entry.getValue());
            z11 = false;
        }
        sbB.append('}');
        return sbB.toString();
    }

    public static <K, V1, V2> Map<K, V2> y(Map<K, V1> fromMap, j<? super K, ? super V1, V2> transformer) {
        return new o(fromMap, transformer);
    }

    static <V2, K, V1> Map.Entry<K, V2> z(final j<? super K, ? super V1, V2> transformer, final Map.Entry<K, V1> entry) {
        com.google.common.base.l.r(transformer);
        com.google.common.base.l.r(entry);
        return new a(entry, transformer);
    }
}
