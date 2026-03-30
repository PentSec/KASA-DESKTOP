package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements k<K, V>, Serializable {
    private static final int ABSENT = -1;
    private static final int ENDPOINT = -2;
    private transient Set<Map.Entry<K, V>> entrySet;
    private transient int firstInInsertionOrder;
    private transient int[] hashTableKToV;
    private transient int[] hashTableVToK;
    private transient k<V, K> inverse;
    private transient Set<K> keySet;
    transient K[] keys;
    private transient int lastInInsertionOrder;
    transient int modCount;
    private transient int[] nextInBucketKToV;
    private transient int[] nextInBucketVToK;
    private transient int[] nextInInsertionOrder;
    private transient int[] prevInInsertionOrder;
    transient int size;
    private transient Set<V> valueSet;
    transient V[] values;

    static class Inverse<K, V> extends AbstractMap<V, K> implements k<V, K>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Set<Map.Entry<V, K>> f7433a;
        private final HashBiMap<K, V> forward;

        Inverse(HashBiMap<K, V> forward) {
            this.forward = forward;
        }

        private void readObject(ObjectInputStream in2) throws ClassNotFoundException, IOException {
            in2.defaultReadObject();
            ((HashBiMap) this.forward).inverse = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return this.forward.containsValue(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object value) {
            return this.forward.containsKey(value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.f7433a;
            if (set != null) {
                return set;
            }
            d dVar = new d(this.forward);
            this.f7433a = dVar;
            return dVar;
        }

        public K forcePut(V value, K key) {
            return this.forward.putInverse(value, key, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K get(Object key) {
            return this.forward.getInverse(key);
        }

        @Override // com.google.common.collect.k
        public k<K, V> inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K put(V value, K key) {
            return this.forward.putInverse(value, key, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K remove(Object value) {
            return this.forward.removeInverse(value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> values() {
            return this.forward.keySet();
        }
    }

    final class a extends com.google.common.collect.b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f7434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7435b;

        a(int i11) {
            this.f7434a = (K) k0.a(HashBiMap.this.keys[i11]);
            this.f7435b = i11;
        }

        void a() {
            int i11 = this.f7435b;
            if (i11 != -1) {
                HashBiMap hashBiMap = HashBiMap.this;
                if (i11 <= hashBiMap.size && com.google.common.base.i.a(hashBiMap.keys[i11], this.f7434a)) {
                    return;
                }
            }
            this.f7435b = HashBiMap.this.findEntryByKey(this.f7434a);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return this.f7434a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            a();
            int i11 = this.f7435b;
            return i11 == -1 ? (V) k0.b() : (V) k0.a(HashBiMap.this.values[i11]);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V setValue(V v11) {
            a();
            int i11 = this.f7435b;
            if (i11 == -1) {
                HashBiMap.this.put(this.f7434a, v11);
                return (V) k0.b();
            }
            V v12 = (V) k0.a(HashBiMap.this.values[i11]);
            if (com.google.common.base.i.a(v12, v11)) {
                return v11;
            }
            HashBiMap.this.replaceValueInEntry(this.f7435b, v11, false);
            return v12;
        }
    }

    static final class b<K, V> extends com.google.common.collect.b<V, K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final HashBiMap<K, V> f7437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f7438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7439c;

        b(HashBiMap<K, V> hashBiMap, int i11) {
            this.f7437a = hashBiMap;
            this.f7438b = (V) k0.a(hashBiMap.values[i11]);
            this.f7439c = i11;
        }

        private void a() {
            int i11 = this.f7439c;
            if (i11 != -1) {
                HashBiMap<K, V> hashBiMap = this.f7437a;
                if (i11 <= hashBiMap.size && com.google.common.base.i.a(this.f7438b, hashBiMap.values[i11])) {
                    return;
                }
            }
            this.f7439c = this.f7437a.findEntryByValue(this.f7438b);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getKey() {
            return this.f7438b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getValue() {
            a();
            int i11 = this.f7439c;
            return i11 == -1 ? (K) k0.b() : (K) k0.a(this.f7437a.keys[i11]);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K setValue(K k11) {
            a();
            int i11 = this.f7439c;
            if (i11 == -1) {
                this.f7437a.putInverse(this.f7438b, k11, false);
                return (K) k0.b();
            }
            K k12 = (K) k0.a(this.f7437a.keys[i11]);
            if (com.google.common.base.i.a(k12, k11)) {
                return k11;
            }
            this.f7437a.replaceKeyInEntry(this.f7439c, k11, false);
            return k12;
        }
    }

    final class c extends g<K, V, Map.Entry<K, V>> {
        c() {
            super(HashBiMap.this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.HashBiMap.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(int entry) {
            return new a(entry);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            if (!(o11 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o11;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iFindEntryByKey = HashBiMap.this.findEntryByKey(key);
            return iFindEntryByKey != -1 && com.google.common.base.i.a(value, HashBiMap.this.values[iFindEntryByKey]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            if (!(o11 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o11;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = c0.d(key);
            int iFindEntryByKey = HashBiMap.this.findEntryByKey(key, iD);
            if (iFindEntryByKey == -1 || !com.google.common.base.i.a(value, HashBiMap.this.values[iFindEntryByKey])) {
                return false;
            }
            HashBiMap.this.removeEntryKeyHashKnown(iFindEntryByKey, iD);
            return true;
        }
    }

    static class d<K, V> extends g<K, V, Map.Entry<V, K>> {
        d(HashBiMap<K, V> biMap) {
            super(biMap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.HashBiMap.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<V, K> a(int entry) {
            return new b(this.f7443a, entry);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            if (!(o11 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o11;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iFindEntryByValue = this.f7443a.findEntryByValue(key);
            return iFindEntryByValue != -1 && com.google.common.base.i.a(this.f7443a.keys[iFindEntryByValue], value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            if (!(o11 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o11;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = c0.d(key);
            int iFindEntryByValue = this.f7443a.findEntryByValue(key, iD);
            if (iFindEntryByValue == -1 || !com.google.common.base.i.a(this.f7443a.keys[iFindEntryByValue], value)) {
                return false;
            }
            this.f7443a.removeEntryValueHashKnown(iFindEntryByValue, iD);
            return true;
        }
    }

    final class e extends g<K, V, K> {
        e() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.g
        K a(int i11) {
            return (K) k0.a(HashBiMap.this.keys[i11]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            return HashBiMap.this.containsKey(o11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            int iD = c0.d(o11);
            int iFindEntryByKey = HashBiMap.this.findEntryByKey(o11, iD);
            if (iFindEntryByKey == -1) {
                return false;
            }
            HashBiMap.this.removeEntryKeyHashKnown(iFindEntryByKey, iD);
            return true;
        }
    }

    final class f extends g<K, V, V> {
        f() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.g
        V a(int i11) {
            return (V) k0.a(HashBiMap.this.values[i11]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            return HashBiMap.this.containsValue(o11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            int iD = c0.d(o11);
            int iFindEntryByValue = HashBiMap.this.findEntryByValue(o11, iD);
            if (iFindEntryByValue == -1) {
                return false;
            }
            HashBiMap.this.removeEntryValueHashKnown(iFindEntryByValue, iD);
            return true;
        }
    }

    static abstract class g<K, V, T> extends AbstractSet<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final HashBiMap<K, V> f7443a;

        class a implements Iterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f7444a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f7445b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f7446c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f7447d;

            a() {
                this.f7444a = ((HashBiMap) g.this.f7443a).firstInInsertionOrder;
                HashBiMap<K, V> hashBiMap = g.this.f7443a;
                this.f7446c = hashBiMap.modCount;
                this.f7447d = hashBiMap.size;
            }

            private void a() {
                if (g.this.f7443a.modCount != this.f7446c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                a();
                return this.f7444a != -2 && this.f7447d > 0;
            }

            @Override // java.util.Iterator
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T t11 = (T) g.this.a(this.f7444a);
                this.f7445b = this.f7444a;
                this.f7444a = ((HashBiMap) g.this.f7443a).nextInInsertionOrder[this.f7444a];
                this.f7447d--;
                return t11;
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                l.e(this.f7445b != -1);
                g.this.f7443a.removeEntry(this.f7445b);
                int i11 = this.f7444a;
                HashBiMap<K, V> hashBiMap = g.this.f7443a;
                if (i11 == hashBiMap.size) {
                    this.f7444a = this.f7445b;
                }
                this.f7445b = -1;
                this.f7446c = hashBiMap.modCount;
            }
        }

        g(HashBiMap<K, V> biMap) {
            this.f7443a = biMap;
        }

        abstract T a(int entry);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f7443a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<T> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f7443a.size;
        }
    }

    private HashBiMap(int expectedSize) {
        init(expectedSize);
    }

    private int bucket(int hash) {
        return hash & (this.hashTableKToV.length - 1);
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    private static int[] createFilledWithAbsent(int size) {
        int[] iArr = new int[size];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void deleteFromTableKToV(int entry, int keyHash) {
        com.google.common.base.l.d(entry != -1);
        int iBucket = bucket(keyHash);
        int[] iArr = this.hashTableKToV;
        int i11 = iArr[iBucket];
        if (i11 == entry) {
            int[] iArr2 = this.nextInBucketKToV;
            iArr[iBucket] = iArr2[entry];
            iArr2[entry] = -1;
            return;
        }
        int i12 = this.nextInBucketKToV[i11];
        while (true) {
            int i13 = i11;
            i11 = i12;
            if (i11 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.keys[entry]);
            }
            if (i11 == entry) {
                int[] iArr3 = this.nextInBucketKToV;
                iArr3[i13] = iArr3[entry];
                iArr3[entry] = -1;
                return;
            }
            i12 = this.nextInBucketKToV[i11];
        }
    }

    private void deleteFromTableVToK(int entry, int valueHash) {
        com.google.common.base.l.d(entry != -1);
        int iBucket = bucket(valueHash);
        int[] iArr = this.hashTableVToK;
        int i11 = iArr[iBucket];
        if (i11 == entry) {
            int[] iArr2 = this.nextInBucketVToK;
            iArr[iBucket] = iArr2[entry];
            iArr2[entry] = -1;
            return;
        }
        int i12 = this.nextInBucketVToK[i11];
        while (true) {
            int i13 = i11;
            i11 = i12;
            if (i11 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.values[entry]);
            }
            if (i11 == entry) {
                int[] iArr3 = this.nextInBucketVToK;
                iArr3[i13] = iArr3[entry];
                iArr3[entry] = -1;
                return;
            }
            i12 = this.nextInBucketVToK[i11];
        }
    }

    private void ensureCapacity(int i11) {
        int[] iArr = this.nextInBucketKToV;
        if (iArr.length < i11) {
            int iE = ImmutableCollection.b.e(iArr.length, i11);
            this.keys = (K[]) Arrays.copyOf(this.keys, iE);
            this.values = (V[]) Arrays.copyOf(this.values, iE);
            this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, iE);
            this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, iE);
            this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, iE);
            this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, iE);
        }
        if (this.hashTableKToV.length < i11) {
            int iA = c0.a(i11, 1.0d);
            this.hashTableKToV = createFilledWithAbsent(iA);
            this.hashTableVToK = createFilledWithAbsent(iA);
            for (int i12 = 0; i12 < this.size; i12++) {
                int iBucket = bucket(c0.d(this.keys[i12]));
                int[] iArr2 = this.nextInBucketKToV;
                int[] iArr3 = this.hashTableKToV;
                iArr2[i12] = iArr3[iBucket];
                iArr3[iBucket] = i12;
                int iBucket2 = bucket(c0.d(this.values[i12]));
                int[] iArr4 = this.nextInBucketVToK;
                int[] iArr5 = this.hashTableVToK;
                iArr4[i12] = iArr5[iBucket2];
                iArr5[iBucket2] = i12;
            }
        }
    }

    private static int[] expandAndFillWithAbsent(int[] array, int newSize) {
        int length = array.length;
        int[] iArrCopyOf = Arrays.copyOf(array, newSize);
        Arrays.fill(iArrCopyOf, length, newSize, -1);
        return iArrCopyOf;
    }

    private void insertIntoTableKToV(int entry, int keyHash) {
        com.google.common.base.l.d(entry != -1);
        int iBucket = bucket(keyHash);
        int[] iArr = this.nextInBucketKToV;
        int[] iArr2 = this.hashTableKToV;
        iArr[entry] = iArr2[iBucket];
        iArr2[iBucket] = entry;
    }

    private void insertIntoTableVToK(int entry, int valueHash) {
        com.google.common.base.l.d(entry != -1);
        int iBucket = bucket(valueHash);
        int[] iArr = this.nextInBucketVToK;
        int[] iArr2 = this.hashTableVToK;
        iArr[entry] = iArr2[iBucket];
        iArr2[iBucket] = entry;
    }

    private void moveEntryToIndex(int src, int dest) {
        int i11;
        int i12;
        if (src == dest) {
            return;
        }
        int i13 = this.prevInInsertionOrder[src];
        int i14 = this.nextInInsertionOrder[src];
        setSucceeds(i13, dest);
        setSucceeds(dest, i14);
        K[] kArr = this.keys;
        K k11 = kArr[src];
        V[] vArr = this.values;
        V v11 = vArr[src];
        kArr[dest] = k11;
        vArr[dest] = v11;
        int iBucket = bucket(c0.d(k11));
        int[] iArr = this.hashTableKToV;
        int i15 = iArr[iBucket];
        if (i15 == src) {
            iArr[iBucket] = dest;
        } else {
            int i16 = this.nextInBucketKToV[i15];
            while (true) {
                i11 = i15;
                i15 = i16;
                if (i15 == src) {
                    break;
                } else {
                    i16 = this.nextInBucketKToV[i15];
                }
            }
            this.nextInBucketKToV[i11] = dest;
        }
        int[] iArr2 = this.nextInBucketKToV;
        iArr2[dest] = iArr2[src];
        iArr2[src] = -1;
        int iBucket2 = bucket(c0.d(v11));
        int[] iArr3 = this.hashTableVToK;
        int i17 = iArr3[iBucket2];
        if (i17 == src) {
            iArr3[iBucket2] = dest;
        } else {
            int i18 = this.nextInBucketVToK[i17];
            while (true) {
                i12 = i17;
                i17 = i18;
                if (i17 == src) {
                    break;
                } else {
                    i18 = this.nextInBucketVToK[i17];
                }
            }
            this.nextInBucketVToK[i12] = dest;
        }
        int[] iArr4 = this.nextInBucketVToK;
        iArr4[dest] = iArr4[src];
        iArr4[src] = -1;
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int iH = u0.h(stream);
        init(16);
        u0.c(this, stream, iH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceKeyInEntry(int entry, K newKey, boolean force) {
        int i11;
        com.google.common.base.l.d(entry != -1);
        int iD = c0.d(newKey);
        int iFindEntryByKey = findEntryByKey(newKey, iD);
        int i12 = this.lastInInsertionOrder;
        if (iFindEntryByKey == -1) {
            i11 = -2;
        } else {
            if (!force) {
                throw new IllegalArgumentException("Key already present in map: " + newKey);
            }
            i12 = this.prevInInsertionOrder[iFindEntryByKey];
            i11 = this.nextInInsertionOrder[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iD);
            if (entry == this.size) {
                entry = iFindEntryByKey;
            }
        }
        if (i12 == entry) {
            i12 = this.prevInInsertionOrder[entry];
        } else if (i12 == this.size) {
            i12 = iFindEntryByKey;
        }
        if (i11 == entry) {
            iFindEntryByKey = this.nextInInsertionOrder[entry];
        } else if (i11 != this.size) {
            iFindEntryByKey = i11;
        }
        setSucceeds(this.prevInInsertionOrder[entry], this.nextInInsertionOrder[entry]);
        deleteFromTableKToV(entry, c0.d(this.keys[entry]));
        this.keys[entry] = newKey;
        insertIntoTableKToV(entry, c0.d(newKey));
        setSucceeds(i12, entry);
        setSucceeds(entry, iFindEntryByKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceValueInEntry(int entry, V newValue, boolean force) {
        com.google.common.base.l.d(entry != -1);
        int iD = c0.d(newValue);
        int iFindEntryByValue = findEntryByValue(newValue, iD);
        if (iFindEntryByValue != -1) {
            if (!force) {
                throw new IllegalArgumentException("Value already present in map: " + newValue);
            }
            removeEntryValueHashKnown(iFindEntryByValue, iD);
            if (entry == this.size) {
                entry = iFindEntryByValue;
            }
        }
        deleteFromTableVToK(entry, c0.d(this.values[entry]));
        this.values[entry] = newValue;
        insertIntoTableVToK(entry, iD);
    }

    private void setSucceeds(int prev, int next) {
        if (prev == -2) {
            this.firstInInsertionOrder = next;
        } else {
            this.nextInInsertionOrder[prev] = next;
        }
        if (next == -2) {
            this.lastInInsertionOrder = prev;
        } else {
            this.prevInInsertionOrder[next] = prev;
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        u0.i(this, stream);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.hashTableKToV, -1);
        Arrays.fill(this.hashTableVToK, -1);
        Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return findEntryByKey(key) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        return findEntryByValue(value) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        c cVar = new c();
        this.entrySet = cVar;
        return cVar;
    }

    int findEntry(Object o11, int oHash, int[] hashTable, int[] nextInBucket, Object[] array) {
        int i11 = hashTable[bucket(oHash)];
        while (i11 != -1) {
            if (com.google.common.base.i.a(array[i11], o11)) {
                return i11;
            }
            i11 = nextInBucket[i11];
        }
        return -1;
    }

    int findEntryByKey(Object key) {
        return findEntryByKey(key, c0.d(key));
    }

    int findEntryByValue(Object value) {
        return findEntryByValue(value, c0.d(value));
    }

    public V forcePut(K key, V value) {
        return put(key, value, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        int iFindEntryByKey = findEntryByKey(key);
        if (iFindEntryByKey == -1) {
            return null;
        }
        return this.values[iFindEntryByKey];
    }

    K getInverse(Object value) {
        int iFindEntryByValue = findEntryByValue(value);
        if (iFindEntryByValue == -1) {
            return null;
        }
        return this.keys[iFindEntryByValue];
    }

    void init(int i11) {
        l.b(i11, "expectedSize");
        int iA = c0.a(i11, 1.0d);
        this.size = 0;
        this.keys = (K[]) new Object[i11];
        this.values = (V[]) new Object[i11];
        this.hashTableKToV = createFilledWithAbsent(iA);
        this.hashTableVToK = createFilledWithAbsent(iA);
        this.nextInBucketKToV = createFilledWithAbsent(i11);
        this.nextInBucketVToK = createFilledWithAbsent(i11);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = createFilledWithAbsent(i11);
        this.nextInInsertionOrder = createFilledWithAbsent(i11);
    }

    @Override // com.google.common.collect.k
    public k<V, K> inverse() {
        k<V, K> kVar = this.inverse;
        if (kVar != null) {
            return kVar;
        }
        Inverse inverse = new Inverse(this);
        this.inverse = inverse;
        return inverse;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        e eVar = new e();
        this.keySet = eVar;
        return eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        return put(key, value, false);
    }

    K putInverse(V value, K key, boolean force) {
        int iD = c0.d(value);
        int iFindEntryByValue = findEntryByValue(value, iD);
        if (iFindEntryByValue != -1) {
            K k11 = this.keys[iFindEntryByValue];
            if (com.google.common.base.i.a(k11, key)) {
                return key;
            }
            replaceKeyInEntry(iFindEntryByValue, key, force);
            return k11;
        }
        int i11 = this.lastInInsertionOrder;
        int iD2 = c0.d(key);
        int iFindEntryByKey = findEntryByKey(key, iD2);
        if (!force) {
            com.google.common.base.l.k(iFindEntryByKey == -1, "Key already present: %s", key);
        } else if (iFindEntryByKey != -1) {
            i11 = this.prevInInsertionOrder[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iD2);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i12 = this.size;
        kArr[i12] = key;
        this.values[i12] = value;
        insertIntoTableKToV(i12, iD2);
        insertIntoTableVToK(this.size, iD);
        int i13 = i11 == -2 ? this.firstInInsertionOrder : this.nextInInsertionOrder[i11];
        setSucceeds(i11, this.size);
        setSucceeds(this.size, i13);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        int iD = c0.d(key);
        int iFindEntryByKey = findEntryByKey(key, iD);
        if (iFindEntryByKey == -1) {
            return null;
        }
        V v11 = this.values[iFindEntryByKey];
        removeEntryKeyHashKnown(iFindEntryByKey, iD);
        return v11;
    }

    void removeEntry(int entry) {
        removeEntryKeyHashKnown(entry, c0.d(this.keys[entry]));
    }

    void removeEntryKeyHashKnown(int entry, int keyHash) {
        removeEntry(entry, keyHash, c0.d(this.values[entry]));
    }

    void removeEntryValueHashKnown(int entry, int valueHash) {
        removeEntry(entry, c0.d(this.keys[entry]), valueHash);
    }

    K removeInverse(Object value) {
        int iD = c0.d(value);
        int iFindEntryByValue = findEntryByValue(value, iD);
        if (iFindEntryByValue == -1) {
            return null;
        }
        K k11 = this.keys[iFindEntryByValue];
        removeEntryValueHashKnown(iFindEntryByValue, iD);
        return k11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public static <K, V> HashBiMap<K, V> create(int expectedSize) {
        return new HashBiMap<>(expectedSize);
    }

    private void removeEntry(int entry, int keyHash, int valueHash) {
        com.google.common.base.l.d(entry != -1);
        deleteFromTableKToV(entry, keyHash);
        deleteFromTableVToK(entry, valueHash);
        setSucceeds(this.prevInInsertionOrder[entry], this.nextInInsertionOrder[entry]);
        moveEntryToIndex(this.size - 1, entry);
        K[] kArr = this.keys;
        int i11 = this.size;
        kArr[i11 - 1] = null;
        this.values[i11 - 1] = null;
        this.size = i11 - 1;
        this.modCount++;
    }

    int findEntryByKey(Object key, int keyHash) {
        return findEntry(key, keyHash, this.hashTableKToV, this.nextInBucketKToV, this.keys);
    }

    int findEntryByValue(Object value, int valueHash) {
        return findEntry(value, valueHash, this.hashTableVToK, this.nextInBucketVToK, this.values);
    }

    V put(K key, V value, boolean force) {
        int iD = c0.d(key);
        int iFindEntryByKey = findEntryByKey(key, iD);
        if (iFindEntryByKey != -1) {
            V v11 = this.values[iFindEntryByKey];
            if (com.google.common.base.i.a(v11, value)) {
                return value;
            }
            replaceValueInEntry(iFindEntryByKey, value, force);
            return v11;
        }
        int iD2 = c0.d(value);
        int iFindEntryByValue = findEntryByValue(value, iD2);
        if (!force) {
            com.google.common.base.l.k(iFindEntryByValue == -1, "Value already present: %s", value);
        } else if (iFindEntryByValue != -1) {
            removeEntryValueHashKnown(iFindEntryByValue, iD2);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i11 = this.size;
        kArr[i11] = key;
        this.values[i11] = value;
        insertIntoTableKToV(i11, iD);
        insertIntoTableVToK(this.size, iD2);
        setSucceeds(this.lastInInsertionOrder, this.size);
        setSucceeds(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.valueSet = fVar;
        return fVar;
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> hashBiMapCreate = create(map.size());
        hashBiMapCreate.putAll(map);
        return hashBiMapCreate;
    }
}
