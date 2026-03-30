package org.apache.commons.collections4.bag;

import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections4.set.UnmodifiableSet;

/* JADX INFO: compiled from: AbstractMapBag.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a<E> implements zg0.a<E> {
    private transient Map<E, b> map;
    private transient int modCount;
    private int size;
    private transient Set<E> uniqueSet;

    /* JADX INFO: renamed from: org.apache.commons.collections4.bag.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapBag.java */
    static class C0642a<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<E> f84293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<Map.Entry<E, b>> f84294b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f84296d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f84297e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Map.Entry<E, b> f84295c = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f84298f = false;

        public C0642a(a<E> aVar) {
            this.f84293a = aVar;
            this.f84294b = ((a) aVar).map.entrySet().iterator();
            this.f84297e = ((a) aVar).modCount;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84296d > 0 || this.f84294b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (((a) this.f84293a).modCount != this.f84297e) {
                throw new ConcurrentModificationException();
            }
            if (this.f84296d == 0) {
                Map.Entry<E, b> next = this.f84294b.next();
                this.f84295c = next;
                this.f84296d = next.getValue().f84299a;
            }
            this.f84298f = true;
            this.f84296d--;
            return this.f84295c.getKey();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (((a) this.f84293a).modCount != this.f84297e) {
                throw new ConcurrentModificationException();
            }
            if (!this.f84298f) {
                throw new IllegalStateException();
            }
            b value = this.f84295c.getValue();
            int i11 = value.f84299a;
            if (i11 > 1) {
                value.f84299a = i11 - 1;
            } else {
                this.f84294b.remove();
            }
            a.access$210(this.f84293a);
            this.f84298f = false;
        }
    }

    /* JADX INFO: compiled from: AbstractMapBag.java */
    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f84299a;

        b(int i11) {
            this.f84299a = i11;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && ((b) obj).f84299a == this.f84299a;
        }

        public int hashCode() {
            return this.f84299a;
        }
    }

    protected a() {
    }

    static /* synthetic */ int access$210(a aVar) {
        int i11 = aVar.size;
        aVar.size = i11 - 1;
        return i11;
    }

    @Override // java.util.Collection
    public boolean add(E e11) {
        return add(e11, 1);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        while (true) {
            boolean z11 = false;
            while (it.hasNext()) {
                boolean zAdd = add(it.next());
                if (z11 || zAdd) {
                    z11 = true;
                }
            }
            return z11;
        }
    }

    @Override // java.util.Collection
    public void clear() {
        this.modCount++;
        this.map.clear();
        this.size = 0;
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return collection instanceof zg0.a ? containsAll((zg0.a<?>) collection) : containsAll((zg0.a<?>) new HashBag(collection));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void doReadObject(Map<E, b> map, ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.map = map;
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            Object object = objectInputStream.readObject();
            int i13 = objectInputStream.readInt();
            map.put(object, new b(i13));
            this.size += i13;
        }
    }

    protected void doWriteObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.map.size());
        for (Map.Entry<E, b> entry : this.map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(entry.getValue().f84299a);
        }
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zg0.a)) {
            return false;
        }
        zg0.a aVar = (zg0.a) obj;
        if (aVar.size() != size()) {
            return false;
        }
        for (E e11 : this.map.keySet()) {
            if (aVar.getCount(e11) != getCount(e11)) {
                return false;
            }
        }
        return true;
    }

    @Override // zg0.a
    public int getCount(Object obj) {
        b bVar = this.map.get(obj);
        if (bVar != null) {
            return bVar.f84299a;
        }
        return 0;
    }

    protected Map<E, b> getMap() {
        return this.map;
    }

    @Override // java.util.Collection
    public int hashCode() {
        int iHashCode = 0;
        for (Map.Entry<E, b> entry : this.map.entrySet()) {
            E key = entry.getKey();
            iHashCode += entry.getValue().f84299a ^ (key == null ? 0 : key.hashCode());
        }
        return iHashCode;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // zg0.a, java.lang.Iterable
    public Iterator<E> iterator() {
        return new C0642a(this);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        b bVar = this.map.get(obj);
        if (bVar == null) {
            return false;
        }
        this.modCount++;
        this.map.remove(obj);
        this.size -= bVar.f84299a;
        return true;
    }

    @Override // zg0.a
    public boolean removeAll(Collection<?> collection) {
        if (collection == null) {
            return false;
        }
        Iterator<?> it = collection.iterator();
        while (true) {
            boolean z11 = false;
            while (it.hasNext()) {
                boolean zRemove = remove(it.next(), 1);
                if (z11 || zRemove) {
                    z11 = true;
                }
            }
            return z11;
        }
    }

    @Override // zg0.a
    public boolean retainAll(Collection<?> collection) {
        return collection instanceof zg0.a ? retainAll((zg0.a<?>) collection) : retainAll((zg0.a<?>) new HashBag(collection));
    }

    @Override // zg0.a, java.util.Collection
    public int size() {
        return this.size;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        Object[] objArr = new Object[size()];
        int i11 = 0;
        for (E e11 : this.map.keySet()) {
            int count = getCount(e11);
            while (count > 0) {
                objArr[i11] = e11;
                count--;
                i11++;
            }
        }
        return objArr;
    }

    public String toString() {
        if (size() == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        Iterator<E> it = uniqueSet().iterator();
        while (it.hasNext()) {
            E next = it.next();
            sb2.append(getCount(next));
            sb2.append(':');
            sb2.append(next);
            if (it.hasNext()) {
                sb2.append(StringUtil.COMMA);
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // zg0.a
    public Set<E> uniqueSet() {
        if (this.uniqueSet == null) {
            this.uniqueSet = UnmodifiableSet.unmodifiableSet(this.map.keySet());
        }
        return this.uniqueSet;
    }

    protected a(Map<E, b> map) {
        this.map = map;
    }

    @Override // zg0.a
    public boolean add(E e11, int i11) {
        this.modCount++;
        if (i11 > 0) {
            b bVar = this.map.get(e11);
            this.size += i11;
            if (bVar == null) {
                this.map.put(e11, new b(i11));
                return true;
            }
            bVar.f84299a += i11;
        }
        return false;
    }

    boolean containsAll(zg0.a<?> aVar) {
        for (Object obj : aVar.uniqueSet()) {
            if (getCount(obj) < aVar.getCount(obj)) {
                return false;
            }
        }
        return true;
    }

    boolean retainAll(zg0.a<?> aVar) {
        HashBag hashBag = new HashBag();
        for (E e11 : uniqueSet()) {
            int count = getCount(e11);
            int count2 = aVar.getCount(e11);
            if (1 <= count2 && count2 <= count) {
                hashBag.add(e11, count - count2);
            } else {
                hashBag.add(e11, count);
            }
        }
        if (hashBag.isEmpty()) {
            return false;
        }
        return removeAll(hashBag);
    }

    @Override // zg0.a
    public boolean remove(Object obj, int i11) {
        b bVar = this.map.get(obj);
        if (bVar == null || i11 <= 0) {
            return false;
        }
        this.modCount++;
        int i12 = bVar.f84299a;
        if (i11 < i12) {
            bVar.f84299a = i12 - i11;
            this.size -= i11;
        } else {
            this.map.remove(obj);
            this.size -= bVar.f84299a;
        }
        return true;
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        }
        int i11 = 0;
        for (E e11 : this.map.keySet()) {
            int count = getCount(e11);
            while (count > 0) {
                tArr[i11] = e11;
                count--;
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
