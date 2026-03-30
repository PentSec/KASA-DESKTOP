package org.apache.commons.collections4.list;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.collections4.list.a;

/* JADX INFO: loaded from: classes8.dex */
public class CursorableLinkedList<E> extends org.apache.commons.collections4.list.a<E> implements Serializable {
    private static final long serialVersionUID = 8836393098519411393L;
    private transient List<WeakReference<a<E>>> cursors;

    protected static class b<E> extends a<E> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected final a.b<E> f84358k;

        protected b(a.b<E> bVar, int i11) {
            super((CursorableLinkedList) bVar.f84371a, i11 + bVar.f84372b);
            this.f84358k = bVar;
        }

        @Override // org.apache.commons.collections4.list.CursorableLinkedList.a, org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public void add(E e11) {
            super.add(e11);
            a.b<E> bVar = this.f84358k;
            bVar.f84374d = this.f84366a.modCount;
            bVar.f84373c++;
        }

        @Override // org.apache.commons.collections4.list.CursorableLinkedList.a, org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return nextIndex() < this.f84358k.f84373c;
        }

        @Override // org.apache.commons.collections4.list.CursorableLinkedList.a, org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public boolean hasPrevious() {
            return previousIndex() >= 0;
        }

        @Override // org.apache.commons.collections4.list.CursorableLinkedList.a, org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public int nextIndex() {
            return super.nextIndex() - this.f84358k.f84372b;
        }

        @Override // org.apache.commons.collections4.list.CursorableLinkedList.a, org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator, java.util.Iterator
        public void remove() {
            super.remove();
            this.f84358k.f84374d = this.f84366a.modCount;
            r0.f84373c--;
        }
    }

    public CursorableLinkedList() {
        init();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        doReadObject(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        doWriteObject(objectOutputStream);
    }

    @Override // org.apache.commons.collections4.list.a
    protected void addNode(a.d<E> dVar, a.d<E> dVar2) {
        super.addNode(dVar, dVar2);
        broadcastNodeInserted(dVar);
    }

    protected void broadcastNodeChanged(a.d<E> dVar) {
        Iterator<WeakReference<a<E>>> it = this.cursors.iterator();
        while (it.hasNext()) {
            a<E> aVar = it.next().get();
            if (aVar == null) {
                it.remove();
            } else {
                aVar.c(dVar);
            }
        }
    }

    protected void broadcastNodeInserted(a.d<E> dVar) {
        Iterator<WeakReference<a<E>>> it = this.cursors.iterator();
        while (it.hasNext()) {
            a<E> aVar = it.next().get();
            if (aVar == null) {
                it.remove();
            } else {
                aVar.d(dVar);
            }
        }
    }

    protected void broadcastNodeRemoved(a.d<E> dVar) {
        Iterator<WeakReference<a<E>>> it = this.cursors.iterator();
        while (it.hasNext()) {
            a<E> aVar = it.next().get();
            if (aVar == null) {
                it.remove();
            } else {
                aVar.e(dVar);
            }
        }
    }

    @Override // org.apache.commons.collections4.list.a
    protected ListIterator<E> createSubListListIterator(a.b<E> bVar, int i11) {
        b bVar2 = new b(bVar, i11);
        registerCursor(bVar2);
        return bVar2;
    }

    public a<E> cursor() {
        return cursor(0);
    }

    @Override // org.apache.commons.collections4.list.a
    protected void init() {
        super.init();
        this.cursors = new ArrayList();
    }

    @Override // org.apache.commons.collections4.list.a, java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return super.listIterator(0);
    }

    @Override // org.apache.commons.collections4.list.a, java.util.List
    public ListIterator<E> listIterator() {
        return cursor(0);
    }

    protected void registerCursor(a<E> aVar) {
        Iterator<WeakReference<a<E>>> it = this.cursors.iterator();
        while (it.hasNext()) {
            if (it.next().get() == null) {
                it.remove();
            }
        }
        this.cursors.add(new WeakReference<>(aVar));
    }

    @Override // org.apache.commons.collections4.list.a
    protected void removeAllNodes() {
        if (size() > 0) {
            Iterator<E> it = iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
        }
    }

    @Override // org.apache.commons.collections4.list.a
    protected void removeNode(a.d<E> dVar) {
        super.removeNode(dVar);
        broadcastNodeRemoved(dVar);
    }

    protected void unregisterCursor(a<E> aVar) {
        Iterator<WeakReference<a<E>>> it = this.cursors.iterator();
        while (it.hasNext()) {
            WeakReference<a<E>> next = it.next();
            a<E> aVar2 = next.get();
            if (aVar2 == null) {
                it.remove();
            } else if (aVar2 == aVar) {
                next.clear();
                it.remove();
                return;
            }
        }
    }

    @Override // org.apache.commons.collections4.list.a
    protected void updateNode(a.d<E> dVar, E e11) {
        super.updateNode(dVar, e11);
        broadcastNodeChanged(dVar);
    }

    public a<E> cursor(int i11) {
        a<E> aVar = new a<>(this, i11);
        registerCursor(aVar);
        return aVar;
    }

    @Override // org.apache.commons.collections4.list.a, java.util.List
    public ListIterator<E> listIterator(int i11) {
        return cursor(i11);
    }

    public CursorableLinkedList(Collection<? extends E> collection) {
        super(collection);
    }

    public static class a<E> extends a.C0643a<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f84355f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f84356g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f84357i;

        protected a(CursorableLinkedList<E> cursorableLinkedList, int i11) {
            super(cursorableLinkedList, i11);
            this.f84356g = true;
            this.f84357i = false;
            this.f84355f = true;
        }

        @Override // org.apache.commons.collections4.list.a.C0643a
        protected void a() {
            if (!this.f84355f) {
                throw new ConcurrentModificationException("Cursor closed");
            }
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public void add(E e11) {
            super.add(e11);
            this.f84367b = this.f84367b.f84377b;
        }

        protected void d(a.d<E> dVar) {
            if (dVar.f84376a == this.f84369d) {
                this.f84367b = dVar;
            } else if (this.f84367b.f84376a == dVar) {
                this.f84367b = dVar;
            } else {
                this.f84356g = false;
            }
        }

        protected void e(a.d<E> dVar) {
            a.d<E> dVar2 = this.f84367b;
            if (dVar == dVar2 && dVar == this.f84369d) {
                this.f84367b = dVar.f84377b;
                this.f84369d = null;
                this.f84357i = true;
            } else if (dVar == dVar2) {
                this.f84367b = dVar.f84377b;
                this.f84357i = false;
            } else if (dVar != this.f84369d) {
                this.f84356g = false;
                this.f84357i = false;
            } else {
                this.f84369d = null;
                this.f84357i = true;
                this.f84368c--;
            }
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ boolean hasNext() {
            return super.hasNext();
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public /* bridge */ /* synthetic */ boolean hasPrevious() {
            return super.hasPrevious();
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return super.next();
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public int nextIndex() {
            if (!this.f84356g) {
                a.d<E> dVar = this.f84367b;
                org.apache.commons.collections4.list.a<E> aVar = this.f84366a;
                a.d<E> dVar2 = aVar.header;
                if (dVar == dVar2) {
                    this.f84368c = aVar.size();
                } else {
                    int i11 = 0;
                    for (a.d<E> dVar3 = dVar2.f84377b; dVar3 != this.f84367b; dVar3 = dVar3.f84377b) {
                        i11++;
                    }
                    this.f84368c = i11;
                }
                this.f84356g = true;
            }
            return this.f84368c;
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public /* bridge */ /* synthetic */ Object previous() {
            return super.previous();
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public /* bridge */ /* synthetic */ int previousIndex() {
            return super.previousIndex();
        }

        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator, java.util.Iterator
        public void remove() {
            if (this.f84369d != null || !this.f84357i) {
                a();
                this.f84366a.removeNode(b());
            }
            this.f84357i = false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.apache.commons.collections4.list.a.C0643a, java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(Object obj) {
            super.set(obj);
        }

        protected void c(a.d<E> dVar) {
        }
    }
}
