package org.apache.commons.collections4.map;

import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import zg0.k;
import zg0.p;
import zg0.y;

/* JADX INFO: loaded from: classes8.dex */
public class Flat3Map<K, V> implements k<K, V>, Serializable, Cloneable {
    private static final long serialVersionUID = -6701087419741928296L;
    private transient org.apache.commons.collections4.map.a<K, V> delegateMap;
    private transient int hash1;
    private transient int hash2;
    private transient int hash3;
    private transient K key1;
    private transient K key2;
    private transient K key3;
    private transient int size;
    private transient V value1;
    private transient V value2;
    private transient V value3;

    static abstract class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Flat3Map<K, V> f84395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84396b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d<K, V> f84397c = null;

        public a(Flat3Map<K, V> flat3Map) {
            this.f84395a = flat3Map;
        }

        public Map.Entry<K, V> a() {
            if (!hasNext()) {
                throw new NoSuchElementException("No next() entry in the iteration");
            }
            Flat3Map<K, V> flat3Map = this.f84395a;
            int i11 = this.f84396b + 1;
            this.f84396b = i11;
            d<K, V> dVar = new d<>(flat3Map, i11);
            this.f84397c = dVar;
            return dVar;
        }

        public boolean hasNext() {
            return this.f84396b < ((Flat3Map) this.f84395a).size;
        }

        public void remove() {
            d<K, V> dVar = this.f84397c;
            if (dVar == null) {
                throw new IllegalStateException("remove() can only be called once after next()");
            }
            dVar.a(true);
            this.f84395a.remove(this.f84397c.getKey());
            this.f84396b--;
            this.f84397c = null;
        }
    }

    static class b<K, V> extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Flat3Map<K, V> f84398a;

        b(Flat3Map<K, V> flat3Map) {
            this.f84398a = flat3Map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f84398a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return ((Flat3Map) this.f84398a).delegateMap != null ? ((Flat3Map) this.f84398a).delegateMap.entrySet().iterator() : this.f84398a.size() == 0 ? ah0.f.a() : new c(this.f84398a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Object key = ((Map.Entry) obj).getKey();
            boolean zContainsKey = this.f84398a.containsKey(key);
            this.f84398a.remove(key);
            return zContainsKey;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f84398a.size();
        }
    }

    static class c<K, V> extends a<K, V> implements Iterator<Map.Entry<K, V>> {
        c(Flat3Map<K, V> flat3Map) {
            super(flat3Map);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return a();
        }
    }

    static class d<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Flat3Map<K, V> f84399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f84400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f84401c = false;

        public d(Flat3Map<K, V> flat3Map, int i11) {
            this.f84399a = flat3Map;
            this.f84400b = i11;
        }

        void a(boolean z11) {
            this.f84401c = z11;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this.f84401c || !(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K key = getKey();
            V value = getValue();
            if (key == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!key.equals(entry.getKey())) {
                return false;
            }
            if (value == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!value.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f84401c) {
                throw new IllegalStateException("getKey() can only be called after next() and before remove()");
            }
            int i11 = this.f84400b;
            if (i11 == 1) {
                return (K) ((Flat3Map) this.f84399a).key1;
            }
            if (i11 == 2) {
                return (K) ((Flat3Map) this.f84399a).key2;
            }
            if (i11 == 3) {
                return (K) ((Flat3Map) this.f84399a).key3;
            }
            throw new IllegalStateException("Invalid map index: " + this.f84400b);
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f84401c) {
                throw new IllegalStateException("getValue() can only be called after next() and before remove()");
            }
            int i11 = this.f84400b;
            if (i11 == 1) {
                return (V) ((Flat3Map) this.f84399a).value1;
            }
            if (i11 == 2) {
                return (V) ((Flat3Map) this.f84399a).value2;
            }
            if (i11 == 3) {
                return (V) ((Flat3Map) this.f84399a).value3;
            }
            throw new IllegalStateException("Invalid map index: " + this.f84400b);
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.f84401c) {
                return 0;
            }
            K key = getKey();
            V value = getValue();
            return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            if (this.f84401c) {
                throw new IllegalStateException("setValue() can only be called after next() and before remove()");
            }
            V value = getValue();
            int i11 = this.f84400b;
            if (i11 == 1) {
                ((Flat3Map) this.f84399a).value1 = v11;
            } else if (i11 == 2) {
                ((Flat3Map) this.f84399a).value2 = v11;
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("Invalid map index: " + this.f84400b);
                }
                ((Flat3Map) this.f84399a).value3 = v11;
            }
            return value;
        }

        public String toString() {
            if (this.f84401c) {
                return "";
            }
            return getKey() + "=" + getValue();
        }
    }

    static class e<K, V> implements p<K, V>, y<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Flat3Map<K, V> f84402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84403b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f84404c = false;

        e(Flat3Map<K, V> flat3Map) {
            this.f84402a = flat3Map;
        }

        public K a() {
            if (!this.f84404c) {
                throw new IllegalStateException("getKey() can only be called after next() and before remove()");
            }
            int i11 = this.f84403b;
            if (i11 == 1) {
                return (K) ((Flat3Map) this.f84402a).key1;
            }
            if (i11 == 2) {
                return (K) ((Flat3Map) this.f84402a).key2;
            }
            if (i11 == 3) {
                return (K) ((Flat3Map) this.f84402a).key3;
            }
            throw new IllegalStateException("Invalid map index: " + this.f84403b);
        }

        @Override // zg0.p
        public V getValue() {
            if (!this.f84404c) {
                throw new IllegalStateException("getValue() can only be called after next() and before remove()");
            }
            int i11 = this.f84403b;
            if (i11 == 1) {
                return (V) ((Flat3Map) this.f84402a).value1;
            }
            if (i11 == 2) {
                return (V) ((Flat3Map) this.f84402a).value2;
            }
            if (i11 == 3) {
                return (V) ((Flat3Map) this.f84402a).value3;
            }
            throw new IllegalStateException("Invalid map index: " + this.f84403b);
        }

        @Override // zg0.p, java.util.Iterator
        public boolean hasNext() {
            return this.f84403b < ((Flat3Map) this.f84402a).size;
        }

        @Override // zg0.p, java.util.Iterator
        public K next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No next() entry in the iteration");
            }
            this.f84404c = true;
            this.f84403b++;
            return a();
        }

        @Override // zg0.p, java.util.Iterator
        public void remove() {
            if (!this.f84404c) {
                throw new IllegalStateException("remove() can only be called once after next()");
            }
            this.f84402a.remove(a());
            this.f84403b--;
            this.f84404c = false;
        }

        public String toString() {
            if (!this.f84404c) {
                return "Iterator[]";
            }
            return "Iterator[" + a() + "=" + getValue() + "]";
        }
    }

    static class f<K> extends AbstractSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Flat3Map<K, ?> f84405a;

        f(Flat3Map<K, ?> flat3Map) {
            this.f84405a = flat3Map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f84405a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f84405a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return ((Flat3Map) this.f84405a).delegateMap != null ? ((Flat3Map) this.f84405a).delegateMap.keySet().iterator() : this.f84405a.size() == 0 ? ah0.f.a() : new g(this.f84405a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean zContainsKey = this.f84405a.containsKey(obj);
            this.f84405a.remove(obj);
            return zContainsKey;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f84405a.size();
        }
    }

    static class g<K> extends a<K, Object> implements Iterator<K> {
        g(Flat3Map<K, ?> flat3Map) {
            super(flat3Map);
        }

        @Override // java.util.Iterator
        public K next() {
            return a().getKey();
        }
    }

    static class h<V> extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Flat3Map<?, V> f84406a;

        h(Flat3Map<?, V> flat3Map) {
            this.f84406a = flat3Map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f84406a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f84406a.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return ((Flat3Map) this.f84406a).delegateMap != null ? ((Flat3Map) this.f84406a).delegateMap.values().iterator() : this.f84406a.size() == 0 ? ah0.f.a() : new i(this.f84406a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f84406a.size();
        }
    }

    static class i<V> extends a<Object, V> implements Iterator<V> {
        i(Flat3Map<?, V> flat3Map) {
            super(flat3Map);
        }

        @Override // java.util.Iterator
        public V next() {
            return a().getValue();
        }
    }

    public Flat3Map() {
    }

    private void convertToMap() {
        org.apache.commons.collections4.map.a<K, V> aVarCreateDelegateMap = createDelegateMap();
        this.delegateMap = aVarCreateDelegateMap;
        int i11 = this.size;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("Invalid map index: " + this.size);
                    }
                    aVarCreateDelegateMap.put(this.key3, this.value3);
                }
                this.delegateMap.put(this.key2, this.value2);
            }
            this.delegateMap.put(this.key1, this.value1);
        }
        this.size = 0;
        this.hash3 = 0;
        this.hash2 = 0;
        this.hash1 = 0;
        this.key3 = null;
        this.key2 = null;
        this.key1 = null;
        this.value3 = null;
        this.value2 = null;
        this.value1 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i11 = objectInputStream.readInt();
        if (i11 > 3) {
            this.delegateMap = createDelegateMap();
        }
        while (i11 > 0) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
            i11--;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        p<K, V> pVarMapIterator = mapIterator();
        while (pVarMapIterator.hasNext()) {
            objectOutputStream.writeObject(pVarMapIterator.next());
            objectOutputStream.writeObject(pVarMapIterator.getValue());
        }
    }

    @Override // java.util.Map
    public void clear() {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        if (aVar != null) {
            aVar.clear();
            this.delegateMap = null;
            return;
        }
        this.size = 0;
        this.hash3 = 0;
        this.hash2 = 0;
        this.hash1 = 0;
        this.key3 = null;
        this.key2 = null;
        this.key1 = null;
        this.value3 = null;
        this.value2 = null;
        this.value1 = null;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        if (aVar != null) {
            return aVar.containsKey(obj);
        }
        if (obj == null) {
            int i11 = this.size;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        return false;
                    }
                    if (this.key3 == null) {
                        return true;
                    }
                }
                if (this.key2 == null) {
                    return true;
                }
            }
            return this.key1 == null;
        }
        if (this.size <= 0) {
            return false;
        }
        int iHashCode = obj.hashCode();
        int i12 = this.size;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    return false;
                }
                if (this.hash3 == iHashCode && obj.equals(this.key3)) {
                    return true;
                }
            }
            if (this.hash2 == iHashCode && obj.equals(this.key2)) {
                return true;
            }
        }
        return this.hash1 == iHashCode && obj.equals(this.key1);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        if (aVar != null) {
            return aVar.containsValue(obj);
        }
        if (obj == null) {
            int i11 = this.size;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        return false;
                    }
                    if (this.value3 == null) {
                        return true;
                    }
                }
                if (this.value2 == null) {
                    return true;
                }
            }
            return this.value1 == null;
        }
        int i12 = this.size;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    return false;
                }
                if (obj.equals(this.value3)) {
                    return true;
                }
            }
            if (obj.equals(this.value2)) {
                return true;
            }
        }
        return obj.equals(this.value1);
    }

    protected org.apache.commons.collections4.map.a<K, V> createDelegateMap() {
        return new HashedMap();
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        return aVar != null ? aVar.entrySet() : new b(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006e  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            org.apache.commons.collections4.map.a<K, V> r1 = r4.delegateMap
            if (r1 == 0) goto Ld
            boolean r5 = r1.equals(r5)
            return r5
        Ld:
            boolean r1 = r5 instanceof java.util.Map
            r2 = 0
            if (r1 != 0) goto L13
            return r2
        L13:
            java.util.Map r5 = (java.util.Map) r5
            int r1 = r4.size
            int r3 = r5.size()
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.size
            if (r1 <= 0) goto L82
            if (r1 == r0) goto L65
            r3 = 2
            if (r1 == r3) goto L48
            r3 = 3
            if (r1 == r3) goto L2b
            goto L82
        L2b:
            K r1 = r4.key3
            boolean r1 = r5.containsKey(r1)
            if (r1 != 0) goto L34
            return r2
        L34:
            K r1 = r4.key3
            java.lang.Object r1 = r5.get(r1)
            V r3 = r4.value3
            if (r3 != 0) goto L41
            if (r1 == 0) goto L48
            goto L47
        L41:
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L48
        L47:
            return r2
        L48:
            K r1 = r4.key2
            boolean r1 = r5.containsKey(r1)
            if (r1 != 0) goto L51
            return r2
        L51:
            K r1 = r4.key2
            java.lang.Object r1 = r5.get(r1)
            V r3 = r4.value2
            if (r3 != 0) goto L5e
            if (r1 == 0) goto L65
            goto L64
        L5e:
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L65
        L64:
            return r2
        L65:
            K r1 = r4.key1
            boolean r1 = r5.containsKey(r1)
            if (r1 != 0) goto L6e
            return r2
        L6e:
            K r1 = r4.key1
            java.lang.Object r5 = r5.get(r1)
            V r1 = r4.value1
            if (r1 != 0) goto L7b
            if (r5 == 0) goto L82
            goto L81
        L7b:
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L82
        L81:
            return r2
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections4.map.Flat3Map.equals(java.lang.Object):boolean");
    }

    @Override // java.util.Map
    public V get(Object obj) {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        if (aVar != null) {
            return aVar.get(obj);
        }
        if (obj == null) {
            int i11 = this.size;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        return null;
                    }
                    if (this.key3 == null) {
                        return this.value3;
                    }
                }
                if (this.key2 == null) {
                    return this.value2;
                }
            }
            if (this.key1 == null) {
                return this.value1;
            }
            return null;
        }
        if (this.size <= 0) {
            return null;
        }
        int iHashCode = obj.hashCode();
        int i12 = this.size;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    return null;
                }
                if (this.hash3 == iHashCode && obj.equals(this.key3)) {
                    return this.value3;
                }
            }
            if (this.hash2 == iHashCode && obj.equals(this.key2)) {
                return this.value2;
            }
        }
        if (this.hash1 == iHashCode && obj.equals(this.key1)) {
            return this.value1;
        }
        return null;
    }

    @Override // java.util.Map
    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        if (aVar != null) {
            return aVar.hashCode();
        }
        int i11 = this.size;
        if (i11 == 0) {
            return 0;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                iHashCode2 = 0;
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("Invalid map index: " + this.size);
                }
                int i12 = this.hash3;
                V v11 = this.value3;
                iHashCode2 = (i12 ^ (v11 == null ? 0 : v11.hashCode())) + 0;
            }
            int i13 = this.hash2;
            V v12 = this.value2;
            iHashCode = iHashCode2 + (i13 ^ (v12 == null ? 0 : v12.hashCode()));
        } else {
            iHashCode = 0;
        }
        int i14 = this.hash1;
        V v13 = this.value1;
        return ((v13 != null ? v13.hashCode() : 0) ^ i14) + iHashCode;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        return aVar != null ? aVar.keySet() : new f(this);
    }

    @Override // zg0.j
    public p<K, V> mapIterator() {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        return aVar != null ? aVar.mapIterator() : this.size == 0 ? ah0.h.a() : new e(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002d  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public V put(K r6, V r7) {
        /*
            r5 = this;
            org.apache.commons.collections4.map.a<K, V> r0 = r5.delegateMap
            if (r0 == 0) goto L9
            java.lang.Object r6 = r0.put(r6, r7)
            return r6
        L9:
            r0 = 3
            r1 = 2
            r2 = 1
            if (r6 != 0) goto L32
            int r3 = r5.size
            if (r3 == r2) goto L29
            if (r3 == r1) goto L20
            if (r3 == r0) goto L17
            goto L76
        L17:
            K r0 = r5.key3
            if (r0 != 0) goto L20
            V r6 = r5.value3
            r5.value3 = r7
            return r6
        L20:
            K r0 = r5.key2
            if (r0 != 0) goto L29
            V r6 = r5.value2
            r5.value2 = r7
            return r6
        L29:
            K r0 = r5.key1
            if (r0 != 0) goto L76
            V r6 = r5.value1
            r5.value1 = r7
            return r6
        L32:
            int r3 = r5.size
            if (r3 <= 0) goto L76
            int r3 = r6.hashCode()
            int r4 = r5.size
            if (r4 == r2) goto L65
            if (r4 == r1) goto L54
            if (r4 == r0) goto L43
            goto L76
        L43:
            int r0 = r5.hash3
            if (r0 != r3) goto L54
            K r0 = r5.key3
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L54
            V r6 = r5.value3
            r5.value3 = r7
            return r6
        L54:
            int r0 = r5.hash2
            if (r0 != r3) goto L65
            K r0 = r5.key2
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L65
            V r6 = r5.value2
            r5.value2 = r7
            return r6
        L65:
            int r0 = r5.hash1
            if (r0 != r3) goto L76
            K r0 = r5.key1
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L76
            V r6 = r5.value1
            r5.value1 = r7
            return r6
        L76:
            int r0 = r5.size
            r3 = 0
            r4 = 0
            if (r0 == 0) goto La5
            if (r0 == r2) goto L97
            if (r0 == r1) goto L89
            r5.convertToMap()
            org.apache.commons.collections4.map.a<K, V> r0 = r5.delegateMap
            r0.put(r6, r7)
            return r3
        L89:
            if (r6 != 0) goto L8c
            goto L90
        L8c:
            int r4 = r6.hashCode()
        L90:
            r5.hash3 = r4
            r5.key3 = r6
            r5.value3 = r7
            goto Lb2
        L97:
            if (r6 != 0) goto L9a
            goto L9e
        L9a:
            int r4 = r6.hashCode()
        L9e:
            r5.hash2 = r4
            r5.key2 = r6
            r5.value2 = r7
            goto Lb2
        La5:
            if (r6 != 0) goto La8
            goto Lac
        La8:
            int r4 = r6.hashCode()
        Lac:
            r5.hash1 = r4
            r5.key1 = r6
            r5.value1 = r7
        Lb2:
            int r6 = r5.size
            int r6 = r6 + r2
            r5.size = r6
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections4.map.Flat3Map.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        int size = map.size();
        if (size == 0) {
            return;
        }
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        if (aVar != null) {
            aVar.putAll(map);
            return;
        }
        if (size >= 4) {
            convertToMap();
            this.delegateMap.putAll(map);
        } else {
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        if (aVar != null) {
            return aVar.remove(obj);
        }
        int i11 = this.size;
        if (i11 == 0) {
            return null;
        }
        if (obj == null) {
            if (i11 != 1) {
                if (i11 == 2) {
                    K k11 = this.key2;
                    if (k11 == null) {
                        V v11 = this.value2;
                        this.hash2 = 0;
                        this.key2 = null;
                        this.value2 = null;
                        this.size = 1;
                        return v11;
                    }
                    if (this.key1 != null) {
                        return null;
                    }
                    V v12 = this.value1;
                    this.hash1 = this.hash2;
                    this.key1 = k11;
                    this.value1 = this.value2;
                    this.hash2 = 0;
                    this.key2 = null;
                    this.value2 = null;
                    this.size = 1;
                    return v12;
                }
                if (i11 == 3) {
                    K k12 = this.key3;
                    if (k12 == null) {
                        V v13 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return v13;
                    }
                    if (this.key2 == null) {
                        V v14 = this.value2;
                        this.hash2 = this.hash3;
                        this.key2 = k12;
                        this.value2 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return v14;
                    }
                    if (this.key1 != null) {
                        return null;
                    }
                    V v15 = this.value1;
                    this.hash1 = this.hash3;
                    this.key1 = k12;
                    this.value1 = this.value3;
                    this.hash3 = 0;
                    this.key3 = null;
                    this.value3 = null;
                    this.size = 2;
                    return v15;
                }
            } else if (this.key1 == null) {
                V v16 = this.value1;
                this.hash1 = 0;
                this.key1 = null;
                this.value1 = null;
                this.size = 0;
                return v16;
            }
        } else if (i11 > 0) {
            int iHashCode = obj.hashCode();
            int i12 = this.size;
            if (i12 != 1) {
                if (i12 == 2) {
                    if (this.hash2 == iHashCode && obj.equals(this.key2)) {
                        V v17 = this.value2;
                        this.hash2 = 0;
                        this.key2 = null;
                        this.value2 = null;
                        this.size = 1;
                        return v17;
                    }
                    if (this.hash1 != iHashCode || !obj.equals(this.key1)) {
                        return null;
                    }
                    V v18 = this.value1;
                    this.hash1 = this.hash2;
                    this.key1 = this.key2;
                    this.value1 = this.value2;
                    this.hash2 = 0;
                    this.key2 = null;
                    this.value2 = null;
                    this.size = 1;
                    return v18;
                }
                if (i12 == 3) {
                    if (this.hash3 == iHashCode && obj.equals(this.key3)) {
                        V v19 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return v19;
                    }
                    if (this.hash2 == iHashCode && obj.equals(this.key2)) {
                        V v21 = this.value2;
                        this.hash2 = this.hash3;
                        this.key2 = this.key3;
                        this.value2 = this.value3;
                        this.hash3 = 0;
                        this.key3 = null;
                        this.value3 = null;
                        this.size = 2;
                        return v21;
                    }
                    if (this.hash1 != iHashCode || !obj.equals(this.key1)) {
                        return null;
                    }
                    V v22 = this.value1;
                    this.hash1 = this.hash3;
                    this.key1 = this.key3;
                    this.value1 = this.value3;
                    this.hash3 = 0;
                    this.key3 = null;
                    this.value3 = null;
                    this.size = 2;
                    return v22;
                }
            } else if (this.hash1 == iHashCode && obj.equals(this.key1)) {
                V v23 = this.value1;
                this.hash1 = 0;
                this.key1 = null;
                this.value1 = null;
                this.size = 0;
                return v23;
            }
        }
        return null;
    }

    @Override // java.util.Map
    public int size() {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        return aVar != null ? aVar.size() : this.size;
    }

    public String toString() {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        if (aVar != null) {
            return aVar.toString();
        }
        if (this.size == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append('{');
        int i11 = this.size;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("Invalid map index: " + this.size);
                }
                Object obj = this.key3;
                if (obj == this) {
                    obj = "(this Map)";
                }
                sb2.append(obj);
                sb2.append('=');
                Object obj2 = this.value3;
                if (obj2 == this) {
                    obj2 = "(this Map)";
                }
                sb2.append(obj2);
                sb2.append(StringUtil.COMMA);
            }
            Object obj3 = this.key2;
            if (obj3 == this) {
                obj3 = "(this Map)";
            }
            sb2.append(obj3);
            sb2.append('=');
            Object obj4 = this.value2;
            if (obj4 == this) {
                obj4 = "(this Map)";
            }
            sb2.append(obj4);
            sb2.append(StringUtil.COMMA);
        }
        Object obj5 = this.key1;
        if (obj5 == this) {
            obj5 = "(this Map)";
        }
        sb2.append(obj5);
        sb2.append('=');
        V v11 = this.value1;
        sb2.append(v11 != this ? v11 : "(this Map)");
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        org.apache.commons.collections4.map.a<K, V> aVar = this.delegateMap;
        return aVar != null ? aVar.values() : new h(this);
    }

    public Flat3Map(Map<? extends K, ? extends V> map) {
        putAll(map);
    }

    public Flat3Map<K, V> clone() {
        try {
            Flat3Map<K, V> flat3Map = (Flat3Map) super.clone();
            org.apache.commons.collections4.map.a<K, V> aVar = flat3Map.delegateMap;
            if (aVar != null) {
                flat3Map.delegateMap = aVar.clone();
            }
            return flat3Map;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }
}
