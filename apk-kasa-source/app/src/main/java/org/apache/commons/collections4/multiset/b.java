package org.apache.commons.collections4.multiset;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import zg0.d0;
import zg0.m;
import zg0.r;

/* JADX INFO: compiled from: AbstractMultiSet.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b<E> extends AbstractCollection<E> implements r<E> {
    private transient Set<r.a<E>> entrySet;
    private transient Set<E> uniqueSet;

    /* JADX INFO: compiled from: AbstractMultiSet.java */
    class a implements d0<r.a<E>, E> {
        a() {
        }

        @Override // zg0.d0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public E transform(r.a<E> aVar) {
            return aVar.getElement();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: org.apache.commons.collections4.multiset.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMultiSet.java */
    public static abstract class AbstractC0654b<E> implements r.a<E> {
        protected AbstractC0654b() {
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof r.a)) {
                return false;
            }
            r.a aVar = (r.a) obj;
            E element = getElement();
            Object element2 = aVar.getElement();
            if (getCount() == aVar.getCount()) {
                return element == element2 || (element != null && element.equals(element2));
            }
            return false;
        }

        public int hashCode() {
            E element = getElement();
            return (element == null ? 0 : element.hashCode()) ^ getCount();
        }

        public String toString() {
            return String.format("%s:%d", getElement(), Integer.valueOf(getCount()));
        }
    }

    /* JADX INFO: compiled from: AbstractMultiSet.java */
    protected static class c<E> extends AbstractSet<r.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b<E> f84506a;

        protected c(b<E> bVar) {
            this.f84506a = bVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof r.a)) {
                return false;
            }
            r.a aVar = (r.a) obj;
            return this.f84506a.getCount(aVar.getElement()) == aVar.getCount();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<r.a<E>> iterator() {
            return this.f84506a.createEntrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int count;
            if (!(obj instanceof r.a)) {
                return false;
            }
            r.a aVar = (r.a) obj;
            Object element = aVar.getElement();
            if (!this.f84506a.contains(element) || aVar.getCount() != (count = this.f84506a.getCount(element))) {
                return false;
            }
            this.f84506a.remove(element, count);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f84506a.uniqueElements();
        }
    }

    /* JADX INFO: compiled from: AbstractMultiSet.java */
    private static class d<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b<E> f84507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<r.a<E>> f84508b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f84510d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r.a<E> f84509c = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f84511e = false;

        public d(b<E> bVar) {
            this.f84507a = bVar;
            this.f84508b = bVar.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84510d > 0 || this.f84508b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.f84510d == 0) {
                r.a<E> next = this.f84508b.next();
                this.f84509c = next;
                this.f84510d = next.getCount();
            }
            this.f84511e = true;
            this.f84510d--;
            return this.f84509c.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f84511e) {
                throw new IllegalStateException();
            }
            if (this.f84509c.getCount() > 1) {
                this.f84507a.remove(this.f84509c.getElement());
            } else {
                this.f84508b.remove();
            }
            this.f84511e = false;
        }
    }

    /* JADX INFO: compiled from: AbstractMultiSet.java */
    protected static class e<E> extends AbstractSet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final b<E> f84512a;

        protected e(b<E> bVar) {
            this.f84512a = bVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f84512a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f84512a.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.f84512a.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return this.f84512a.createUniqueSetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            b<E> bVar = this.f84512a;
            return bVar.remove(obj, bVar.getCount(obj)) != 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f84512a.uniqueElements();
        }
    }

    protected b() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(E e11) {
        add(e11, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Iterator<r.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return getCount(obj) > 0;
    }

    protected Set<r.a<E>> createEntrySet() {
        return new c(this);
    }

    protected abstract Iterator<r.a<E>> createEntrySetIterator();

    protected Set<E> createUniqueSet() {
        return new e(this);
    }

    protected Iterator<E> createUniqueSetIterator() {
        return m.e(entrySet().iterator(), new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void doReadObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            setCount(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    protected void doWriteObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(entrySet().size());
        for (r.a<E> aVar : entrySet()) {
            objectOutputStream.writeObject(aVar.getElement());
            objectOutputStream.writeInt(aVar.getCount());
        }
    }

    @Override // zg0.r
    public Set<r.a<E>> entrySet() {
        if (this.entrySet == null) {
            this.entrySet = createEntrySet();
        }
        return this.entrySet;
    }

    @Override // java.util.Collection, zg0.r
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
        for (r.a<E> aVar : entrySet()) {
            if (rVar.getCount(aVar.getElement()) != getCount(aVar.getElement())) {
                return false;
            }
        }
        return true;
    }

    public int getCount(Object obj) {
        for (r.a<E> aVar : entrySet()) {
            E element = aVar.getElement();
            if (element == obj || (element != null && element.equals(obj))) {
                return aVar.getCount();
            }
        }
        return 0;
    }

    @Override // java.util.Collection, zg0.r
    public int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, zg0.r
    public Iterator<E> iterator() {
        return new d(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return remove(obj, 1) != 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        boolean z11;
        while (true) {
            for (Object obj : collection) {
                z11 = z11 || (remove(obj, getCount(obj)) != 0);
            }
            return z11;
        }
    }

    @Override // zg0.r
    public int setCount(E e11, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Count must not be negative.");
        }
        int count = getCount(e11);
        if (count < i11) {
            add(e11, i11 - count);
        } else {
            remove(e11, count - i11);
        }
        return count;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, zg0.r
    public int size() {
        Iterator<r.a<E>> it = entrySet().iterator();
        int count = 0;
        while (it.hasNext()) {
            count += it.next().getCount();
        }
        return count;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    protected abstract int uniqueElements();

    @Override // zg0.r
    public Set<E> uniqueSet() {
        if (this.uniqueSet == null) {
            this.uniqueSet = createUniqueSet();
        }
        return this.uniqueSet;
    }

    public int add(E e11, int i11) {
        throw new UnsupportedOperationException();
    }

    public int remove(Object obj, int i11) {
        throw new UnsupportedOperationException();
    }
}
