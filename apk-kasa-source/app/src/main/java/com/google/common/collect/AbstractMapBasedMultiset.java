package com.google.common.collect;

import com.google.common.collect.j0;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractMapBasedMultiset<E> extends d<E> implements Serializable {
    private static final long serialVersionUID = 0;
    transient m0<E> backingMap;
    transient long size;

    class a extends AbstractMapBasedMultiset<E>.c<E> {
        a() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        E b(int entryIndex) {
            return AbstractMapBasedMultiset.this.backingMap.i(entryIndex);
        }
    }

    class b extends AbstractMapBasedMultiset<E>.c<j0.a<E>> {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public j0.a<E> b(int entryIndex) {
            return AbstractMapBasedMultiset.this.backingMap.g(entryIndex);
        }
    }

    abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7352b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7353c;

        c() {
            this.f7351a = AbstractMapBasedMultiset.this.backingMap.e();
            this.f7353c = AbstractMapBasedMultiset.this.backingMap.f7820d;
        }

        private void a() {
            if (AbstractMapBasedMultiset.this.backingMap.f7820d != this.f7353c) {
                throw new ConcurrentModificationException();
            }
        }

        abstract T b(int entryIndex);

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f7351a >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tB = b(this.f7351a);
            int i11 = this.f7351a;
            this.f7352b = i11;
            this.f7351a = AbstractMapBasedMultiset.this.backingMap.s(i11);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            l.e(this.f7352b != -1);
            AbstractMapBasedMultiset abstractMapBasedMultiset = AbstractMapBasedMultiset.this;
            abstractMapBasedMultiset.size -= (long) abstractMapBasedMultiset.backingMap.x(this.f7352b);
            this.f7351a = AbstractMapBasedMultiset.this.backingMap.t(this.f7351a, this.f7352b);
            this.f7352b = -1;
            this.f7353c = AbstractMapBasedMultiset.this.backingMap.f7820d;
        }
    }

    AbstractMapBasedMultiset(int distinctElements) {
        this.backingMap = newBackingMap(distinctElements);
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int iH = u0.h(stream);
        this.backingMap = newBackingMap(3);
        u0.g(this, stream, iH);
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        u0.k(this, stream);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public final int add(E element, int occurrences) {
        if (occurrences == 0) {
            return count(element);
        }
        com.google.common.base.l.f(occurrences > 0, "occurrences cannot be negative: %s", occurrences);
        int iM = this.backingMap.m(element);
        if (iM == -1) {
            this.backingMap.u(element, occurrences);
            this.size += (long) occurrences;
            return 0;
        }
        int iK = this.backingMap.k(iM);
        long j11 = occurrences;
        long j12 = ((long) iK) + j11;
        com.google.common.base.l.h(j12 <= 2147483647L, "too many occurrences: %s", j12);
        this.backingMap.B(iM, (int) j12);
        this.size += j11;
        return iK;
    }

    void addTo(j0<? super E> j0Var) {
        com.google.common.base.l.r(j0Var);
        int iE = this.backingMap.e();
        while (iE >= 0) {
            j0Var.add(this.backingMap.i(iE), this.backingMap.k(iE));
            iE = this.backingMap.s(iE);
        }
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.a();
        this.size = 0L;
    }

    @Override // com.google.common.collect.j0
    public final int count(Object element) {
        return this.backingMap.f(element);
    }

    @Override // com.google.common.collect.d
    final int distinctElements() {
        return this.backingMap.C();
    }

    @Override // com.google.common.collect.d
    final Iterator<E> elementIterator() {
        return new a();
    }

    @Override // com.google.common.collect.d
    final Iterator<j0.a<E>> entryIterator() {
        return new b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return Multisets.i(this);
    }

    abstract m0<E> newBackingMap(int distinctElements);

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public final int remove(Object element, int occurrences) {
        if (occurrences == 0) {
            return count(element);
        }
        com.google.common.base.l.f(occurrences > 0, "occurrences cannot be negative: %s", occurrences);
        int iM = this.backingMap.m(element);
        if (iM == -1) {
            return 0;
        }
        int iK = this.backingMap.k(iM);
        if (iK > occurrences) {
            this.backingMap.B(iM, iK - occurrences);
        } else {
            this.backingMap.x(iM);
            occurrences = iK;
        }
        this.size -= (long) occurrences;
        return iK;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public final int setCount(E element, int count) {
        l.b(count, "count");
        m0<E> m0Var = this.backingMap;
        int iV = count == 0 ? m0Var.v(element) : m0Var.u(element, count);
        this.size += (long) (count - iV);
        return iV;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public final int size() {
        return Ints.k(this.size);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public final boolean setCount(E element, int oldCount, int newCount) {
        l.b(oldCount, "oldCount");
        l.b(newCount, "newCount");
        int iM = this.backingMap.m(element);
        if (iM == -1) {
            if (oldCount != 0) {
                return false;
            }
            if (newCount > 0) {
                this.backingMap.u(element, newCount);
                this.size += (long) newCount;
            }
            return true;
        }
        if (this.backingMap.k(iM) != oldCount) {
            return false;
        }
        if (newCount == 0) {
            this.backingMap.x(iM);
            this.size -= (long) oldCount;
        } else {
            this.backingMap.B(iM, newCount);
            this.size += (long) (newCount - oldCount);
        }
        return true;
    }
}
