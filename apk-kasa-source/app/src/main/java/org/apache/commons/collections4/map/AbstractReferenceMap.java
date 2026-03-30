package org.apache.commons.collections4.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.commons.collections4.map.a;
import zg0.p;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractReferenceMap<K, V> extends org.apache.commons.collections4.map.a<K, V> {
    private ReferenceStrength keyType;
    private boolean purgeValues;
    private transient ReferenceQueue<Object> queue;
    private ReferenceStrength valueType;

    public enum ReferenceStrength {
        HARD(0),
        SOFT(1),
        WEAK(2);

        public final int value;

        ReferenceStrength(int i11) {
            this.value = i11;
        }

        public static ReferenceStrength resolve(int i11) {
            if (i11 == 0) {
                return HARD;
            }
            if (i11 == 1) {
                return SOFT;
            }
            if (i11 == 2) {
                return WEAK;
            }
            throw new IllegalArgumentException();
        }
    }

    static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractReferenceMap<K, V> f84383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f84384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        b<K, V> f84385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        b<K, V> f84386d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        K f84387e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        K f84388f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        V f84389g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        V f84390i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f84391k;

        public a(AbstractReferenceMap<K, V> abstractReferenceMap) {
            this.f84383a = abstractReferenceMap;
            this.f84384b = abstractReferenceMap.size() != 0 ? abstractReferenceMap.data.length : 0;
            this.f84391k = abstractReferenceMap.modCount;
        }

        private void a() {
            if (this.f84383a.modCount != this.f84391k) {
                throw new ConcurrentModificationException();
            }
        }

        private boolean d() {
            return this.f84388f == null || this.f84390i == null;
        }

        protected b<K, V> b() {
            a();
            return this.f84386d;
        }

        protected b<K, V> c() {
            a();
            if (d() && !hasNext()) {
                throw new NoSuchElementException();
            }
            b<K, V> bVar = this.f84385c;
            this.f84386d = bVar;
            this.f84385c = bVar.a();
            this.f84387e = this.f84388f;
            this.f84389g = this.f84390i;
            this.f84388f = null;
            this.f84390i = null;
            return this.f84386d;
        }

        public boolean hasNext() {
            a();
            while (d()) {
                b<K, V> bVar = this.f84385c;
                int i11 = this.f84384b;
                while (bVar == null && i11 > 0) {
                    i11--;
                    bVar = (b) this.f84383a.data[i11];
                }
                this.f84385c = bVar;
                this.f84384b = i11;
                if (bVar == null) {
                    this.f84387e = null;
                    this.f84389g = null;
                    return false;
                }
                this.f84388f = bVar.getKey();
                this.f84390i = bVar.getValue();
                if (d()) {
                    this.f84385c = this.f84385c.a();
                }
            }
            return true;
        }

        public void remove() {
            a();
            if (this.f84386d == null) {
                throw new IllegalStateException();
            }
            this.f84383a.remove(this.f84387e);
            this.f84386d = null;
            this.f84387e = null;
            this.f84389g = null;
            this.f84391k = this.f84383a.modCount;
        }
    }

    static class c<K, V> extends a.C0646a<K, V> {
        protected c(org.apache.commons.collections4.map.a<K, V> aVar) {
            super(aVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return toArray(new Object[size()]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            ArrayList arrayList = new ArrayList(size());
            Iterator<Map.Entry<K, V>> it = iterator();
            while (it.hasNext()) {
                arrayList.add(new org.apache.commons.collections4.keyvalue.d(it.next()));
            }
            return (T[]) arrayList.toArray(tArr);
        }
    }

    static class d<K, V> extends a<K, V> implements Iterator<Map.Entry<K, V>> {
        public d(AbstractReferenceMap<K, V> abstractReferenceMap) {
            super(abstractReferenceMap);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    static class e<K> extends a.f<K> {
        protected e(org.apache.commons.collections4.map.a<K, ?> aVar) {
            super(aVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return toArray(new Object[size()]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            ArrayList arrayList = new ArrayList(size());
            Iterator<K> it = iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            return (T[]) arrayList.toArray(tArr);
        }
    }

    static class f<K> extends a<K, Object> implements Iterator<K> {
        f(AbstractReferenceMap<K, ?> abstractReferenceMap) {
            super(abstractReferenceMap);
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    static class g<K, V> extends a<K, V> implements p<K, V> {
        protected g(AbstractReferenceMap<K, V> abstractReferenceMap) {
            super(abstractReferenceMap);
        }

        @Override // zg0.p
        public V getValue() {
            b<K, V> bVarB = b();
            if (bVarB != null) {
                return bVarB.getValue();
            }
            throw new IllegalStateException("getValue() can only be called after next() and before remove()");
        }

        @Override // zg0.p, java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    static class h<V> extends a.h<V> {
        protected h(org.apache.commons.collections4.map.a<?, V> aVar) {
            super(aVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return toArray(new Object[size()]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            ArrayList arrayList = new ArrayList(size());
            Iterator<V> it = iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            return (T[]) arrayList.toArray(tArr);
        }
    }

    static class i<V> extends a<Object, V> implements Iterator<V> {
        i(AbstractReferenceMap<?, V> abstractReferenceMap) {
            super(abstractReferenceMap);
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    static class j<T> extends SoftReference<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84393a;

        public j(int i11, T t11, ReferenceQueue<? super T> referenceQueue) {
            super(t11, referenceQueue);
            this.f84393a = i11;
        }

        public int hashCode() {
            return this.f84393a;
        }
    }

    static class k<T> extends WeakReference<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84394a;

        public k(int i11, T t11, ReferenceQueue<? super T> referenceQueue) {
            super(t11, referenceQueue);
            this.f84394a = i11;
        }

        public int hashCode() {
            return this.f84394a;
        }
    }

    protected AbstractReferenceMap() {
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
        while (this.queue.poll() != null) {
        }
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        purgeBeforeRead();
        a.c<K, V> entry = getEntry(obj);
        return (entry == null || entry.getValue() == null) ? false : true;
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        purgeBeforeRead();
        if (obj == null) {
            return false;
        }
        return super.containsValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.commons.collections4.map.a
    protected /* bridge */ /* synthetic */ a.c createEntry(a.c cVar, int i11, Object obj, Object obj2) {
        return createEntry((a.c<Object, Object>) cVar, i11, obj, obj2);
    }

    @Override // org.apache.commons.collections4.map.a
    protected Iterator<Map.Entry<K, V>> createEntrySetIterator() {
        return new d(this);
    }

    @Override // org.apache.commons.collections4.map.a
    protected Iterator<K> createKeySetIterator() {
        return new f(this);
    }

    @Override // org.apache.commons.collections4.map.a
    protected Iterator<V> createValuesIterator() {
        return new i(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.commons.collections4.map.a
    protected void doReadObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.keyType = ReferenceStrength.resolve(objectInputStream.readInt());
        this.valueType = ReferenceStrength.resolve(objectInputStream.readInt());
        this.purgeValues = objectInputStream.readBoolean();
        this.loadFactor = objectInputStream.readFloat();
        int i11 = objectInputStream.readInt();
        init();
        a.c<K, V>[] cVarArr = new a.c[i11];
        this.data = cVarArr;
        this.threshold = calculateThreshold(cVarArr.length, this.loadFactor);
        while (true) {
            Object object = objectInputStream.readObject();
            if (object == null) {
                return;
            } else {
                put(object, objectInputStream.readObject());
            }
        }
    }

    @Override // org.apache.commons.collections4.map.a
    protected void doWriteObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.keyType.value);
        objectOutputStream.writeInt(this.valueType.value);
        objectOutputStream.writeBoolean(this.purgeValues);
        objectOutputStream.writeFloat(this.loadFactor);
        objectOutputStream.writeInt(this.data.length);
        p<K, V> pVarMapIterator = mapIterator();
        while (pVarMapIterator.hasNext()) {
            objectOutputStream.writeObject(pVarMapIterator.next());
            objectOutputStream.writeObject(pVarMapIterator.getValue());
        }
        objectOutputStream.writeObject(null);
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new c(this);
        }
        return this.entrySet;
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        purgeBeforeRead();
        a.c<K, V> entry = getEntry(obj);
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    @Override // org.apache.commons.collections4.map.a
    protected a.c<K, V> getEntry(Object obj) {
        if (obj == null) {
            return null;
        }
        return super.getEntry(obj);
    }

    protected int hashEntry(Object obj, Object obj2) {
        return (obj == null ? 0 : obj.hashCode()) ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // org.apache.commons.collections4.map.a
    protected void init() {
        this.queue = new ReferenceQueue<>();
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        purgeBeforeRead();
        return super.isEmpty();
    }

    @Override // org.apache.commons.collections4.map.a
    protected boolean isEqualKey(Object obj, Object obj2) {
        if (this.keyType != ReferenceStrength.HARD) {
            obj2 = ((Reference) obj2).get();
        }
        return obj == obj2 || obj.equals(obj2);
    }

    protected boolean isKeyType(ReferenceStrength referenceStrength) {
        return this.keyType == referenceStrength;
    }

    protected boolean isValueType(ReferenceStrength referenceStrength) {
        return this.valueType == referenceStrength;
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        if (this.keySet == null) {
            this.keySet = new e(this);
        }
        return this.keySet;
    }

    @Override // org.apache.commons.collections4.map.a, zg0.j
    public p<K, V> mapIterator() {
        return new g(this);
    }

    protected void purge() {
        Reference<? extends Object> referencePoll = this.queue.poll();
        while (referencePoll != null) {
            purge(referencePoll);
            referencePoll = this.queue.poll();
        }
    }

    protected void purgeBeforeRead() {
        purge();
    }

    protected void purgeBeforeWrite() {
        purge();
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("null keys not allowed");
        }
        if (v11 == null) {
            throw new NullPointerException("null values not allowed");
        }
        purgeBeforeWrite();
        return (V) super.put(k11, v11);
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        purgeBeforeWrite();
        return (V) super.remove(obj);
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public int size() {
        purgeBeforeRead();
        return super.size();
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        if (this.values == null) {
            this.values = new h(this);
        }
        return this.values;
    }

    protected AbstractReferenceMap(ReferenceStrength referenceStrength, ReferenceStrength referenceStrength2, int i11, float f11, boolean z11) {
        super(i11, f11);
        this.keyType = referenceStrength;
        this.valueType = referenceStrength2;
        this.purgeValues = z11;
    }

    @Override // org.apache.commons.collections4.map.a
    protected b<K, V> createEntry(a.c<K, V> cVar, int i11, K k11, V v11) {
        return new b<>(this, cVar, i11, k11, v11);
    }

    protected void purge(Reference<?> reference) {
        int iHashIndex = hashIndex(reference.hashCode(), this.data.length);
        a.c<K, V> cVar = null;
        for (a.c<K, V> cVar2 = this.data[iHashIndex]; cVar2 != null; cVar2 = cVar2.f84439a) {
            b bVar = (b) cVar2;
            if (bVar.d(reference)) {
                if (cVar == null) {
                    this.data[iHashIndex] = cVar2.f84439a;
                } else {
                    cVar.f84439a = cVar2.f84439a;
                }
                this.size--;
                bVar.c();
                return;
            }
            cVar = cVar2;
        }
    }

    protected static class b<K, V> extends a.c<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AbstractReferenceMap<K, V> f84392e;

        public b(AbstractReferenceMap<K, V> abstractReferenceMap, a.c<K, V> cVar, int i11, K k11, V v11) {
            super(cVar, i11, null, null);
            this.f84392e = abstractReferenceMap;
            this.f84441c = e(((AbstractReferenceMap) abstractReferenceMap).keyType, k11, i11);
            this.f84442d = e(((AbstractReferenceMap) abstractReferenceMap).valueType, v11, i11);
        }

        protected b<K, V> a() {
            return (b) this.f84439a;
        }

        protected void b() {
            this.f84442d = null;
        }

        protected boolean d(Reference<?> reference) {
            ReferenceStrength referenceStrength = ((AbstractReferenceMap) this.f84392e).keyType;
            ReferenceStrength referenceStrength2 = ReferenceStrength.HARD;
            boolean z11 = true;
            if (!(referenceStrength != referenceStrength2 && this.f84441c == reference) && (((AbstractReferenceMap) this.f84392e).valueType == referenceStrength2 || this.f84442d != reference)) {
                z11 = false;
            }
            if (z11) {
                if (((AbstractReferenceMap) this.f84392e).keyType != referenceStrength2) {
                    ((Reference) this.f84441c).clear();
                }
                if (((AbstractReferenceMap) this.f84392e).valueType != referenceStrength2) {
                    ((Reference) this.f84442d).clear();
                } else if (((AbstractReferenceMap) this.f84392e).purgeValues) {
                    b();
                }
            }
            return z11;
        }

        protected <T> Object e(ReferenceStrength referenceStrength, T t11, int i11) {
            if (referenceStrength == ReferenceStrength.HARD) {
                return t11;
            }
            if (referenceStrength == ReferenceStrength.SOFT) {
                return new j(i11, t11, ((AbstractReferenceMap) this.f84392e).queue);
            }
            if (referenceStrength == ReferenceStrength.WEAK) {
                return new k(i11, t11, ((AbstractReferenceMap) this.f84392e).queue);
            }
            throw new Error();
        }

        @Override // org.apache.commons.collections4.map.a.c, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null || value == null) {
                return false;
            }
            return this.f84392e.isEqualKey(key, this.f84441c) && this.f84392e.isEqualValue(value, getValue());
        }

        @Override // org.apache.commons.collections4.map.a.c, java.util.Map.Entry, zg0.n
        public K getKey() {
            return ((AbstractReferenceMap) this.f84392e).keyType == ReferenceStrength.HARD ? (K) this.f84441c : (K) ((Reference) this.f84441c).get();
        }

        @Override // org.apache.commons.collections4.map.a.c, java.util.Map.Entry, zg0.n
        public V getValue() {
            return ((AbstractReferenceMap) this.f84392e).valueType == ReferenceStrength.HARD ? (V) this.f84442d : (V) ((Reference) this.f84442d).get();
        }

        @Override // org.apache.commons.collections4.map.a.c, java.util.Map.Entry
        public int hashCode() {
            return this.f84392e.hashEntry(getKey(), getValue());
        }

        @Override // org.apache.commons.collections4.map.a.c, java.util.Map.Entry
        public V setValue(V v11) {
            V value = getValue();
            if (((AbstractReferenceMap) this.f84392e).valueType != ReferenceStrength.HARD) {
                ((Reference) this.f84442d).clear();
            }
            this.f84442d = e(((AbstractReferenceMap) this.f84392e).valueType, v11, this.f84440b);
            return value;
        }

        protected void c() {
        }
    }
}
