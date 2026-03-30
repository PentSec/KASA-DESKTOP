package org.apache.commons.collections4.map;

import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import zg0.k;
import zg0.n;
import zg0.p;

/* JADX INFO: compiled from: AbstractHashedMap.java */
/* JADX INFO: loaded from: classes8.dex */
public class a<K, V> extends AbstractMap<K, V> implements k<K, V> {
    protected static final int DEFAULT_CAPACITY = 16;
    protected static final float DEFAULT_LOAD_FACTOR = 0.75f;
    protected static final int DEFAULT_THRESHOLD = 12;
    protected static final String GETKEY_INVALID = "getKey() can only be called after next() and before remove()";
    protected static final String GETVALUE_INVALID = "getValue() can only be called after next() and before remove()";
    protected static final int MAXIMUM_CAPACITY = 1073741824;
    protected static final String NO_NEXT_ENTRY = "No next() entry in the iteration";
    protected static final String NO_PREVIOUS_ENTRY = "No previous() entry in the iteration";
    protected static final Object NULL = new Object();
    protected static final String REMOVE_INVALID = "remove() can only be called once after next()";
    protected static final String SETVALUE_INVALID = "setValue() can only be called after next() and before remove()";
    transient c<K, V>[] data;
    transient C0646a<K, V> entrySet;
    transient f<K> keySet;
    transient float loadFactor;
    transient int modCount;
    transient int size;
    transient int threshold;
    transient h<V> values;

    /* JADX INFO: renamed from: org.apache.commons.collections4.map.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractHashedMap.java */
    protected static class C0646a<K, V> extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<K, V> f84438a;

        protected C0646a(a<K, V> aVar) {
            this.f84438a = aVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f84438a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            c<K, V> entry2 = this.f84438a.getEntry(entry.getKey());
            return entry2 != null && entry2.equals(entry);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return this.f84438a.createEntrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry) || !contains(obj)) {
                return false;
            }
            this.f84438a.remove(((Map.Entry) obj).getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f84438a.size();
        }
    }

    /* JADX INFO: compiled from: AbstractHashedMap.java */
    protected static class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>> {
        protected b(a<K, V> aVar) {
            super(aVar);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return super.b();
        }
    }

    /* JADX INFO: compiled from: AbstractHashedMap.java */
    protected static class c<K, V> implements Map.Entry<K, V>, n<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected c<K, V> f84439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f84440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected Object f84441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected Object f84442d;

        protected c(c<K, V> cVar, int i11, Object obj, V v11) {
            this.f84439a = cVar;
            this.f84440b = i11;
            this.f84441c = obj;
            this.f84442d = v11;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (getKey() != null ? getKey().equals(entry.getKey()) : entry.getKey() == null) {
                if (getValue() == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (getValue().equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry, zg0.n
        public K getKey() {
            K k11 = (K) this.f84441c;
            if (k11 == a.NULL) {
                return null;
            }
            return k11;
        }

        @Override // java.util.Map.Entry, zg0.n
        public V getValue() {
            return (V) this.f84442d;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() != null ? getValue().hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = (V) this.f84442d;
            this.f84442d = v11;
            return v12;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: AbstractHashedMap.java */
    protected static abstract class d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<K, V> f84443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c<K, V> f84445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c<K, V> f84446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f84447e;

        protected d(a<K, V> aVar) {
            this.f84443a = aVar;
            c<K, V>[] cVarArr = aVar.data;
            int length = cVarArr.length;
            c<K, V> cVar = null;
            while (length > 0 && cVar == null) {
                length--;
                cVar = cVarArr[length];
            }
            this.f84446d = cVar;
            this.f84444b = length;
            this.f84447e = aVar.modCount;
        }

        protected c<K, V> a() {
            return this.f84445c;
        }

        protected c<K, V> b() {
            a<K, V> aVar = this.f84443a;
            if (aVar.modCount != this.f84447e) {
                throw new ConcurrentModificationException();
            }
            c<K, V> cVar = this.f84446d;
            if (cVar == null) {
                throw new NoSuchElementException(a.NO_NEXT_ENTRY);
            }
            c<K, V>[] cVarArr = aVar.data;
            int i11 = this.f84444b;
            c<K, V> cVar2 = cVar.f84439a;
            while (cVar2 == null && i11 > 0) {
                i11--;
                cVar2 = cVarArr[i11];
            }
            this.f84446d = cVar2;
            this.f84444b = i11;
            this.f84445c = cVar;
            return cVar;
        }

        public boolean hasNext() {
            return this.f84446d != null;
        }

        public void remove() {
            c<K, V> cVar = this.f84445c;
            if (cVar == null) {
                throw new IllegalStateException(a.REMOVE_INVALID);
            }
            a<K, V> aVar = this.f84443a;
            if (aVar.modCount != this.f84447e) {
                throw new ConcurrentModificationException();
            }
            aVar.remove(cVar.getKey());
            this.f84445c = null;
            this.f84447e = this.f84443a.modCount;
        }

        public String toString() {
            if (this.f84445c == null) {
                return "Iterator[]";
            }
            return "Iterator[" + this.f84445c.getKey() + "=" + this.f84445c.getValue() + "]";
        }
    }

    /* JADX INFO: compiled from: AbstractHashedMap.java */
    protected static class e<K, V> extends d<K, V> implements p<K, V> {
        protected e(a<K, V> aVar) {
            super(aVar);
        }

        @Override // zg0.p
        public V getValue() {
            c<K, V> cVarA = a();
            if (cVarA != null) {
                return cVarA.getValue();
            }
            throw new IllegalStateException(a.GETVALUE_INVALID);
        }

        @Override // zg0.p, java.util.Iterator
        public K next() {
            return super.b().getKey();
        }
    }

    /* JADX INFO: compiled from: AbstractHashedMap.java */
    protected static class f<K> extends AbstractSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<K, ?> f84448a;

        protected f(a<K, ?> aVar) {
            this.f84448a = aVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f84448a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f84448a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return this.f84448a.createKeySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean zContainsKey = this.f84448a.containsKey(obj);
            this.f84448a.remove(obj);
            return zContainsKey;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f84448a.size();
        }
    }

    /* JADX INFO: compiled from: AbstractHashedMap.java */
    protected static class g<K> extends d<K, Object> implements Iterator<K> {
        protected g(a<K, ?> aVar) {
            super(aVar);
        }

        @Override // java.util.Iterator
        public K next() {
            return super.b().getKey();
        }
    }

    /* JADX INFO: compiled from: AbstractHashedMap.java */
    protected static class h<V> extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<?, V> f84449a;

        protected h(a<?, V> aVar) {
            this.f84449a = aVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f84449a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f84449a.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return this.f84449a.createValuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f84449a.size();
        }
    }

    /* JADX INFO: compiled from: AbstractHashedMap.java */
    protected static class i<V> extends d<Object, V> implements Iterator<V> {
        protected i(a<?, V> aVar) {
            super(aVar);
        }

        @Override // java.util.Iterator
        public V next() {
            return super.b().getValue();
        }
    }

    protected a() {
    }

    private void _putAll(Map<? extends K, ? extends V> map) {
        if (map.size() == 0) {
            return;
        }
        ensureCapacity(calculateNewCapacity((int) (((this.size + r0) / this.loadFactor) + 1.0f)));
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    protected void addEntry(c<K, V> cVar, int i11) {
        this.data[i11] = cVar;
    }

    protected void addMapping(int i11, int i12, K k11, V v11) {
        this.modCount++;
        addEntry(createEntry(this.data[i11], i12, k11, v11), i11);
        this.size++;
        checkCapacity();
    }

    protected int calculateNewCapacity(int i11) {
        if (i11 > 1073741824) {
            return 1073741824;
        }
        int i12 = 1;
        while (i12 < i11) {
            i12 <<= 1;
        }
        if (i12 > 1073741824) {
            return 1073741824;
        }
        return i12;
    }

    protected int calculateThreshold(int i11, float f11) {
        return (int) (i11 * f11);
    }

    protected void checkCapacity() {
        int length;
        if (this.size < this.threshold || (length = this.data.length * 2) > 1073741824) {
            return;
        }
        ensureCapacity(length);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.modCount++;
        c<K, V>[] cVarArr = this.data;
        for (int length = cVarArr.length - 1; length >= 0; length--) {
            cVarArr[length] = null;
        }
        this.size = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Object objConvertKey = convertKey(obj);
        int iHash = hash(objConvertKey);
        c<K, V>[] cVarArr = this.data;
        for (c<K, V> cVar = cVarArr[hashIndex(iHash, cVarArr.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(objConvertKey, cVar.f84441c)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            for (c<K, V> cVar : this.data) {
                for (; cVar != null; cVar = cVar.f84439a) {
                    if (cVar.getValue() == null) {
                        return true;
                    }
                }
            }
        } else {
            for (c<K, V> cVar2 : this.data) {
                for (; cVar2 != null; cVar2 = cVar2.f84439a) {
                    if (isEqualValue(obj, cVar2.getValue())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    protected Object convertKey(Object obj) {
        return obj == null ? NULL : obj;
    }

    protected c<K, V> createEntry(c<K, V> cVar, int i11, K k11, V v11) {
        return new c<>(cVar, i11, convertKey(k11), v11);
    }

    protected Iterator<Map.Entry<K, V>> createEntrySetIterator() {
        return size() == 0 ? ah0.f.a() : new b(this);
    }

    protected Iterator<K> createKeySetIterator() {
        return size() == 0 ? ah0.f.a() : new g(this);
    }

    protected Iterator<V> createValuesIterator() {
        return size() == 0 ? ah0.f.a() : new i(this);
    }

    protected void destroyEntry(c<K, V> cVar) {
        cVar.f84439a = null;
        cVar.f84441c = null;
        cVar.f84442d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void doReadObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.loadFactor = objectInputStream.readFloat();
        int i11 = objectInputStream.readInt();
        int i12 = objectInputStream.readInt();
        init();
        this.threshold = calculateThreshold(i11, this.loadFactor);
        this.data = new c[i11];
        for (int i13 = 0; i13 < i12; i13++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    protected void doWriteObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeFloat(this.loadFactor);
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.writeInt(this.size);
        p<K, V> pVarMapIterator = mapIterator();
        while (pVarMapIterator.hasNext()) {
            objectOutputStream.writeObject(pVarMapIterator.next());
            objectOutputStream.writeObject(pVarMapIterator.getValue());
        }
    }

    protected void ensureCapacity(int i11) {
        c<K, V>[] cVarArr = this.data;
        int length = cVarArr.length;
        if (i11 <= length) {
            return;
        }
        if (this.size == 0) {
            this.threshold = calculateThreshold(i11, this.loadFactor);
            this.data = new c[i11];
            return;
        }
        c<K, V>[] cVarArr2 = new c[i11];
        this.modCount++;
        for (int i12 = length - 1; i12 >= 0; i12--) {
            c<K, V> cVar = cVarArr[i12];
            if (cVar != null) {
                cVarArr[i12] = null;
                while (true) {
                    c<K, V> cVar2 = cVar.f84439a;
                    int iHashIndex = hashIndex(cVar.f84440b, i11);
                    cVar.f84439a = cVarArr2[iHashIndex];
                    cVarArr2[iHashIndex] = cVar;
                    if (cVar2 == null) {
                        break;
                    } else {
                        cVar = cVar2;
                    }
                }
            }
        }
        this.threshold = calculateThreshold(i11, this.loadFactor);
        this.data = cVarArr2;
    }

    protected int entryHashCode(c<K, V> cVar) {
        return cVar.f84440b;
    }

    protected K entryKey(c<K, V> cVar) {
        return cVar.getKey();
    }

    protected c<K, V> entryNext(c<K, V> cVar) {
        return cVar.f84439a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new C0646a<>(this);
        }
        return this.entrySet;
    }

    protected V entryValue(c<K, V> cVar) {
        return cVar.getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (map.size() != size()) {
            return false;
        }
        p<K, V> pVarMapIterator = mapIterator();
        while (pVarMapIterator.hasNext()) {
            try {
                K next = pVarMapIterator.next();
                V value = pVarMapIterator.getValue();
                if (value == null) {
                    if (map.get(next) != null || !map.containsKey(next)) {
                        return false;
                    }
                } else if (!value.equals(map.get(next))) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Object objConvertKey = convertKey(obj);
        int iHash = hash(objConvertKey);
        c<K, V>[] cVarArr = this.data;
        for (c<K, V> cVar = cVarArr[hashIndex(iHash, cVarArr.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(objConvertKey, cVar.f84441c)) {
                return cVar.getValue();
            }
        }
        return null;
    }

    protected c<K, V> getEntry(Object obj) {
        Object objConvertKey = convertKey(obj);
        int iHash = hash(objConvertKey);
        c<K, V>[] cVarArr = this.data;
        for (c<K, V> cVar = cVarArr[hashIndex(iHash, cVarArr.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(objConvertKey, cVar.f84441c)) {
                return cVar;
            }
        }
        return null;
    }

    protected int hash(Object obj) {
        int iHashCode = obj.hashCode();
        int i11 = iHashCode + (~(iHashCode << 9));
        int i12 = i11 ^ (i11 >>> 14);
        int i13 = i12 + (i12 << 4);
        return i13 ^ (i13 >>> 10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        Iterator<Map.Entry<K, V>> itCreateEntrySetIterator = createEntrySetIterator();
        int iHashCode = 0;
        while (itCreateEntrySetIterator.hasNext()) {
            iHashCode += itCreateEntrySetIterator.next().hashCode();
        }
        return iHashCode;
    }

    protected int hashIndex(int i11, int i12) {
        return i11 & (i12 - 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.size == 0;
    }

    protected boolean isEqualKey(Object obj, Object obj2) {
        return obj == obj2 || obj.equals(obj2);
    }

    protected boolean isEqualValue(Object obj, Object obj2) {
        return obj == obj2 || obj.equals(obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        if (this.keySet == null) {
            this.keySet = new f<>(this);
        }
        return this.keySet;
    }

    public p<K, V> mapIterator() {
        return this.size == 0 ? ah0.h.a() : new e(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        Object objConvertKey = convertKey(k11);
        int iHash = hash(objConvertKey);
        int iHashIndex = hashIndex(iHash, this.data.length);
        for (c<K, V> cVar = this.data[iHashIndex]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(objConvertKey, cVar.f84441c)) {
                V value = cVar.getValue();
                updateEntry(cVar, v11);
                return value;
            }
        }
        addMapping(iHashIndex, iHash, k11, v11);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        _putAll(map);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Object objConvertKey = convertKey(obj);
        int iHash = hash(objConvertKey);
        int iHashIndex = hashIndex(iHash, this.data.length);
        c<K, V> cVar = null;
        for (c<K, V> cVar2 = this.data[iHashIndex]; cVar2 != null; cVar2 = cVar2.f84439a) {
            if (cVar2.f84440b == iHash && isEqualKey(objConvertKey, cVar2.f84441c)) {
                V value = cVar2.getValue();
                removeMapping(cVar2, iHashIndex, cVar);
                return value;
            }
            cVar = cVar2;
        }
        return null;
    }

    protected void removeEntry(c<K, V> cVar, int i11, c<K, V> cVar2) {
        if (cVar2 == null) {
            this.data[i11] = cVar.f84439a;
        } else {
            cVar2.f84439a = cVar.f84439a;
        }
    }

    protected void removeMapping(c<K, V> cVar, int i11, c<K, V> cVar2) {
        this.modCount++;
        removeEntry(cVar, i11, cVar2);
        this.size--;
        destroyEntry(cVar);
    }

    protected void reuseEntry(c<K, V> cVar, int i11, int i12, K k11, V v11) {
        cVar.f84439a = this.data[i11];
        cVar.f84440b = i12;
        cVar.f84441c = k11;
        cVar.f84442d = v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        if (size() == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(size() * 32);
        sb2.append('{');
        p<K, V> pVarMapIterator = mapIterator();
        boolean zHasNext = pVarMapIterator.hasNext();
        while (zHasNext) {
            Object next = pVarMapIterator.next();
            Object value = pVarMapIterator.getValue();
            if (next == this) {
                next = "(this Map)";
            }
            sb2.append(next);
            sb2.append('=');
            if (value == this) {
                value = "(this Map)";
            }
            sb2.append(value);
            zHasNext = pVarMapIterator.hasNext();
            if (zHasNext) {
                sb2.append(StringUtil.COMMA);
                sb2.append(' ');
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    protected void updateEntry(c<K, V> cVar, V v11) {
        cVar.setValue(v11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        if (this.values == null) {
            this.values = new h<>(this);
        }
        return this.values;
    }

    protected a(int i11, float f11, int i12) {
        this.loadFactor = f11;
        this.data = new c[i11];
        this.threshold = i12;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.util.AbstractMap
    public a<K, V> clone() {
        try {
            a<K, V> aVar = (a) super.clone();
            aVar.data = new c[this.data.length];
            aVar.entrySet = null;
            aVar.keySet = null;
            aVar.values = null;
            aVar.modCount = 0;
            aVar.size = 0;
            aVar.init();
            aVar.putAll(this);
            return aVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    protected a(int i11) {
        this(i11, 0.75f);
    }

    protected a(int i11, float f11) {
        if (i11 >= 0) {
            if (f11 > 0.0f && !Float.isNaN(f11)) {
                this.loadFactor = f11;
                int iCalculateNewCapacity = calculateNewCapacity(i11);
                this.threshold = calculateThreshold(iCalculateNewCapacity, f11);
                this.data = new c[iCalculateNewCapacity];
                init();
                return;
            }
            throw new IllegalArgumentException("Load factor must be greater than 0");
        }
        throw new IllegalArgumentException("Initial capacity must be a non negative number");
    }

    protected a(Map<? extends K, ? extends V> map) {
        this(Math.max(map.size() * 2, 16), 0.75f);
        _putAll(map);
    }

    protected void init() {
    }
}
