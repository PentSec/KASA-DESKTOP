package com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new a();
    Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.b entrySet;
    final e<K, V> header;
    private LinkedTreeMap<K, V>.c keySet;
    int modCount;
    e<K, V> root;
    int size;

    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    class b extends AbstractSet<Map.Entry<K, V>> {

        class a extends LinkedTreeMap<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarFindByEntry;
            if (!(obj instanceof Map.Entry) || (eVarFindByEntry = LinkedTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.removeInternal(eVarFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    final class c extends AbstractSet<K> {

        class a extends LinkedTreeMap<K, V>.d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f8163f;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    private abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e<K, V> f8154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e<K, V> f8155b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8156c;

        d() {
            this.f8154a = LinkedTreeMap.this.header.f8161d;
            this.f8156c = LinkedTreeMap.this.modCount;
        }

        final e<K, V> a() {
            e<K, V> eVar = this.f8154a;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (eVar == linkedTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedTreeMap.modCount != this.f8156c) {
                throw new ConcurrentModificationException();
            }
            this.f8154a = eVar.f8161d;
            this.f8155b = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f8154a != LinkedTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f8155b;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            LinkedTreeMap.this.removeInternal(eVar, true);
            this.f8155b = null;
            this.f8156c = LinkedTreeMap.this.modCount;
        }
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER);
    }

    private boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void rebalance(e<K, V> eVar, boolean z11) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f8159b;
            e<K, V> eVar3 = eVar.f8160c;
            int i11 = eVar2 != null ? eVar2.f8165i : 0;
            int i12 = eVar3 != null ? eVar3.f8165i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                e<K, V> eVar4 = eVar3.f8159b;
                e<K, V> eVar5 = eVar3.f8160c;
                int i14 = (eVar4 != null ? eVar4.f8165i : 0) - (eVar5 != null ? eVar5.f8165i : 0);
                if (i14 == -1 || (i14 == 0 && !z11)) {
                    rotateLeft(eVar);
                } else {
                    rotateRight(eVar3);
                    rotateLeft(eVar);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                e<K, V> eVar6 = eVar2.f8159b;
                e<K, V> eVar7 = eVar2.f8160c;
                int i15 = (eVar6 != null ? eVar6.f8165i : 0) - (eVar7 != null ? eVar7.f8165i : 0);
                if (i15 == 1 || (i15 == 0 && !z11)) {
                    rotateRight(eVar);
                } else {
                    rotateLeft(eVar2);
                    rotateRight(eVar);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                eVar.f8165i = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                eVar.f8165i = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            eVar = eVar.f8158a;
        }
    }

    private void replaceInParent(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f8158a;
        eVar.f8158a = null;
        if (eVar2 != null) {
            eVar2.f8158a = eVar3;
        }
        if (eVar3 == null) {
            this.root = eVar2;
        } else if (eVar3.f8159b == eVar) {
            eVar3.f8159b = eVar2;
        } else {
            eVar3.f8160c = eVar2;
        }
    }

    private void rotateLeft(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f8159b;
        e<K, V> eVar3 = eVar.f8160c;
        e<K, V> eVar4 = eVar3.f8159b;
        e<K, V> eVar5 = eVar3.f8160c;
        eVar.f8160c = eVar4;
        if (eVar4 != null) {
            eVar4.f8158a = eVar;
        }
        replaceInParent(eVar, eVar3);
        eVar3.f8159b = eVar;
        eVar.f8158a = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f8165i : 0, eVar4 != null ? eVar4.f8165i : 0) + 1;
        eVar.f8165i = iMax;
        eVar3.f8165i = Math.max(iMax, eVar5 != null ? eVar5.f8165i : 0) + 1;
    }

    private void rotateRight(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f8159b;
        e<K, V> eVar3 = eVar.f8160c;
        e<K, V> eVar4 = eVar2.f8159b;
        e<K, V> eVar5 = eVar2.f8160c;
        eVar.f8159b = eVar5;
        if (eVar5 != null) {
            eVar5.f8158a = eVar;
        }
        replaceInParent(eVar, eVar2);
        eVar2.f8160c = eVar;
        eVar.f8158a = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f8165i : 0, eVar5 != null ? eVar5.f8165i : 0) + 1;
        eVar.f8165i = iMax;
        eVar2.f8165i = Math.max(iMax, eVar4 != null ? eVar4.f8165i : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        e<K, V> eVar = this.header;
        eVar.f8162e = eVar;
        eVar.f8161d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.b bVar = this.entrySet;
        if (bVar != null) {
            return bVar;
        }
        LinkedTreeMap<K, V>.b bVar2 = new b();
        this.entrySet = bVar2;
        return bVar2;
    }

    e<K, V> find(K k11, boolean z11) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.comparator;
        e<K, V> eVar2 = this.root;
        if (eVar2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k11 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f8163f) : comparator.compare(k11, eVar2.f8163f);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f8159b : eVar2.f8160c;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z11) {
            return null;
        }
        e<K, V> eVar4 = this.header;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k11, eVar4, eVar4.f8162e);
            if (iCompareTo < 0) {
                eVar2.f8159b = eVar;
            } else {
                eVar2.f8160c = eVar;
            }
            rebalance(eVar2, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(eVar2, k11, eVar4, eVar4.f8162e);
            this.root = eVar;
        }
        this.size++;
        this.modCount++;
        return eVar;
    }

    e<K, V> findByEntry(Map.Entry<?, ?> entry) {
        e<K, V> eVarFindByObject = findByObject(entry.getKey());
        if (eVarFindByObject != null && equal(eVarFindByObject.f8164g, entry.getValue())) {
            return eVarFindByObject;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> findByObject(Object obj) {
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
        e<K, V> eVarFindByObject = findByObject(obj);
        if (eVarFindByObject != null) {
            return eVarFindByObject.f8164g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.c cVar = this.keySet;
        if (cVar != null) {
            return cVar;
        }
        LinkedTreeMap<K, V>.c cVar2 = new c();
        this.keySet = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        e<K, V> eVarFind = find(k11, true);
        V v12 = eVarFind.f8164g;
        eVarFind.f8164g = v11;
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarRemoveInternalByKey = removeInternalByKey(obj);
        if (eVarRemoveInternalByKey != null) {
            return eVarRemoveInternalByKey.f8164g;
        }
        return null;
    }

    void removeInternal(e<K, V> eVar, boolean z11) {
        int i11;
        if (z11) {
            e<K, V> eVar2 = eVar.f8162e;
            eVar2.f8161d = eVar.f8161d;
            eVar.f8161d.f8162e = eVar2;
        }
        e<K, V> eVar3 = eVar.f8159b;
        e<K, V> eVar4 = eVar.f8160c;
        e<K, V> eVar5 = eVar.f8158a;
        int i12 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                replaceInParent(eVar, eVar3);
                eVar.f8159b = null;
            } else if (eVar4 != null) {
                replaceInParent(eVar, eVar4);
                eVar.f8160c = null;
            } else {
                replaceInParent(eVar, null);
            }
            rebalance(eVar5, false);
            this.size--;
            this.modCount++;
            return;
        }
        e<K, V> eVarB = eVar3.f8165i > eVar4.f8165i ? eVar3.b() : eVar4.a();
        removeInternal(eVarB, false);
        e<K, V> eVar6 = eVar.f8159b;
        if (eVar6 != null) {
            i11 = eVar6.f8165i;
            eVarB.f8159b = eVar6;
            eVar6.f8158a = eVarB;
            eVar.f8159b = null;
        } else {
            i11 = 0;
        }
        e<K, V> eVar7 = eVar.f8160c;
        if (eVar7 != null) {
            i12 = eVar7.f8165i;
            eVarB.f8160c = eVar7;
            eVar7.f8158a = eVarB;
            eVar.f8160c = null;
        }
        eVarB.f8165i = Math.max(i11, i12) + 1;
        replaceInParent(eVar, eVarB);
    }

    e<K, V> removeInternalByKey(Object obj) {
        e<K, V> eVarFindByObject = findByObject(obj);
        if (eVarFindByObject != null) {
            removeInternal(eVarFindByObject, true);
        }
        return eVarFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.header = new e<>();
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
    }

    static final class e<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e<K, V> f8158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e<K, V> f8159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e<K, V> f8160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        e<K, V> f8161d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e<K, V> f8162e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f8163f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        V f8164g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f8165i;

        e() {
            this.f8163f = null;
            this.f8162e = this;
            this.f8161d = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f8159b; eVar2 != null; eVar2 = eVar2.f8159b) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f8160c; eVar2 != null; eVar2 = eVar2.f8160c) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k11 = this.f8163f;
            if (k11 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k11.equals(entry.getKey())) {
                return false;
            }
            V v11 = this.f8164g;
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
            return this.f8163f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f8164g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f8163f;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f8164g;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = this.f8164g;
            this.f8164g = v11;
            return v12;
        }

        public String toString() {
            return this.f8163f + "=" + this.f8164g;
        }

        e(e<K, V> eVar, K k11, e<K, V> eVar2, e<K, V> eVar3) {
            this.f8158a = eVar;
            this.f8163f = k11;
            this.f8165i = 1;
            this.f8161d = eVar2;
            this.f8162e = eVar3;
            eVar3.f8161d = this;
            eVar2.f8162e = this;
        }
    }
}
