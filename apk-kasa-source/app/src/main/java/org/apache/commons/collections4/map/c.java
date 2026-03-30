package org.apache.commons.collections4.map;

import ah0.i;
import ah0.j;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import org.apache.commons.collections4.map.a;
import zg0.u;
import zg0.v;
import zg0.w;
import zg0.y;

/* JADX INFO: compiled from: AbstractLinkedMap.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class c<K, V> extends org.apache.commons.collections4.map.a<K, V> implements v<K, V> {
    transient C0647c<K, V> header;

    /* JADX INFO: compiled from: AbstractLinkedMap.java */
    protected static class a<K, V> extends d<K, V> implements u<Map.Entry<K, V>>, y<Map.Entry<K, V>> {
        protected a(c<K, V> cVar) {
            super(cVar);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return super.b();
        }
    }

    /* JADX INFO: compiled from: AbstractLinkedMap.java */
    protected static class b<K> extends d<K, Object> implements u<K>, y<K> {
        protected b(c<K, ?> cVar) {
            super(cVar);
        }

        @Override // java.util.Iterator
        public K next() {
            return super.b().getKey();
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.collections4.map.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractLinkedMap.java */
    protected static class C0647c<K, V> extends a.c<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected C0647c<K, V> f84450e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected C0647c<K, V> f84451f;

        protected C0647c(a.c<K, V> cVar, int i11, Object obj, V v11) {
            super(cVar, i11, obj, v11);
        }
    }

    /* JADX INFO: compiled from: AbstractLinkedMap.java */
    protected static abstract class d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final c<K, V> f84452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected C0647c<K, V> f84453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected C0647c<K, V> f84454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f84455d;

        protected d(c<K, V> cVar) {
            this.f84452a = cVar;
            this.f84454c = cVar.header.f84451f;
            this.f84455d = cVar.modCount;
        }

        protected C0647c<K, V> a() {
            return this.f84453b;
        }

        protected C0647c<K, V> b() {
            c<K, V> cVar = this.f84452a;
            if (cVar.modCount != this.f84455d) {
                throw new ConcurrentModificationException();
            }
            C0647c<K, V> c0647c = this.f84454c;
            if (c0647c == cVar.header) {
                throw new NoSuchElementException("No next() entry in the iteration");
            }
            this.f84453b = c0647c;
            this.f84454c = c0647c.f84451f;
            return c0647c;
        }

        public boolean hasNext() {
            return this.f84454c != this.f84452a.header;
        }

        public void remove() {
            C0647c<K, V> c0647c = this.f84453b;
            if (c0647c == null) {
                throw new IllegalStateException("remove() can only be called once after next()");
            }
            c<K, V> cVar = this.f84452a;
            if (cVar.modCount != this.f84455d) {
                throw new ConcurrentModificationException();
            }
            cVar.remove(c0647c.getKey());
            this.f84453b = null;
            this.f84455d = this.f84452a.modCount;
        }

        public String toString() {
            if (this.f84453b == null) {
                return "Iterator[]";
            }
            return "Iterator[" + this.f84453b.getKey() + "=" + this.f84453b.getValue() + "]";
        }
    }

    /* JADX INFO: compiled from: AbstractLinkedMap.java */
    protected static class e<K, V> extends d<K, V> implements w<K, V>, y<K> {
        protected e(c<K, V> cVar) {
            super(cVar);
        }

        @Override // zg0.p
        public V getValue() {
            C0647c<K, V> c0647cA = a();
            if (c0647cA != null) {
                return c0647cA.getValue();
            }
            throw new IllegalStateException("getValue() can only be called after next() and before remove()");
        }

        @Override // zg0.p, java.util.Iterator
        public K next() {
            return super.b().getKey();
        }
    }

    /* JADX INFO: compiled from: AbstractLinkedMap.java */
    protected static class f<V> extends d<Object, V> implements u<V>, y<V> {
        protected f(c<?, V> cVar) {
            super(cVar);
        }

        @Override // java.util.Iterator
        public V next() {
            return super.b().getValue();
        }
    }

    protected c() {
    }

    @Override // org.apache.commons.collections4.map.a
    protected void addEntry(a.c<K, V> cVar, int i11) {
        C0647c<K, V> c0647c = (C0647c) cVar;
        C0647c<K, V> c0647c2 = this.header;
        c0647c.f84451f = c0647c2;
        c0647c.f84450e = c0647c2.f84450e;
        c0647c2.f84450e.f84451f = c0647c;
        c0647c2.f84450e = c0647c;
        this.data[i11] = c0647c;
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
        C0647c<K, V> c0647c = this.header;
        c0647c.f84451f = c0647c;
        c0647c.f84450e = c0647c;
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            C0647c<K, V> c0647c = this.header;
            do {
                c0647c = c0647c.f84451f;
                if (c0647c == this.header) {
                    return false;
                }
            } while (c0647c.getValue() != null);
            return true;
        }
        C0647c<K, V> c0647c2 = this.header;
        do {
            c0647c2 = c0647c2.f84451f;
            if (c0647c2 == this.header) {
                return false;
            }
        } while (!isEqualValue(obj, c0647c2.getValue()));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.commons.collections4.map.a
    protected /* bridge */ /* synthetic */ a.c createEntry(a.c cVar, int i11, Object obj, Object obj2) {
        return createEntry((a.c<Object, Object>) cVar, i11, obj, obj2);
    }

    @Override // org.apache.commons.collections4.map.a
    protected Iterator<Map.Entry<K, V>> createEntrySetIterator() {
        return size() == 0 ? i.a() : new a(this);
    }

    @Override // org.apache.commons.collections4.map.a
    protected Iterator<K> createKeySetIterator() {
        return size() == 0 ? i.a() : new b(this);
    }

    @Override // org.apache.commons.collections4.map.a
    protected Iterator<V> createValuesIterator() {
        return size() == 0 ? i.a() : new f(this);
    }

    protected C0647c<K, V> entryAfter(C0647c<K, V> c0647c) {
        return c0647c.f84451f;
    }

    protected C0647c<K, V> entryBefore(C0647c<K, V> c0647c) {
        return c0647c.f84450e;
    }

    @Override // zg0.v, java.util.SortedMap
    public K firstKey() {
        if (this.size != 0) {
            return this.header.f84451f.getKey();
        }
        throw new NoSuchElementException("Map is empty");
    }

    @Override // org.apache.commons.collections4.map.a
    protected void init() {
        C0647c<K, V> c0647cCreateEntry = createEntry((a.c) null, -1, (Object) null, (Object) null);
        this.header = c0647cCreateEntry;
        c0647cCreateEntry.f84451f = c0647cCreateEntry;
        c0647cCreateEntry.f84450e = c0647cCreateEntry;
    }

    @Override // zg0.v, java.util.SortedMap
    public K lastKey() {
        if (this.size != 0) {
            return this.header.f84450e.getKey();
        }
        throw new NoSuchElementException("Map is empty");
    }

    @Override // zg0.v
    public K nextKey(Object obj) {
        C0647c<K, V> c0647c;
        C0647c<K, V> entry = getEntry(obj);
        if (entry == null || (c0647c = entry.f84451f) == this.header) {
            return null;
        }
        return c0647c.getKey();
    }

    @Override // zg0.v
    public K previousKey(Object obj) {
        C0647c<K, V> c0647c;
        C0647c<K, V> entry = getEntry(obj);
        if (entry == null || (c0647c = entry.f84450e) == this.header) {
            return null;
        }
        return c0647c.getKey();
    }

    @Override // org.apache.commons.collections4.map.a
    protected void removeEntry(a.c<K, V> cVar, int i11, a.c<K, V> cVar2) {
        C0647c c0647c = (C0647c) cVar;
        C0647c<K, V> c0647c2 = c0647c.f84450e;
        c0647c2.f84451f = c0647c.f84451f;
        c0647c.f84451f.f84450e = c0647c2;
        c0647c.f84451f = null;
        c0647c.f84450e = null;
        super.removeEntry(cVar, i11, cVar2);
    }

    protected c(int i11, float f11, int i12) {
        super(i11, f11, i12);
    }

    @Override // org.apache.commons.collections4.map.a
    protected C0647c<K, V> createEntry(a.c<K, V> cVar, int i11, K k11, V v11) {
        return new C0647c<>(cVar, i11, convertKey(k11), v11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.map.a
    public C0647c<K, V> getEntry(Object obj) {
        return (C0647c) super.getEntry(obj);
    }

    @Override // org.apache.commons.collections4.map.a, zg0.j
    public w<K, V> mapIterator() {
        return this.size == 0 ? j.a() : new e(this);
    }

    protected c(int i11) {
        super(i11);
    }

    protected C0647c<K, V> getEntry(int i11) {
        C0647c<K, V> c0647c;
        if (i11 >= 0) {
            int i12 = this.size;
            if (i11 < i12) {
                if (i11 < i12 / 2) {
                    c0647c = this.header.f84451f;
                    for (int i13 = 0; i13 < i11; i13++) {
                        c0647c = c0647c.f84451f;
                    }
                } else {
                    c0647c = this.header;
                    while (i12 > i11) {
                        c0647c = c0647c.f84450e;
                        i12--;
                    }
                }
                return c0647c;
            }
            throw new IndexOutOfBoundsException("Index " + i11 + " is invalid for size " + this.size);
        }
        throw new IndexOutOfBoundsException("Index " + i11 + " is less than zero");
    }

    protected c(int i11, float f11) {
        super(i11, f11);
    }

    protected c(Map<? extends K, ? extends V> map) {
        super(map);
    }
}
