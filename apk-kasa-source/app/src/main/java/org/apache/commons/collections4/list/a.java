package org.apache.commons.collections4.list;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import zg0.u;

/* JADX INFO: compiled from: AbstractLinkedList.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a<E> implements List<E> {
    transient d<E> header;
    transient int modCount;
    transient int size;

    /* JADX INFO: renamed from: org.apache.commons.collections4.list.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractLinkedList.java */
    protected static class C0643a<E> implements ListIterator<E>, u<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final a<E> f84366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected d<E> f84367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f84368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected d<E> f84369d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f84370e;

        protected C0643a(a<E> aVar, int i11) throws IndexOutOfBoundsException {
            this.f84366a = aVar;
            this.f84370e = aVar.modCount;
            this.f84367b = aVar.getNode(i11, true);
            this.f84368c = i11;
        }

        protected void a() {
            if (this.f84366a.modCount != this.f84370e) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(E e11) {
            a();
            this.f84366a.addNodeBefore(this.f84367b, e11);
            this.f84369d = null;
            this.f84368c++;
            this.f84370e++;
        }

        protected d<E> b() throws IllegalStateException {
            d<E> dVar = this.f84369d;
            if (dVar != null) {
                return dVar;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f84367b != this.f84366a.header;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f84367b.f84376a != this.f84366a.header;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException("No element at index " + this.f84368c + ".");
            }
            E eA = this.f84367b.a();
            d<E> dVar = this.f84367b;
            this.f84369d = dVar;
            this.f84367b = dVar.f84377b;
            this.f84368c++;
            return eA;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f84368c;
        }

        @Override // java.util.ListIterator
        public E previous() {
            a();
            if (!hasPrevious()) {
                throw new NoSuchElementException("Already at start of list.");
            }
            d<E> dVar = this.f84367b.f84376a;
            this.f84367b = dVar;
            E eA = dVar.a();
            this.f84369d = this.f84367b;
            this.f84368c--;
            return eA;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return nextIndex() - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            a();
            d<E> dVar = this.f84369d;
            d<E> dVar2 = this.f84367b;
            if (dVar == dVar2) {
                this.f84367b = dVar2.f84377b;
                this.f84366a.removeNode(b());
            } else {
                this.f84366a.removeNode(b());
                this.f84368c--;
            }
            this.f84369d = null;
            this.f84370e++;
        }

        @Override // java.util.ListIterator
        public void set(E e11) {
            a();
            b().b(e11);
        }
    }

    /* JADX INFO: compiled from: AbstractLinkedList.java */
    protected static class b<E> extends AbstractList<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a<E> f84371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f84372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f84373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f84374d;

        protected b(a<E> aVar, int i11, int i12) {
            if (i11 < 0) {
                throw new IndexOutOfBoundsException("fromIndex = " + i11);
            }
            if (i12 > aVar.size()) {
                throw new IndexOutOfBoundsException("toIndex = " + i12);
            }
            if (i11 <= i12) {
                this.f84371a = aVar;
                this.f84372b = i11;
                this.f84373c = i12 - i11;
                this.f84374d = aVar.modCount;
                return;
            }
            throw new IllegalArgumentException("fromIndex(" + i11 + ") > toIndex(" + i12 + ")");
        }

        protected void a() {
            if (this.f84371a.modCount != this.f84374d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i11, E e11) {
            b(i11, this.f84373c + 1);
            a();
            this.f84371a.add(i11 + this.f84372b, e11);
            this.f84374d = this.f84371a.modCount;
            this.f84373c++;
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> collection) {
            return addAll(this.f84373c, collection);
        }

        protected void b(int i11, int i12) {
            if (i11 < 0 || i11 >= i12) {
                throw new IndexOutOfBoundsException("Index '" + i11 + "' out of bounds for size '" + this.f84373c + "'");
            }
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            a();
            Iterator<E> it = iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i11) {
            b(i11, this.f84373c);
            a();
            return this.f84371a.get(i11 + this.f84372b);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<E> iterator() {
            a();
            return this.f84371a.createSubListIterator(this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int i11) {
            b(i11, this.f84373c + 1);
            a();
            return this.f84371a.createSubListListIterator(this, i11);
        }

        @Override // java.util.AbstractList, java.util.List
        public E remove(int i11) {
            b(i11, this.f84373c);
            a();
            E eRemove = this.f84371a.remove(i11 + this.f84372b);
            this.f84374d = this.f84371a.modCount;
            this.f84373c--;
            ((AbstractList) this).modCount++;
            return eRemove;
        }

        @Override // java.util.AbstractList, java.util.List
        public E set(int i11, E e11) {
            b(i11, this.f84373c);
            a();
            return this.f84371a.set(i11 + this.f84372b, e11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            a();
            return this.f84373c;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<E> subList(int i11, int i12) {
            a<E> aVar = this.f84371a;
            int i13 = this.f84372b;
            return new b(aVar, i11 + i13, i12 + i13);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i11, Collection<? extends E> collection) {
            b(i11, this.f84373c + 1);
            int size = collection.size();
            if (size == 0) {
                return false;
            }
            a();
            this.f84371a.addAll(this.f84372b + i11, collection);
            this.f84374d = this.f84371a.modCount;
            this.f84373c += size;
            ((AbstractList) this).modCount++;
            return true;
        }
    }

    /* JADX INFO: compiled from: AbstractLinkedList.java */
    protected static class c<E> extends C0643a<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final b<E> f84375f;

        protected c(b<E> bVar, int i11) {
            super(bVar.f84371a, i11 + bVar.f84372b);
            this.f84375f = bVar;
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public void add(E e11) {
            super.add(e11);
            b<E> bVar = this.f84375f;
            bVar.f84374d = this.f84366a.modCount;
            bVar.f84373c++;
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return nextIndex() < this.f84375f.f84373c;
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public boolean hasPrevious() {
            return previousIndex() >= 0;
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public int nextIndex() {
            return super.nextIndex() - this.f84375f.f84372b;
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator, java.util.Iterator
        public void remove() {
            super.remove();
            this.f84375f.f84374d = this.f84366a.modCount;
            r0.f84373c--;
        }
    }

    protected a() {
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e11) {
        addLast(e11);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return addAll(this.size, collection);
    }

    public boolean addFirst(E e11) {
        addNodeAfter(this.header, e11);
        return true;
    }

    public boolean addLast(E e11) {
        addNodeBefore(this.header, e11);
        return true;
    }

    protected void addNode(d<E> dVar, d<E> dVar2) {
        dVar.f84377b = dVar2;
        dVar.f84376a = dVar2.f84376a;
        dVar2.f84376a.f84377b = dVar;
        dVar2.f84376a = dVar;
        this.size++;
        this.modCount++;
    }

    protected void addNodeAfter(d<E> dVar, E e11) {
        addNode(createNode(e11), dVar.f84377b);
    }

    protected void addNodeBefore(d<E> dVar, E e11) {
        addNode(createNode(e11), dVar);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        removeAllNodes();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    protected d<E> createHeaderNode() {
        return new d<>();
    }

    protected d<E> createNode(E e11) {
        return new d<>(e11);
    }

    protected Iterator<E> createSubListIterator(b<E> bVar) {
        return createSubListListIterator(bVar, 0);
    }

    protected ListIterator<E> createSubListListIterator(b<E> bVar, int i11) {
        return new c(bVar, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void doReadObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        init();
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            add(objectInputStream.readObject());
        }
    }

    protected void doWriteObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        if (list.size() != size()) {
            return false;
        }
        ListIterator<E> listIterator = listIterator();
        ListIterator<E> listIterator2 = list.listIterator();
        while (listIterator.hasNext() && listIterator2.hasNext()) {
            E next = listIterator.next();
            E next2 = listIterator2.next();
            if (next == null) {
                if (next2 != null) {
                    return false;
                }
            } else if (!next.equals(next2)) {
                return false;
            }
        }
        return (listIterator.hasNext() || listIterator2.hasNext()) ? false : true;
    }

    @Override // java.util.List
    public E get(int i11) {
        return getNode(i11, false).a();
    }

    public E getFirst() {
        d<E> dVar = this.header;
        d<E> dVar2 = dVar.f84377b;
        if (dVar2 != dVar) {
            return dVar2.a();
        }
        throw new NoSuchElementException();
    }

    public E getLast() {
        d<E> dVar = this.header;
        d<E> dVar2 = dVar.f84376a;
        if (dVar2 != dVar) {
            return dVar2.a();
        }
        throw new NoSuchElementException();
    }

    protected d<E> getNode(int i11, boolean z11) throws IndexOutOfBoundsException {
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("Couldn't get the node: index (" + i11 + ") less than zero.");
        }
        if (!z11 && i11 == this.size) {
            throw new IndexOutOfBoundsException("Couldn't get the node: index (" + i11 + ") is the size of the list.");
        }
        int i12 = this.size;
        if (i11 > i12) {
            throw new IndexOutOfBoundsException("Couldn't get the node: index (" + i11 + ") greater than the size of the list (" + this.size + ").");
        }
        if (i11 >= i12 / 2) {
            d<E> dVar = this.header;
            while (i12 > i11) {
                dVar = dVar.f84376a;
                i12--;
            }
            return dVar;
        }
        d<E> dVar2 = this.header.f84377b;
        for (int i13 = 0; i13 < i11; i13++) {
            dVar2 = dVar2.f84377b;
        }
        return dVar2;
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        Iterator<E> it = iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            E next = it.next();
            iHashCode = (iHashCode * 31) + (next == null ? 0 : next.hashCode());
        }
        return iHashCode;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int i11 = 0;
        for (d<E> dVar = this.header.f84377b; dVar != this.header; dVar = dVar.f84377b) {
            if (isEqualValue(dVar.a(), obj)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    protected void init() {
        this.header = createHeaderNode();
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    protected boolean isEqualValue(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        int i11 = this.size - 1;
        d<E> dVar = this.header;
        while (true) {
            dVar = dVar.f84376a;
            if (dVar == this.header) {
                return -1;
            }
            if (isEqualValue(dVar.a(), obj)) {
                return i11;
            }
            i11--;
        }
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C0643a(this, 0);
    }

    @Override // java.util.List
    public E remove(int i11) {
        d<E> node = getNode(i11, false);
        E eA = node.a();
        removeNode(node);
        return eA;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        Iterator<E> it = iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    protected void removeAllNodes() {
        d<E> dVar = this.header;
        dVar.f84377b = dVar;
        dVar.f84376a = dVar;
        this.size = 0;
        this.modCount++;
    }

    public E removeFirst() {
        d<E> dVar = this.header;
        d<E> dVar2 = dVar.f84377b;
        if (dVar2 == dVar) {
            throw new NoSuchElementException();
        }
        E eA = dVar2.a();
        removeNode(dVar2);
        return eA;
    }

    public E removeLast() {
        d<E> dVar = this.header;
        d<E> dVar2 = dVar.f84376a;
        if (dVar2 == dVar) {
            throw new NoSuchElementException();
        }
        E eA = dVar2.a();
        removeNode(dVar2);
        return eA;
    }

    protected void removeNode(d<E> dVar) {
        d<E> dVar2 = dVar.f84376a;
        dVar2.f84377b = dVar.f84377b;
        dVar.f84377b.f84376a = dVar2;
        this.size--;
        this.modCount++;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        Iterator<E> it = iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    @Override // java.util.List
    public E set(int i11, E e11) {
        d<E> node = getNode(i11, false);
        E eA = node.a();
        updateNode(node, e11);
        return eA;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.size;
    }

    @Override // java.util.List
    public List<E> subList(int i11, int i12) {
        return new b(this, i11, i12);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[this.size]);
    }

    public String toString() {
        if (size() == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(size() * 16);
        sb2.append('[');
        Iterator<E> it = iterator();
        boolean zHasNext = it.hasNext();
        while (zHasNext) {
            Object next = it.next();
            if (next == this) {
                next = "(this Collection)";
            }
            sb2.append(next);
            zHasNext = it.hasNext();
            if (zHasNext) {
                sb2.append(", ");
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    protected void updateNode(d<E> dVar, E e11) {
        dVar.b(e11);
    }

    protected a(Collection<? extends E> collection) {
        init();
        addAll(collection);
    }

    @Override // java.util.List
    public void add(int i11, E e11) {
        addNodeBefore(getNode(i11, true), e11);
    }

    @Override // java.util.List
    public boolean addAll(int i11, Collection<? extends E> collection) {
        d<E> node = getNode(i11, true);
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            addNodeBefore(node, it.next());
        }
        return true;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i11) {
        return new C0643a(this, i11);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.size));
        }
        d<E> dVar = this.header.f84377b;
        int i11 = 0;
        while (dVar != this.header) {
            tArr[i11] = dVar.a();
            dVar = dVar.f84377b;
            i11++;
        }
        int length = tArr.length;
        int i12 = this.size;
        if (length > i12) {
            tArr[i12] = null;
        }
        return tArr;
    }

    /* JADX INFO: compiled from: AbstractLinkedList.java */
    protected static class d<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected d<E> f84376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected d<E> f84377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected E f84378c;

        protected d() {
            this.f84376a = this;
            this.f84377b = this;
        }

        protected E a() {
            return this.f84378c;
        }

        protected void b(E e11) {
            this.f84378c = e11;
        }

        protected d(E e11) {
            this.f84378c = e11;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        d<E> dVar = this.header;
        do {
            dVar = dVar.f84377b;
            if (dVar == this.header) {
                return false;
            }
        } while (!isEqualValue(dVar.a(), obj));
        removeNode(dVar);
        return true;
    }
}
