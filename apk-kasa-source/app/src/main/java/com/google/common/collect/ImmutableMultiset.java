package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.j0;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements j0<E> {
    private transient ImmutableList<E> asList;
    private transient ImmutableSet<j0.a<E>> entrySet;

    private final class EntrySet extends IndexedImmutableSet<j0.a<E>> {
        private static final long serialVersionUID = 0;

        private EntrySet() {
        }

        private void readObject(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            if (!(o11 instanceof j0.a)) {
                return false;
            }
            j0.a aVar = (j0.a) o11;
            return aVar.getCount() > 0 && ImmutableMultiset.this.count(aVar.getElement()) == aVar.getCount();
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }

        /* synthetic */ EntrySet(ImmutableMultiset immutableMultiset, a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.IndexedImmutableSet
        public j0.a<E> get(int index) {
            return ImmutableMultiset.this.getEntry(index);
        }
    }

    static class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        EntrySetSerializedForm(ImmutableMultiset<E> multiset) {
            this.multiset = multiset;
        }

        Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    class a extends g1<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        E f7482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f7483c;

        a(final ImmutableMultiset this$0, final Iterator val$entryIterator) {
            this.f7483c = val$entryIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7481a > 0 || this.f7483c.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.f7481a <= 0) {
                j0.a aVar = (j0.a) this.f7483c.next();
                this.f7482b = (E) aVar.getElement();
                this.f7481a = aVar.getCount();
            }
            this.f7481a--;
            E e11 = this.f7482b;
            Objects.requireNonNull(e11);
            return e11;
        }
    }

    public static class b<E> extends ImmutableCollection.b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        m0<E> f7484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f7485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f7486c;

        public b() {
            this(4);
        }

        static <T> m0<T> l(Iterable<T> iterable) {
            if (iterable instanceof RegularImmutableMultiset) {
                return ((RegularImmutableMultiset) iterable).contents;
            }
            if (iterable instanceof AbstractMapBasedMultiset) {
                return ((AbstractMapBasedMultiset) iterable).backingMap;
            }
            return null;
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b<E> a(E element) {
            return j(element, 1);
        }

        public b<E> g(E... elements) {
            super.b(elements);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b<E> h(Iterable<? extends E> elements) {
            Objects.requireNonNull(this.f7484a);
            if (elements instanceof j0) {
                j0 j0VarD = Multisets.d(elements);
                m0 m0VarL = l(j0VarD);
                if (m0VarL != null) {
                    m0<E> m0Var = this.f7484a;
                    m0Var.d(Math.max(m0Var.C(), m0VarL.C()));
                    for (int iE = m0VarL.e(); iE >= 0; iE = m0VarL.s(iE)) {
                        j(m0VarL.i(iE), m0VarL.k(iE));
                    }
                } else {
                    Set<j0.a<E>> setEntrySet = j0VarD.entrySet();
                    m0<E> m0Var2 = this.f7484a;
                    m0Var2.d(Math.max(m0Var2.C(), setEntrySet.size()));
                    for (j0.a<E> aVar : j0VarD.entrySet()) {
                        j(aVar.getElement(), aVar.getCount());
                    }
                }
            } else {
                super.c(elements);
            }
            return this;
        }

        public b<E> i(Iterator<? extends E> elements) {
            super.d(elements);
            return this;
        }

        public b<E> j(E element, int occurrences) {
            Objects.requireNonNull(this.f7484a);
            if (occurrences == 0) {
                return this;
            }
            if (this.f7485b) {
                this.f7484a = new m0<>(this.f7484a);
                this.f7486c = false;
            }
            this.f7485b = false;
            com.google.common.base.l.r(element);
            m0<E> m0Var = this.f7484a;
            m0Var.u(element, occurrences + m0Var.f(element));
            return this;
        }

        public ImmutableMultiset<E> k() {
            Objects.requireNonNull(this.f7484a);
            if (this.f7484a.C() == 0) {
                return ImmutableMultiset.of();
            }
            if (this.f7486c) {
                this.f7484a = new m0<>(this.f7484a);
                this.f7486c = false;
            }
            this.f7485b = true;
            return new RegularImmutableMultiset(this.f7484a);
        }

        b(int estimatedDistinct) {
            this.f7485b = false;
            this.f7486c = false;
            this.f7484a = m0.c(estimatedDistinct);
        }

        b(boolean forSubtype) {
            this.f7485b = false;
            this.f7486c = false;
            this.f7484a = null;
        }
    }

    ImmutableMultiset() {
    }

    public static <E> b<E> builder() {
        return new b<>();
    }

    private static <E> ImmutableMultiset<E> copyFromElements(E... elements) {
        return new b().g(elements).k();
    }

    static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends j0.a<? extends E>> entries) {
        b bVar = new b(entries.size());
        for (j0.a<? extends E> aVar : entries) {
            bVar.j(aVar.getElement(), aVar.getCount());
        }
        return bVar.k();
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] elements) {
        return copyFromElements(elements);
    }

    private ImmutableSet<j0.a<E>> createEntrySet() {
        return isEmpty() ? ImmutableSet.of() : new EntrySet(this, null);
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.j0
    @Deprecated
    public final int add(E element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.asList = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        return count(object) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int copyIntoArray(Object[] dst, int offset) {
        g1<j0.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            j0.a<E> next = it.next();
            Arrays.fill(dst, offset, next.getCount() + offset, next.getElement());
            offset += next.getCount();
        }
        return offset;
    }

    public abstract /* synthetic */ int count(Object element);

    @Override // com.google.common.collect.j0
    public abstract ImmutableSet<E> elementSet();

    @Override // java.util.Collection, com.google.common.collect.j0
    public boolean equals(Object object) {
        return Multisets.f(this, object);
    }

    abstract j0.a<E> getEntry(int index);

    @Override // java.util.Collection, com.google.common.collect.j0
    public int hashCode() {
        return Sets.b(entrySet());
    }

    @Override // com.google.common.collect.j0
    @Deprecated
    public final int remove(Object element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.j0
    @Deprecated
    public final int setCount(E element, int count) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    abstract Object writeReplace();

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> elements) {
        if (elements instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) elements;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        b bVar = new b(Multisets.h(elements));
        bVar.h(elements);
        return bVar.k();
    }

    public static <E> ImmutableMultiset<E> of(E element) {
        return copyFromElements(element);
    }

    @Override // com.google.common.collect.j0
    public ImmutableSet<j0.a<E>> entrySet() {
        ImmutableSet<j0.a<E>> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<j0.a<E>> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public g1<E> iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.j0
    @Deprecated
    public final boolean setCount(E element, int oldCount, int newCount) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableMultiset<E> of(E e12, E e22) {
        return copyFromElements(e12, e22);
    }

    public static <E> ImmutableMultiset<E> of(E e12, E e22, E e32) {
        return copyFromElements(e12, e22, e32);
    }

    public static <E> ImmutableMultiset<E> of(E e12, E e22, E e32, E e42) {
        return copyFromElements(e12, e22, e32, e42);
    }

    public static <E> ImmutableMultiset<E> of(E e12, E e22, E e32, E e42, E e52) {
        return copyFromElements(e12, e22, e32, e42, e52);
    }

    public static <E> ImmutableMultiset<E> of(E e12, E e22, E e32, E e42, E e52, E e62, E... others) {
        return new b().a(e12).a(e22).a(e32).a(e42).a(e52).a(e62).g(others).k();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> elements) {
        return new b().i(elements).k();
    }
}
