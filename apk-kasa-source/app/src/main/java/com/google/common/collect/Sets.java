package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public final class Sets {

    /* JADX INFO: Add missing generic type declarations: [E] */
    class a<E> extends c<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f7694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f7695b;

        /* JADX INFO: renamed from: com.google.common.collect.Sets$a$a, reason: collision with other inner class name */
        class C0153a extends AbstractIterator<E> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator<E> f7696c;

            C0153a() {
                this.f7696c = a.this.f7694a.iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            protected E a() {
                while (this.f7696c.hasNext()) {
                    E next = this.f7696c.next();
                    if (a.this.f7695b.contains(next)) {
                        return next;
                    }
                }
                return b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(final Set val$set1, final Set val$set2) {
            super(null);
            this.f7694a = val$set1;
            this.f7695b = val$set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g1<E> iterator() {
            return new C0153a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            return this.f7694a.contains(object) && this.f7695b.contains(object);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.f7694a.containsAll(collection) && this.f7695b.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f7695b, this.f7694a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.f7694a.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                if (this.f7695b.contains(it.next())) {
                    i11++;
                }
            }
            return i11;
        }
    }

    static abstract class b<E> extends AbstractSet<E> {
        b() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c11) {
            return Sets.h(this, c11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c11) {
            return super.retainAll((Collection) com.google.common.base.l.r(c11));
        }
    }

    public static abstract class c<E> extends AbstractSet<E> {
        /* synthetic */ c(w0 w0Var) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e11) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> newElements) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object object) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> oldElements) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> elementsToKeep) {
            throw new UnsupportedOperationException();
        }

        private c() {
        }
    }

    static boolean a(Set<?> s11, Object object) {
        if (s11 == object) {
            return true;
        }
        if (object instanceof Set) {
            Set set = (Set) object;
            try {
                if (s11.size() == set.size()) {
                    if (s11.containsAll(set)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    static int b(Set<?> s11) {
        Iterator<?> it = s11.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i11 = ~(~(i11 + (next != null ? next.hashCode() : 0)));
        }
        return i11;
    }

    public static <E> c<E> c(final Set<E> set1, final Set<?> set2) {
        com.google.common.base.l.s(set1, "set1");
        com.google.common.base.l.s(set2, "set2");
        return new a(set1, set2);
    }

    public static <E> HashSet<E> d() {
        return new HashSet<>();
    }

    public static <E> HashSet<E> e(int expectedSize) {
        return new HashSet<>(Maps.d(expectedSize));
    }

    public static <E> Set<E> f() {
        return Collections.newSetFromMap(Maps.q());
    }

    public static <E> LinkedHashSet<E> g() {
        return new LinkedHashSet<>();
    }

    static boolean h(Set<?> set, Collection<?> collection) {
        com.google.common.base.l.r(collection);
        if (collection instanceof j0) {
            collection = ((j0) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? i(set, collection.iterator()) : Iterators.s(set.iterator(), collection);
    }

    static boolean i(Set<?> set, Iterator<?> iterator) {
        boolean zRemove = false;
        while (iterator.hasNext()) {
            zRemove |= set.remove(iterator.next());
        }
        return zRemove;
    }

    public static <E> NavigableSet<E> j(NavigableSet<E> set) {
        return ((set instanceof ImmutableCollection) || (set instanceof UnmodifiableNavigableSet)) ? set : new UnmodifiableNavigableSet(set);
    }

    static final class UnmodifiableNavigableSet<E> extends b0<E> implements NavigableSet<E>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient UnmodifiableNavigableSet<E> f7693a;
        private final NavigableSet<E> delegate;
        private final SortedSet<E> unmodifiableDelegate;

        UnmodifiableNavigableSet(NavigableSet<E> delegate) {
            this.delegate = (NavigableSet) com.google.common.base.l.r(delegate);
            this.unmodifiableDelegate = Collections.unmodifiableSortedSet(delegate);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e11) {
            return this.delegate.ceiling(e11);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return Iterators.y(this.delegate.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            UnmodifiableNavigableSet<E> unmodifiableNavigableSet = this.f7693a;
            if (unmodifiableNavigableSet != null) {
                return unmodifiableNavigableSet;
            }
            UnmodifiableNavigableSet<E> unmodifiableNavigableSet2 = new UnmodifiableNavigableSet<>(this.delegate.descendingSet());
            this.f7693a = unmodifiableNavigableSet2;
            unmodifiableNavigableSet2.f7693a = this;
            return unmodifiableNavigableSet2;
        }

        @Override // java.util.NavigableSet
        public E floor(E e11) {
            return this.delegate.floor(e11);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E toElement, boolean inclusive) {
            return Sets.j(this.delegate.headSet(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public E higher(E e11) {
            return this.delegate.higher(e11);
        }

        @Override // java.util.NavigableSet
        public E lower(E e11) {
            return this.delegate.lower(e11);
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
            return Sets.j(this.delegate.subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E fromElement, boolean inclusive) {
            return Sets.j(this.delegate.tailSet(fromElement, inclusive));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.b0, com.google.common.collect.z, com.google.common.collect.r, com.google.common.collect.x
        public SortedSet<E> delegate() {
            return this.unmodifiableDelegate;
        }
    }
}
