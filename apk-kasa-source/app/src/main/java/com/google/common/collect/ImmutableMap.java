package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
    static final Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Map.Entry[0];
    private transient ImmutableSet<Map.Entry<K, V>> entrySet;
    private transient ImmutableSet<K> keySet;
    private transient ImmutableSetMultimap<K, V> multimapView;
    private transient ImmutableCollection<V> values;

    static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        IteratorBasedImmutableMap() {
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableSet<Map.Entry<K, V>> createEntrySet() {
            return new ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.1EntrySetImpl
                @Override // com.google.common.collect.ImmutableMapEntrySet
                ImmutableMap<K, V> map() {
                    return IteratorBasedImmutableMap.this;
                }

                @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
                public g1<Map.Entry<K, V>> iterator() {
                    return IteratorBasedImmutableMap.this.entryIterator();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableSet<K> createKeySet() {
            return new ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableCollection<V> createValues() {
            return new ImmutableMapValues(this);
        }

        abstract g1<Map.Entry<K, V>> entryIterator();

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    private final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {

        class a extends g1<Map.Entry<K, ImmutableSet<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f7455a;

            /* JADX INFO: renamed from: com.google.common.collect.ImmutableMap$MapViewOfValuesAsSingletonSets$a$a, reason: collision with other inner class name */
            class C0150a extends com.google.common.collect.b<K, ImmutableSet<V>> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f7456a;

                C0150a(final a this$2, final Map.Entry val$backingEntry) {
                    this.f7456a = val$backingEntry;
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public ImmutableSet<V> getValue() {
                    return ImmutableSet.of(this.f7456a.getValue());
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public K getKey() {
                    return (K) this.f7456a.getKey();
                }
            }

            a(final MapViewOfValuesAsSingletonSets this$1, final Iterator val$backingIterator) {
                this.f7455a = val$backingIterator;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, ImmutableSet<V>> next() {
                return new C0150a(this, (Map.Entry) this.f7455a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f7455a.hasNext();
            }
        }

        private MapViewOfValuesAsSingletonSets() {
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(Object key) {
            return ImmutableMap.this.containsKey(key);
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        ImmutableSet<K> createKeySet() {
            return ImmutableMap.this.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        g1<Map.Entry<K, ImmutableSet<V>>> entryIterator() {
            return new a(this, ImmutableMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return ImmutableMap.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean isHashCodeFast() {
            return ImmutableMap.this.isHashCodeFast();
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean isPartialView() {
            return ImmutableMap.this.isPartialView();
        }

        @Override // java.util.Map
        public int size() {
            return ImmutableMap.this.size();
        }

        /* synthetic */ MapViewOfValuesAsSingletonSets(ImmutableMap immutableMap, a aVar) {
            this();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public ImmutableSet<V> get(Object key) {
            Object obj = ImmutableMap.this.get(key);
            if (obj == null) {
                return null;
            }
            return ImmutableSet.of(obj);
        }
    }

    static class SerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        SerializedForm(ImmutableMap<K, V> map) {
            Object[] objArr = new Object[map.size()];
            Object[] objArr2 = new Object[map.size()];
            g1<Map.Entry<K, V>> it = map.entrySet().iterator();
            int i11 = 0;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                objArr[i11] = next.getKey();
                objArr2[i11] = next.getValue();
                i11++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        final Object legacyReadResolve() {
            Object[] objArr = (Object[]) this.keys;
            Object[] objArr2 = (Object[]) this.values;
            b<K, V> bVarMakeBuilder = makeBuilder(objArr.length);
            for (int i11 = 0; i11 < objArr.length; i11++) {
                bVarMakeBuilder.g(objArr[i11], objArr2[i11]);
            }
            return bVarMakeBuilder.d();
        }

        b<K, V> makeBuilder(int size) {
            return new b<>(size);
        }

        final Object readResolve() {
            Object obj = this.keys;
            if (!(obj instanceof ImmutableSet)) {
                return legacyReadResolve();
            }
            ImmutableSet immutableSet = (ImmutableSet) obj;
            ImmutableCollection immutableCollection = (ImmutableCollection) this.values;
            b<K, V> bVarMakeBuilder = makeBuilder(immutableSet.size());
            g1 it = immutableSet.iterator();
            g1 it2 = immutableCollection.iterator();
            while (it.hasNext()) {
                bVarMakeBuilder.g(it.next(), it2.next());
            }
            return bVarMakeBuilder.d();
        }
    }

    class a extends g1<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g1 f7457a;

        a(final ImmutableMap this$0, final g1 val$entryIterator) {
            this.f7457a = val$entryIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7457a.hasNext();
        }

        @Override // java.util.Iterator
        public K next() {
            return (K) ((Map.Entry) this.f7457a.next()).getKey();
        }
    }

    public static class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Comparator<? super V> f7458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f7459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f7461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        a f7462e;

        static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f7463a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f7464b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f7465c;

            a(Object key, Object value1, Object value2) {
                this.f7463a = key;
                this.f7464b = value1;
                this.f7465c = value2;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f7463a + "=" + this.f7464b + " and " + this.f7463a + "=" + this.f7465c);
            }
        }

        public b() {
            this(4);
        }

        private ImmutableMap<K, V> b(boolean throwIfDuplicateKeys) {
            Object[] objArrF;
            a aVar;
            a aVar2;
            if (throwIfDuplicateKeys && (aVar2 = this.f7462e) != null) {
                throw aVar2.a();
            }
            int length = this.f7460c;
            if (this.f7458a == null) {
                objArrF = this.f7459b;
            } else {
                if (this.f7461d) {
                    this.f7459b = Arrays.copyOf(this.f7459b, length * 2);
                }
                objArrF = this.f7459b;
                if (!throwIfDuplicateKeys) {
                    objArrF = f(objArrF, this.f7460c);
                    if (objArrF.length < this.f7459b.length) {
                        length = objArrF.length >>> 1;
                    }
                }
                k(objArrF, length, this.f7458a);
            }
            this.f7461d = true;
            RegularImmutableMap regularImmutableMapCreate = RegularImmutableMap.create(length, objArrF, this);
            if (!throwIfDuplicateKeys || (aVar = this.f7462e) == null) {
                return regularImmutableMapCreate;
            }
            throw aVar.a();
        }

        private void e(int minCapacity) {
            int i11 = minCapacity * 2;
            Object[] objArr = this.f7459b;
            if (i11 > objArr.length) {
                this.f7459b = Arrays.copyOf(objArr, ImmutableCollection.b.e(objArr.length, i11));
                this.f7461d = false;
            }
        }

        private Object[] f(Object[] localAlternatingKeysAndValues, int size) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = size - 1; i11 >= 0; i11--) {
                Object obj = localAlternatingKeysAndValues[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return localAlternatingKeysAndValues;
            }
            Object[] objArr = new Object[(size - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < size * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = localAlternatingKeysAndValues[i12];
                    Objects.requireNonNull(obj2);
                    objArr[i13] = obj2;
                    i13 = i14 + 1;
                    i12 = i15 + 1;
                    Object obj3 = localAlternatingKeysAndValues[i15];
                    Objects.requireNonNull(obj3);
                    objArr[i14] = obj3;
                }
            }
            return objArr;
        }

        static <V> void k(Object[] alternatingKeysAndValues, int size, Comparator<? super V> valueComparator) {
            Map.Entry[] entryArr = new Map.Entry[size];
            for (int i11 = 0; i11 < size; i11++) {
                int i12 = i11 * 2;
                Object obj = alternatingKeysAndValues[i12];
                Objects.requireNonNull(obj);
                Object obj2 = alternatingKeysAndValues[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, size, Ordering.from(valueComparator).onResultOf(Maps.C()));
            for (int i13 = 0; i13 < size; i13++) {
                int i14 = i13 * 2;
                alternatingKeysAndValues[i14] = entryArr[i13].getKey();
                alternatingKeysAndValues[i14 + 1] = entryArr[i13].getValue();
            }
        }

        public ImmutableMap<K, V> a() {
            return d();
        }

        public ImmutableMap<K, V> c() {
            return b(false);
        }

        public ImmutableMap<K, V> d() {
            return b(true);
        }

        public b<K, V> g(K key, V value) {
            e(this.f7460c + 1);
            l.a(key, value);
            Object[] objArr = this.f7459b;
            int i11 = this.f7460c;
            objArr[i11 * 2] = key;
            objArr[(i11 * 2) + 1] = value;
            this.f7460c = i11 + 1;
            return this;
        }

        public b<K, V> h(Map.Entry<? extends K, ? extends V> entry) {
            return g(entry.getKey(), entry.getValue());
        }

        public b<K, V> i(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            if (entries instanceof Collection) {
                e(this.f7460c + ((Collection) entries).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = entries.iterator();
            while (it.hasNext()) {
                h(it.next());
            }
            return this;
        }

        public b<K, V> j(Map<? extends K, ? extends V> map) {
            return i(map.entrySet());
        }

        b(int initialCapacity) {
            this.f7459b = new Object[initialCapacity * 2];
            this.f7460c = 0;
            this.f7461d = false;
        }
    }

    ImmutableMap() {
    }

    public static <K, V> b<K, V> builder() {
        return new b<>();
    }

    public static <K, V> b<K, V> builderWithExpectedSize(int expectedSize) {
        l.b(expectedSize, "expectedSize");
        return new b<>(expectedSize);
    }

    static void checkNoConflict(boolean safe, String conflictDescription, Object entry1, Object entry2) {
        if (!safe) {
            throw conflictException(conflictDescription, entry1, entry2);
        }
    }

    static IllegalArgumentException conflictException(String conflictDescription, Object entry1, Object entry2) {
        return new IllegalArgumentException("Multiple entries with same " + conflictDescription + ": " + entry1 + " and " + entry2);
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap<K, V> immutableMap = (ImmutableMap) map;
            if (!immutableMap.isPartialView()) {
                return immutableMap;
            }
        }
        return copyOf(map.entrySet());
    }

    static <K, V> Map.Entry<K, V> entryOf(K key, V value) {
        l.a(key, value);
        return new AbstractMap.SimpleImmutableEntry(key, value);
    }

    public static <K, V> ImmutableMap<K, V> of() {
        return (ImmutableMap<K, V>) RegularImmutableMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entries) {
        return copyOf(Arrays.asList(entries));
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public ImmutableSetMultimap<K, V> asMultimap() {
        if (isEmpty()) {
            return ImmutableSetMultimap.of();
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap = this.multimapView;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap2 = new ImmutableSetMultimap<>(new MapViewOfValuesAsSingletonSets(this, null), size(), null);
        this.multimapView = immutableSetMultimap2;
        return immutableSetMultimap2;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return get(key) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return values().contains(value);
    }

    abstract ImmutableSet<Map.Entry<K, V>> createEntrySet();

    abstract ImmutableSet<K> createKeySet();

    abstract ImmutableCollection<V> createValues();

    @Override // java.util.Map
    public boolean equals(Object object) {
        return Maps.h(this, object);
    }

    @Override // java.util.Map
    public abstract V get(Object key);

    @Override // java.util.Map
    public final V getOrDefault(Object key, V defaultValue) {
        V v11 = get(key);
        return v11 != null ? v11 : defaultValue;
    }

    @Override // java.util.Map
    public int hashCode() {
        return Sets.b(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    boolean isHashCodeFast() {
        return false;
    }

    abstract boolean isPartialView();

    g1<K> keyIterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k11, V v11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object o11) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return Maps.x(this);
    }

    Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12) {
        l.a(k12, v12);
        return RegularImmutableMap.create(1, new Object[]{k12, v12});
    }

    @Override // java.util.Map
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<Map.Entry<K, V>> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // java.util.Map
    public ImmutableSet<K> keySet() {
        ImmutableSet<K> immutableSet = this.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<K> immutableSetCreateKeySet = createKeySet();
        this.keySet = immutableSetCreateKeySet;
        return immutableSetCreateKeySet;
    }

    @Override // java.util.Map
    public ImmutableCollection<V> values() {
        ImmutableCollection<V> immutableCollection = this.values;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection<V> immutableCollectionCreateValues = createValues();
        this.values = immutableCollectionCreateValues;
        return immutableCollectionCreateValues;
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12, K k22, V v22) {
        l.a(k12, v12);
        l.a(k22, v22);
        return RegularImmutableMap.create(2, new Object[]{k12, v12, k22, v22});
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        b bVar = new b(entries instanceof Collection ? ((Collection) entries).size() : 4);
        bVar.i(entries);
        return bVar.a();
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        return RegularImmutableMap.create(3, new Object[]{k12, v12, k22, v22, k32, v32});
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        return RegularImmutableMap.create(4, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42});
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        return RegularImmutableMap.create(5, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52});
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        return RegularImmutableMap.create(6, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62});
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        l.a(k72, v72);
        return RegularImmutableMap.create(7, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72});
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        l.a(k72, v72);
        l.a(k82, v82);
        return RegularImmutableMap.create(8, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82});
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        l.a(k72, v72);
        l.a(k82, v82);
        l.a(k92, v92);
        return RegularImmutableMap.create(9, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82, k92, v92});
    }

    public static <K, V> ImmutableMap<K, V> of(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92, K k102, V v102) {
        l.a(k12, v12);
        l.a(k22, v22);
        l.a(k32, v32);
        l.a(k42, v42);
        l.a(k52, v52);
        l.a(k62, v62);
        l.a(k72, v72);
        l.a(k82, v82);
        l.a(k92, v92);
        l.a(k102, v102);
        return RegularImmutableMap.create(10, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82, k92, v92, k102, v102});
    }
}
