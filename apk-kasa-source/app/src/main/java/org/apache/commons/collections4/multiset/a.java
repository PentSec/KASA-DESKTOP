package org.apache.commons.collections4.multiset;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Array;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.collections4.multiset.b;
import zg0.r;

/* JADX INFO: compiled from: AbstractMapMultiSet.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a<E> extends org.apache.commons.collections4.multiset.b<E> {
    private transient Map<E, d> map;
    private transient int modCount;
    private transient int size;

    /* JADX INFO: renamed from: org.apache.commons.collections4.multiset.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapMultiSet.java */
    protected static class C0653a<E> implements Iterator<r.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final a<E> f84490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final Iterator<Map.Entry<E, d>> f84491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected r.a<E> f84492c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected boolean f84493d = false;

        protected C0653a(Iterator<Map.Entry<E, d>> it, a<E> aVar) {
            this.f84491b = it;
            this.f84490a = aVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public r.a<E> next() {
            c cVar = new c(this.f84491b.next());
            this.f84492c = cVar;
            this.f84493d = true;
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84491b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f84493d) {
                throw new IllegalStateException("Iterator remove() can only be called once after next()");
            }
            this.f84491b.remove();
            this.f84492c = null;
            this.f84493d = false;
        }
    }

    /* JADX INFO: compiled from: AbstractMapMultiSet.java */
    private static class b<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<E> f84494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<Map.Entry<E, d>> f84495b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f84497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f84498e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Map.Entry<E, d> f84496c = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f84499f = false;

        public b(a<E> aVar) {
            this.f84494a = aVar;
            this.f84495b = ((a) aVar).map.entrySet().iterator();
            this.f84498e = ((a) aVar).modCount;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84497d > 0 || this.f84495b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (((a) this.f84494a).modCount != this.f84498e) {
                throw new ConcurrentModificationException();
            }
            if (this.f84497d == 0) {
                Map.Entry<E, d> next = this.f84495b.next();
                this.f84496c = next;
                this.f84497d = next.getValue().f84501a;
            }
            this.f84499f = true;
            this.f84497d--;
            return this.f84496c.getKey();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (((a) this.f84494a).modCount != this.f84498e) {
                throw new ConcurrentModificationException();
            }
            if (!this.f84499f) {
                throw new IllegalStateException();
            }
            d value = this.f84496c.getValue();
            int i11 = value.f84501a;
            if (i11 > 1) {
                value.f84501a = i11 - 1;
            } else {
                this.f84495b.remove();
            }
            a.access$210(this.f84494a);
            this.f84499f = false;
        }
    }

    /* JADX INFO: compiled from: AbstractMapMultiSet.java */
    protected static class c<E> extends b.AbstractC0654b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Map.Entry<E, d> f84500a;

        protected c(Map.Entry<E, d> entry) {
            this.f84500a = entry;
        }

        @Override // zg0.r.a
        public int getCount() {
            return this.f84500a.getValue().f84501a;
        }

        @Override // zg0.r.a
        public E getElement() {
            return this.f84500a.getKey();
        }
    }

    /* JADX INFO: compiled from: AbstractMapMultiSet.java */
    protected static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f84501a;

        d(int i11) {
            this.f84501a = i11;
        }

        public boolean equals(Object obj) {
            return (obj instanceof d) && ((d) obj).f84501a == this.f84501a;
        }

        public int hashCode() {
            return this.f84501a;
        }
    }

    /* JADX INFO: compiled from: AbstractMapMultiSet.java */
    protected static class e<E> extends ah0.c<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final a<E> f84502b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected E f84503c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected boolean f84504d;

        protected e(Iterator<E> it, a<E> aVar) {
            super(it);
            this.f84503c = null;
            this.f84504d = false;
            this.f84502b = aVar;
        }

        @Override // ah0.c, java.util.Iterator
        public E next() {
            E e11 = (E) super.next();
            this.f84503c = e11;
            this.f84504d = true;
            return e11;
        }

        @Override // ah0.e, java.util.Iterator
        public void remove() {
            if (!this.f84504d) {
                throw new IllegalStateException("Iterator remove() can only be called once after next()");
            }
            int count = this.f84502b.getCount(this.f84503c);
            super.remove();
            this.f84502b.remove(this.f84503c, count);
            this.f84503c = null;
            this.f84504d = false;
        }
    }

    protected a() {
    }

    static /* synthetic */ int access$210(a aVar) {
        int i11 = aVar.size;
        aVar.size = i11 - 1;
        return i11;
    }

    @Override // org.apache.commons.collections4.multiset.b, zg0.r
    public int add(E e11, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Occurrences must not be negative.");
        }
        d dVar = this.map.get(e11);
        int i12 = dVar != null ? dVar.f84501a : 0;
        if (i11 > 0) {
            this.modCount++;
            this.size += i11;
            if (dVar == null) {
                this.map.put(e11, new d(i11));
            } else {
                dVar.f84501a += i11;
            }
        }
        return i12;
    }

    @Override // org.apache.commons.collections4.multiset.b, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.modCount++;
        this.map.clear();
        this.size = 0;
    }

    @Override // org.apache.commons.collections4.multiset.b, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // org.apache.commons.collections4.multiset.b
    protected Iterator<r.a<E>> createEntrySetIterator() {
        return new C0653a(this.map.entrySet().iterator(), this);
    }

    @Override // org.apache.commons.collections4.multiset.b
    protected Iterator<E> createUniqueSetIterator() {
        return new e(getMap().keySet().iterator(), this);
    }

    @Override // org.apache.commons.collections4.multiset.b
    protected void doReadObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            Object object = objectInputStream.readObject();
            int i13 = objectInputStream.readInt();
            this.map.put((E) object, new d(i13));
            this.size += i13;
        }
    }

    @Override // org.apache.commons.collections4.multiset.b
    protected void doWriteObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.map.size());
        for (Map.Entry<E, d> entry : this.map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(entry.getValue().f84501a);
        }
    }

    @Override // org.apache.commons.collections4.multiset.b, java.util.Collection, zg0.r
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (rVar.size() != size()) {
            return false;
        }
        for (E e11 : this.map.keySet()) {
            if (rVar.getCount(e11) != getCount(e11)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.commons.collections4.multiset.b, zg0.r
    public int getCount(Object obj) {
        d dVar = this.map.get(obj);
        if (dVar != null) {
            return dVar.f84501a;
        }
        return 0;
    }

    protected Map<E, d> getMap() {
        return this.map;
    }

    @Override // org.apache.commons.collections4.multiset.b, java.util.Collection, zg0.r
    public int hashCode() {
        int iHashCode = 0;
        for (Map.Entry<E, d> entry : this.map.entrySet()) {
            E key = entry.getKey();
            iHashCode += entry.getValue().f84501a ^ (key == null ? 0 : key.hashCode());
        }
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // org.apache.commons.collections4.multiset.b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, zg0.r
    public Iterator<E> iterator() {
        return new b(this);
    }

    @Override // org.apache.commons.collections4.multiset.b, zg0.r
    public int remove(Object obj, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Occurrences must not be negative.");
        }
        d dVar = this.map.get(obj);
        if (dVar == null) {
            return 0;
        }
        int i12 = dVar.f84501a;
        if (i11 > 0) {
            this.modCount++;
            if (i11 < i12) {
                dVar.f84501a = i12 - i11;
                this.size -= i11;
            } else {
                this.map.remove(obj);
                this.size -= dVar.f84501a;
            }
        }
        return i12;
    }

    protected void setMap(Map<E, d> map) {
        this.map = map;
    }

    @Override // org.apache.commons.collections4.multiset.b, java.util.AbstractCollection, java.util.Collection, zg0.r
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        Object[] objArr = new Object[size()];
        int i11 = 0;
        for (Map.Entry<E, d> entry : this.map.entrySet()) {
            E key = entry.getKey();
            int i12 = entry.getValue().f84501a;
            while (i12 > 0) {
                objArr[i11] = key;
                i12--;
                i11++;
            }
        }
        return objArr;
    }

    @Override // org.apache.commons.collections4.multiset.b
    protected int uniqueElements() {
        return this.map.size();
    }

    protected a(Map<E, d> map) {
        this.map = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        }
        int i11 = 0;
        for (Map.Entry<E, d> entry : this.map.entrySet()) {
            E key = entry.getKey();
            int i12 = entry.getValue().f84501a;
            while (i12 > 0) {
                tArr[i11] = key;
                i12--;
                i11++;
            }
        }
        while (i11 < tArr.length) {
            tArr[i11] = null;
            i11++;
        }
        return tArr;
    }
}
