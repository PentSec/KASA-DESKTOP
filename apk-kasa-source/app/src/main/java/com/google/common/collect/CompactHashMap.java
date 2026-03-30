package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f7371g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f7372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f7373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient int f7374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Set<K> f7375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Set<Map.Entry<K, V>> f7376e;
    transient int[] entries;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient Collection<V> f7377f;
    transient Object[] keys;
    transient Object[] values;

    class a extends CompactHashMap<K, V>.e<K> {
        a() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        K b(int i11) {
            return (K) CompactHashMap.this.d(i11);
        }
    }

    class b extends CompactHashMap<K, V>.e<Map.Entry<K, V>> {
        b() {
            super(CompactHashMap.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.CompactHashMap.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> b(int entry) {
            return new g(entry);
        }
    }

    class c extends CompactHashMap<K, V>.e<V> {
        c() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        V b(int i11) {
            return (V) CompactHashMap.this.p(i11);
        }
    }

    class d extends AbstractSet<Map.Entry<K, V>> {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().contains(o11);
            }
            if (!(o11 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o11;
            int iC = CompactHashMap.this.c(entry.getKey());
            return iC != -1 && com.google.common.base.i.a(CompactHashMap.this.p(iC), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return CompactHashMap.this.entrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().remove(o11);
            }
            if (!(o11 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o11;
            if (CompactHashMap.this.needsAllocArrays()) {
                return false;
            }
            int iB = CompactHashMap.this.b();
            int iF = n.f(entry.getKey(), entry.getValue(), iB, CompactHashMap.this.h(), CompactHashMap.this.f(), CompactHashMap.this.g(), CompactHashMap.this.i());
            if (iF == -1) {
                return false;
            }
            CompactHashMap.this.moveLastEntry(iF, iB);
            CompactHashMap.access$1210(CompactHashMap.this);
            CompactHashMap.this.incrementModCount();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    class f extends AbstractSet<K> {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            return CompactHashMap.this.containsKey(o11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return CompactHashMap.this.keySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().remove(o11) : CompactHashMap.this.e(o11) != CompactHashMap.f7371g;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    final class g extends com.google.common.collect.b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f7387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7388b;

        g(int i11) {
            this.f7387a = (K) CompactHashMap.this.d(i11);
            this.f7388b = i11;
        }

        private void a() {
            int i11 = this.f7388b;
            if (i11 == -1 || i11 >= CompactHashMap.this.size() || !com.google.common.base.i.a(this.f7387a, CompactHashMap.this.d(this.f7388b))) {
                this.f7388b = CompactHashMap.this.c(this.f7387a);
            }
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return this.f7387a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return (V) k0.a(mapDelegateOrNull.get(this.f7387a));
            }
            a();
            int i11 = this.f7388b;
            return i11 == -1 ? (V) k0.b() : (V) CompactHashMap.this.p(i11);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V setValue(V v11) {
            Map<K, V> mapDelegateOrNull = CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return (V) k0.a(mapDelegateOrNull.put(this.f7387a, v11));
            }
            a();
            int i11 = this.f7388b;
            if (i11 == -1) {
                CompactHashMap.this.put(this.f7387a, v11);
                return (V) k0.b();
            }
            V v12 = (V) CompactHashMap.this.p(i11);
            CompactHashMap.this.o(this.f7388b, v11);
            return v12;
        }
    }

    class h extends AbstractCollection<V> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return CompactHashMap.this.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    CompactHashMap() {
        init(3);
    }

    private int a(int i11) {
        return f()[i11];
    }

    static /* synthetic */ int access$1210(CompactHashMap compactHashMap) {
        int i11 = compactHashMap.f7374c;
        compactHashMap.f7374c = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b() {
        return (1 << (this.f7373b & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c(Object key) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iD = c0.d(key);
        int iB = b();
        int iH = n.h(h(), iD & iB);
        if (iH == 0) {
            return -1;
        }
        int iB2 = n.b(iD, iB);
        do {
            int i11 = iH - 1;
            int iA = a(i11);
            if (n.b(iA, iB) == iB2 && com.google.common.base.i.a(key, d(i11))) {
                return i11;
            }
            iH = n.c(iA, iB);
        } while (iH != 0);
        return -1;
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int expectedSize) {
        return new CompactHashMap<>(expectedSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K d(int i11) {
        return (K) g()[i11];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object e(Object key) {
        if (needsAllocArrays()) {
            return f7371g;
        }
        int iB = b();
        int iF = n.f(key, null, iB, h(), f(), g(), null);
        if (iF == -1) {
            return f7371g;
        }
        V vP = p(iF);
        moveLastEntry(iF, iB);
        this.f7374c--;
        incrementModCount();
        return vP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] f() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] g() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object h() {
        Object obj = this.f7372a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] i() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void j(int newSize) {
        int iMin;
        int length = f().length;
        if (newSize <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        resizeEntries(iMin);
    }

    private int k(int oldMask, int newCapacity, int targetHash, int targetEntryIndex) {
        Object objA = n.a(newCapacity);
        int i11 = newCapacity - 1;
        if (targetEntryIndex != 0) {
            n.i(objA, targetHash & i11, targetEntryIndex + 1);
        }
        Object objH = h();
        int[] iArrF = f();
        for (int i12 = 0; i12 <= oldMask; i12++) {
            int iH = n.h(objH, i12);
            while (iH != 0) {
                int i13 = iH - 1;
                int i14 = iArrF[i13];
                int iB = n.b(i14, oldMask) | i12;
                int i15 = iB & i11;
                int iH2 = n.h(objA, i15);
                n.i(objA, i15, iH);
                iArrF[i13] = n.d(iB, iH2, i11);
                iH = n.c(i14, oldMask);
            }
        }
        this.f7372a = objA;
        m(i11);
        return i11;
    }

    private void l(int i11, int value) {
        f()[i11] = value;
    }

    private void m(int mask) {
        this.f7373b = n.d(this.f7373b, 32 - Integer.numberOfLeadingZeros(mask), 31);
    }

    private void n(int i11, K key) {
        g()[i11] = key;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i11, V value) {
        i()[i11] = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V p(int i11) {
        return (V) i()[i11];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i11 = stream.readInt();
        if (i11 < 0) {
            throw new InvalidObjectException("Invalid size: " + i11);
        }
        init(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            put(stream.readObject(), stream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Iterator<Map.Entry<K, V>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map.Entry<K, V> next = itEntrySetIterator.next();
            stream.writeObject(next.getKey());
            stream.writeObject(next.getValue());
        }
    }

    int adjustAfterRemove(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    int allocArrays() {
        com.google.common.base.l.x(needsAllocArrays(), "Arrays already allocated");
        int i11 = this.f7373b;
        int iJ = n.j(i11);
        this.f7372a = n.a(iJ);
        m(iJ - 1);
        this.entries = new int[i11];
        this.keys = new Object[i11];
        this.values = new Object[i11];
        return i11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.f7373b = Ints.e(size(), 3, 1073741823);
            mapDelegateOrNull.clear();
            this.f7372a = null;
            this.f7374c = 0;
            return;
        }
        Arrays.fill(g(), 0, this.f7374c, (Object) null);
        Arrays.fill(i(), 0, this.f7374c, (Object) null);
        n.g(h());
        Arrays.fill(f(), 0, this.f7374c, 0);
        this.f7374c = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.containsKey(key) : c(key) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(value);
        }
        for (int i11 = 0; i11 < this.f7374c; i11++) {
            if (com.google.common.base.i.a(value, p(i11))) {
                return true;
            }
        }
        return false;
    }

    Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(b() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(d(iFirstEntryIndex), p(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.f7372a = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    Set<Map.Entry<K, V>> createEntrySet() {
        return new d();
    }

    Map<K, V> createHashFloodingResistantDelegate(int tableSize) {
        return new LinkedHashMap(tableSize, 1.0f);
    }

    Set<K> createKeySet() {
        return new f();
    }

    Collection<V> createValues() {
        return new h();
    }

    Map<K, V> delegateOrNull() {
        Object obj = this.f7372a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f7376e;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
        this.f7376e = setCreateEntrySet;
        return setCreateEntrySet;
    }

    Iterator<Map.Entry<K, V>> entrySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new b();
    }

    int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(key);
        }
        int iC = c(key);
        if (iC == -1) {
            return null;
        }
        accessEntry(iC);
        return p(iC);
    }

    int getSuccessor(int entryIndex) {
        int i11 = entryIndex + 1;
        if (i11 < this.f7374c) {
            return i11;
        }
        return -1;
    }

    void incrementModCount() {
        this.f7373b += 32;
    }

    void init(int expectedSize) {
        com.google.common.base.l.e(expectedSize >= 0, "Expected size must be >= 0");
        this.f7373b = Ints.e(expectedSize, 1, 1073741823);
    }

    void insertEntry(int entryIndex, K key, V value, int hash, int mask) {
        l(entryIndex, n.d(hash, 0, mask));
        n(entryIndex, key);
        o(entryIndex, value);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f7375d;
        if (set != null) {
            return set;
        }
        Set<K> setCreateKeySet = createKeySet();
        this.f7375d = setCreateKeySet;
        return setCreateKeySet;
    }

    Iterator<K> keySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new a();
    }

    void moveLastEntry(int dstIndex, int mask) {
        Object objH = h();
        int[] iArrF = f();
        Object[] objArrG = g();
        Object[] objArrI = i();
        int size = size() - 1;
        if (dstIndex >= size) {
            objArrG[dstIndex] = null;
            objArrI[dstIndex] = null;
            iArrF[dstIndex] = 0;
            return;
        }
        Object obj = objArrG[size];
        objArrG[dstIndex] = obj;
        objArrI[dstIndex] = objArrI[size];
        objArrG[size] = null;
        objArrI[size] = null;
        iArrF[dstIndex] = iArrF[size];
        iArrF[size] = 0;
        int iD = c0.d(obj) & mask;
        int iH = n.h(objH, iD);
        int i11 = size + 1;
        if (iH == i11) {
            n.i(objH, iD, dstIndex + 1);
            return;
        }
        while (true) {
            int i12 = iH - 1;
            int i13 = iArrF[i12];
            int iC = n.c(i13, mask);
            if (iC == i11) {
                iArrF[i12] = n.d(i13, dstIndex + 1, mask);
                return;
            }
            iH = iC;
        }
    }

    boolean needsAllocArrays() {
        return this.f7372a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        int iK;
        int i11;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(k11, v11);
        }
        int[] iArrF = f();
        Object[] objArrG = g();
        Object[] objArrI = i();
        int i12 = this.f7374c;
        int i13 = i12 + 1;
        int iD = c0.d(k11);
        int iB = b();
        int i14 = iD & iB;
        int iH = n.h(h(), i14);
        if (iH != 0) {
            int iB2 = n.b(iD, iB);
            int i15 = 0;
            while (true) {
                int i16 = iH - 1;
                int i17 = iArrF[i16];
                if (n.b(i17, iB) == iB2 && com.google.common.base.i.a(k11, objArrG[i16])) {
                    V v12 = (V) objArrI[i16];
                    objArrI[i16] = v11;
                    accessEntry(i16);
                    return v12;
                }
                int iC = n.c(i17, iB);
                i15++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i15 >= 9) {
                        return convertToHashFloodingResistantImplementation().put(k11, v11);
                    }
                    if (i13 > iB) {
                        iK = k(iB, n.e(iB), iD, i12);
                    } else {
                        iArrF[i16] = n.d(i17, i13, iB);
                    }
                }
            }
            i11 = iB;
        } else if (i13 > iB) {
            iK = k(iB, n.e(iB), iD, i12);
            i11 = iK;
        } else {
            n.i(h(), i14, i13);
            i11 = iB;
        }
        j(i13);
        insertEntry(i12, k11, v11, iD, i11);
        this.f7374c = i13;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        V v11 = (V) e(obj);
        if (v11 == f7371g) {
            return null;
        }
        return v11;
    }

    void resizeEntries(int newCapacity) {
        this.entries = Arrays.copyOf(f(), newCapacity);
        this.keys = Arrays.copyOf(g(), newCapacity);
        this.values = Arrays.copyOf(i(), newCapacity);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.f7374c;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.f7372a = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i11 = this.f7374c;
        if (i11 < f().length) {
            resizeEntries(i11);
        }
        int iJ = n.j(i11);
        int iB = b();
        if (iJ < iB) {
            k(iB, iJ, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f7377f;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.f7377f = collectionCreateValues;
        return collectionCreateValues;
    }

    Iterator<V> valuesIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new c();
    }

    CompactHashMap(int expectedSize) {
        init(expectedSize);
    }

    private abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7384c;

        private e() {
            this.f7382a = CompactHashMap.this.f7373b;
            this.f7383b = CompactHashMap.this.firstEntryIndex();
            this.f7384c = -1;
        }

        private void a() {
            if (CompactHashMap.this.f7373b != this.f7382a) {
                throw new ConcurrentModificationException();
            }
        }

        abstract T b(int entry);

        void c() {
            this.f7382a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7383b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i11 = this.f7383b;
            this.f7384c = i11;
            T tB = b(i11);
            this.f7383b = CompactHashMap.this.getSuccessor(this.f7383b);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            l.e(this.f7384c >= 0);
            c();
            CompactHashMap compactHashMap = CompactHashMap.this;
            compactHashMap.remove(compactHashMap.d(this.f7384c));
            this.f7383b = CompactHashMap.this.adjustAfterRemove(this.f7383b, this.f7384c);
            this.f7384c = -1;
        }

        /* synthetic */ e(CompactHashMap compactHashMap, a aVar) {
            this();
        }
    }

    void accessEntry(int index) {
    }
}
