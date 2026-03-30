package com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new a();
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.d entrySet;
    final g<K, V> header;
    private LinkedHashTreeMap<K, V>.e keySet;
    int modCount;
    int size;
    g<K, V>[] table;
    int threshold;

    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    static final class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g<K, V> f8128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8131d;

        b() {
        }

        void a(g<K, V> gVar) {
            gVar.f8143c = null;
            gVar.f8141a = null;
            gVar.f8142b = null;
            gVar.f8149k = 1;
            int i11 = this.f8129b;
            if (i11 > 0) {
                int i12 = this.f8131d;
                if ((i12 & 1) == 0) {
                    this.f8131d = i12 + 1;
                    this.f8129b = i11 - 1;
                    this.f8130c++;
                }
            }
            gVar.f8141a = this.f8128a;
            this.f8128a = gVar;
            int i13 = this.f8131d + 1;
            this.f8131d = i13;
            int i14 = this.f8129b;
            if (i14 > 0 && (i13 & 1) == 0) {
                this.f8131d = i13 + 1;
                this.f8129b = i14 - 1;
                this.f8130c++;
            }
            int i15 = 4;
            while (true) {
                int i16 = i15 - 1;
                if ((this.f8131d & i16) != i16) {
                    return;
                }
                int i17 = this.f8130c;
                if (i17 == 0) {
                    g<K, V> gVar2 = this.f8128a;
                    g<K, V> gVar3 = gVar2.f8141a;
                    g<K, V> gVar4 = gVar3.f8141a;
                    gVar3.f8141a = gVar4.f8141a;
                    this.f8128a = gVar3;
                    gVar3.f8142b = gVar4;
                    gVar3.f8143c = gVar2;
                    gVar3.f8149k = gVar2.f8149k + 1;
                    gVar4.f8141a = gVar3;
                    gVar2.f8141a = gVar3;
                } else if (i17 == 1) {
                    g<K, V> gVar5 = this.f8128a;
                    g<K, V> gVar6 = gVar5.f8141a;
                    this.f8128a = gVar6;
                    gVar6.f8143c = gVar5;
                    gVar6.f8149k = gVar5.f8149k + 1;
                    gVar5.f8141a = gVar6;
                    this.f8130c = 0;
                } else if (i17 == 2) {
                    this.f8130c = 0;
                }
                i15 *= 2;
            }
        }

        void b(int i11) {
            this.f8129b = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
            this.f8131d = 0;
            this.f8130c = 0;
            this.f8128a = null;
        }

        g<K, V> c() {
            g<K, V> gVar = this.f8128a;
            if (gVar.f8141a == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    static class c<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g<K, V> f8132a;

        c() {
        }

        public g<K, V> a() {
            g<K, V> gVar = this.f8132a;
            if (gVar == null) {
                return null;
            }
            g<K, V> gVar2 = gVar.f8141a;
            gVar.f8141a = null;
            g<K, V> gVar3 = gVar.f8143c;
            while (true) {
                g<K, V> gVar4 = gVar2;
                gVar2 = gVar3;
                if (gVar2 == null) {
                    this.f8132a = gVar4;
                    return gVar;
                }
                gVar2.f8141a = gVar4;
                gVar3 = gVar2.f8142b;
            }
        }

        void b(g<K, V> gVar) {
            g<K, V> gVar2 = null;
            while (gVar != null) {
                gVar.f8141a = gVar2;
                gVar2 = gVar;
                gVar = gVar.f8142b;
            }
            this.f8132a = gVar2;
        }
    }

    final class d extends AbstractSet<Map.Entry<K, V>> {

        class a extends LinkedHashTreeMap<K, V>.f<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            g<K, V> gVarFindByEntry;
            if (!(obj instanceof Map.Entry) || (gVarFindByEntry = LinkedHashTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.removeInternal(gVarFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    final class e extends AbstractSet<K> {

        class a extends LinkedHashTreeMap<K, V>.f<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f8146f;
            }
        }

        e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    private abstract class f<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f8137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f8138b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8139c;

        f() {
            this.f8137a = LinkedHashTreeMap.this.header.f8144d;
            this.f8139c = LinkedHashTreeMap.this.modCount;
        }

        final g<K, V> a() {
            g<K, V> gVar = this.f8137a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (gVar == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.modCount != this.f8139c) {
                throw new ConcurrentModificationException();
            }
            this.f8137a = gVar.f8144d;
            this.f8138b = gVar;
            return gVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f8137a != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            g<K, V> gVar = this.f8138b;
            if (gVar == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap.this.removeInternal(gVar, true);
            this.f8138b = null;
            this.f8139c = LinkedHashTreeMap.this.modCount;
        }
    }

    public LinkedHashTreeMap() {
        this(NATURAL_ORDER);
    }

    private void doubleCapacity() {
        g<K, V>[] gVarArrDoubleCapacity = doubleCapacity(this.table);
        this.table = gVarArrDoubleCapacity;
        this.threshold = (gVarArrDoubleCapacity.length / 2) + (gVarArrDoubleCapacity.length / 4);
    }

    private boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void rebalance(g<K, V> gVar, boolean z11) {
        while (gVar != null) {
            g<K, V> gVar2 = gVar.f8142b;
            g<K, V> gVar3 = gVar.f8143c;
            int i11 = gVar2 != null ? gVar2.f8149k : 0;
            int i12 = gVar3 != null ? gVar3.f8149k : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                g<K, V> gVar4 = gVar3.f8142b;
                g<K, V> gVar5 = gVar3.f8143c;
                int i14 = (gVar4 != null ? gVar4.f8149k : 0) - (gVar5 != null ? gVar5.f8149k : 0);
                if (i14 == -1 || (i14 == 0 && !z11)) {
                    rotateLeft(gVar);
                } else {
                    rotateRight(gVar3);
                    rotateLeft(gVar);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                g<K, V> gVar6 = gVar2.f8142b;
                g<K, V> gVar7 = gVar2.f8143c;
                int i15 = (gVar6 != null ? gVar6.f8149k : 0) - (gVar7 != null ? gVar7.f8149k : 0);
                if (i15 == 1 || (i15 == 0 && !z11)) {
                    rotateRight(gVar);
                } else {
                    rotateLeft(gVar2);
                    rotateRight(gVar);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                gVar.f8149k = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                gVar.f8149k = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            gVar = gVar.f8141a;
        }
    }

    private void replaceInParent(g<K, V> gVar, g<K, V> gVar2) {
        g<K, V> gVar3 = gVar.f8141a;
        gVar.f8141a = null;
        if (gVar2 != null) {
            gVar2.f8141a = gVar3;
        }
        if (gVar3 == null) {
            int i11 = gVar.f8147g;
            this.table[i11 & (r0.length - 1)] = gVar2;
        } else if (gVar3.f8142b == gVar) {
            gVar3.f8142b = gVar2;
        } else {
            gVar3.f8143c = gVar2;
        }
    }

    private void rotateLeft(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f8142b;
        g<K, V> gVar3 = gVar.f8143c;
        g<K, V> gVar4 = gVar3.f8142b;
        g<K, V> gVar5 = gVar3.f8143c;
        gVar.f8143c = gVar4;
        if (gVar4 != null) {
            gVar4.f8141a = gVar;
        }
        replaceInParent(gVar, gVar3);
        gVar3.f8142b = gVar;
        gVar.f8141a = gVar3;
        int iMax = Math.max(gVar2 != null ? gVar2.f8149k : 0, gVar4 != null ? gVar4.f8149k : 0) + 1;
        gVar.f8149k = iMax;
        gVar3.f8149k = Math.max(iMax, gVar5 != null ? gVar5.f8149k : 0) + 1;
    }

    private void rotateRight(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f8142b;
        g<K, V> gVar3 = gVar.f8143c;
        g<K, V> gVar4 = gVar2.f8142b;
        g<K, V> gVar5 = gVar2.f8143c;
        gVar.f8142b = gVar5;
        if (gVar5 != null) {
            gVar5.f8141a = gVar;
        }
        replaceInParent(gVar, gVar2);
        gVar2.f8143c = gVar;
        gVar.f8141a = gVar2;
        int iMax = Math.max(gVar3 != null ? gVar3.f8149k : 0, gVar5 != null ? gVar5.f8149k : 0) + 1;
        gVar.f8149k = iMax;
        gVar2.f8149k = Math.max(iMax, gVar4 != null ? gVar4.f8149k : 0) + 1;
    }

    private static int secondaryHash(int i11) {
        int i12 = i11 ^ ((i11 >>> 20) ^ (i11 >>> 12));
        return (i12 >>> 4) ^ ((i12 >>> 7) ^ i12);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        g<K, V> gVar = this.header;
        g<K, V> gVar2 = gVar.f8144d;
        while (gVar2 != gVar) {
            g<K, V> gVar3 = gVar2.f8144d;
            gVar2.f8145e = null;
            gVar2.f8144d = null;
            gVar2 = gVar3;
        }
        gVar.f8145e = gVar;
        gVar.f8144d = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.d dVar = this.entrySet;
        if (dVar != null) {
            return dVar;
        }
        LinkedHashTreeMap<K, V>.d dVar2 = new d();
        this.entrySet = dVar2;
        return dVar2;
    }

    g<K, V> find(K k11, boolean z11) {
        int iCompareTo;
        g<K, V> gVar;
        Comparator<? super K> comparator = this.comparator;
        g<K, V>[] gVarArr = this.table;
        int iSecondaryHash = secondaryHash(k11.hashCode());
        int length = (gVarArr.length - 1) & iSecondaryHash;
        g<K, V> gVar2 = gVarArr[length];
        if (gVar2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k11 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(gVar2.f8146f) : comparator.compare(k11, gVar2.f8146f);
                if (iCompareTo == 0) {
                    return gVar2;
                }
                g<K, V> gVar3 = iCompareTo < 0 ? gVar2.f8142b : gVar2.f8143c;
                if (gVar3 == null) {
                    break;
                }
                gVar2 = gVar3;
            }
        } else {
            iCompareTo = 0;
        }
        g<K, V> gVar4 = gVar2;
        int i11 = iCompareTo;
        if (!z11) {
            return null;
        }
        g<K, V> gVar5 = this.header;
        if (gVar4 != null) {
            gVar = new g<>(gVar4, k11, iSecondaryHash, gVar5, gVar5.f8145e);
            if (i11 < 0) {
                gVar4.f8142b = gVar;
            } else {
                gVar4.f8143c = gVar;
            }
            rebalance(gVar4, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            gVar = new g<>(gVar4, k11, iSecondaryHash, gVar5, gVar5.f8145e);
            gVarArr[length] = gVar;
        }
        int i12 = this.size;
        this.size = i12 + 1;
        if (i12 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return gVar;
    }

    g<K, V> findByEntry(Map.Entry<?, ?> entry) {
        g<K, V> gVarFindByObject = findByObject(entry.getKey());
        if (gVarFindByObject != null && equal(gVarFindByObject.f8148i, entry.getValue())) {
            return gVarFindByObject;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    g<K, V> findByObject(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return find(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g<K, V> gVarFindByObject = findByObject(obj);
        if (gVarFindByObject != null) {
            return gVarFindByObject.f8148i;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.e eVar = this.keySet;
        if (eVar != null) {
            return eVar;
        }
        LinkedHashTreeMap<K, V>.e eVar2 = new e();
        this.keySet = eVar2;
        return eVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        g<K, V> gVarFind = find(k11, true);
        V v12 = gVarFind.f8148i;
        gVarFind.f8148i = v11;
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g<K, V> gVarRemoveInternalByKey = removeInternalByKey(obj);
        if (gVarRemoveInternalByKey != null) {
            return gVarRemoveInternalByKey.f8148i;
        }
        return null;
    }

    void removeInternal(g<K, V> gVar, boolean z11) {
        int i11;
        if (z11) {
            g<K, V> gVar2 = gVar.f8145e;
            gVar2.f8144d = gVar.f8144d;
            gVar.f8144d.f8145e = gVar2;
            gVar.f8145e = null;
            gVar.f8144d = null;
        }
        g<K, V> gVar3 = gVar.f8142b;
        g<K, V> gVar4 = gVar.f8143c;
        g<K, V> gVar5 = gVar.f8141a;
        int i12 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                replaceInParent(gVar, gVar3);
                gVar.f8142b = null;
            } else if (gVar4 != null) {
                replaceInParent(gVar, gVar4);
                gVar.f8143c = null;
            } else {
                replaceInParent(gVar, null);
            }
            rebalance(gVar5, false);
            this.size--;
            this.modCount++;
            return;
        }
        g<K, V> gVarB = gVar3.f8149k > gVar4.f8149k ? gVar3.b() : gVar4.a();
        removeInternal(gVarB, false);
        g<K, V> gVar6 = gVar.f8142b;
        if (gVar6 != null) {
            i11 = gVar6.f8149k;
            gVarB.f8142b = gVar6;
            gVar6.f8141a = gVarB;
            gVar.f8142b = null;
        } else {
            i11 = 0;
        }
        g<K, V> gVar7 = gVar.f8143c;
        if (gVar7 != null) {
            i12 = gVar7.f8149k;
            gVarB.f8143c = gVar7;
            gVar7.f8141a = gVarB;
            gVar.f8143c = null;
        }
        gVarB.f8149k = Math.max(i11, i12) + 1;
        replaceInParent(gVar, gVarB);
    }

    g<K, V> removeInternalByKey(Object obj) {
        g<K, V> gVarFindByObject = findByObject(obj);
        if (gVarFindByObject != null) {
            removeInternal(gVarFindByObject, true);
        }
        return gVarFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.header = new g<>();
        g<K, V>[] gVarArr = new g[16];
        this.table = gVarArr;
        this.threshold = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    static <K, V> g<K, V>[] doubleCapacity(g<K, V>[] gVarArr) {
        int length = gVarArr.length;
        g<K, V>[] gVarArr2 = new g[length * 2];
        c cVar = new c();
        b bVar = new b();
        b bVar2 = new b();
        for (int i11 = 0; i11 < length; i11++) {
            g<K, V> gVar = gVarArr[i11];
            if (gVar != null) {
                cVar.b(gVar);
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    g<K, V> gVarA = cVar.a();
                    if (gVarA == null) {
                        break;
                    }
                    if ((gVarA.f8147g & length) == 0) {
                        i12++;
                    } else {
                        i13++;
                    }
                }
                bVar.b(i12);
                bVar2.b(i13);
                cVar.b(gVar);
                while (true) {
                    g<K, V> gVarA2 = cVar.a();
                    if (gVarA2 == null) {
                        break;
                    }
                    if ((gVarA2.f8147g & length) == 0) {
                        bVar.a(gVarA2);
                    } else {
                        bVar2.a(gVarA2);
                    }
                }
                gVarArr2[i11] = i12 > 0 ? bVar.c() : null;
                gVarArr2[i11 + length] = i13 > 0 ? bVar2.c() : null;
            }
        }
        return gVarArr2;
    }

    static final class g<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f8141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f8142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g<K, V> f8143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        g<K, V> f8144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g<K, V> f8145e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f8146f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f8147g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        V f8148i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f8149k;

        g() {
            this.f8146f = null;
            this.f8147g = -1;
            this.f8145e = this;
            this.f8144d = this;
        }

        public g<K, V> a() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f8142b; gVar2 != null; gVar2 = gVar2.f8142b) {
                gVar = gVar2;
            }
            return gVar;
        }

        public g<K, V> b() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f8143c; gVar2 != null; gVar2 = gVar2.f8143c) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k11 = this.f8146f;
            if (k11 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k11.equals(entry.getKey())) {
                return false;
            }
            V v11 = this.f8148i;
            if (v11 == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v11.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f8146f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f8148i;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f8146f;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f8148i;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = this.f8148i;
            this.f8148i = v11;
            return v12;
        }

        public String toString() {
            return this.f8146f + "=" + this.f8148i;
        }

        g(g<K, V> gVar, K k11, int i11, g<K, V> gVar2, g<K, V> gVar3) {
            this.f8141a = gVar;
            this.f8146f = k11;
            this.f8147g = i11;
            this.f8149k = 1;
            this.f8144d = gVar2;
            this.f8145e = gVar3;
            gVar3.f8144d = this;
            gVar2.f8145e = this;
        }
    }
}
