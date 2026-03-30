package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.j0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: SortedMultisets.java */
/* JADX INFO: loaded from: classes2.dex */
final class a1 {

    /* JADX INFO: compiled from: SortedMultisets.java */
    static class a<E> extends Multisets.c<E> implements SortedSet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z0<E> f7790a;

        a(z0<E> multiset) {
            this.f7790a = multiset;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Multisets.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final z0<E> a() {
            return this.f7790a;
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return a().comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) a1.d(a().firstEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(E toElement) {
            return a().headMultiset(toElement, BoundType.OPEN).elementSet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Multisets.e(a().entrySet().iterator());
        }

        @Override // java.util.SortedSet
        public E last() {
            return (E) a1.d(a().lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(E fromElement, E toElement) {
            return a().subMultiset(fromElement, BoundType.CLOSED, toElement, BoundType.OPEN).elementSet();
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(E fromElement) {
            return a().tailMultiset(fromElement, BoundType.CLOSED).elementSet();
        }
    }

    /* JADX INFO: compiled from: SortedMultisets.java */
    static class b<E> extends a<E> implements NavigableSet<E> {
        b(z0<E> multiset) {
            super(multiset);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e11) {
            return (E) a1.c(a().tailMultiset(e11, BoundType.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return new b(a().descendingMultiset());
        }

        @Override // java.util.NavigableSet
        public E floor(E e11) {
            return (E) a1.c(a().headMultiset(e11, BoundType.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E toElement, boolean inclusive) {
            return new b(a().headMultiset(toElement, BoundType.forBoolean(inclusive)));
        }

        @Override // java.util.NavigableSet
        public E higher(E e11) {
            return (E) a1.c(a().tailMultiset(e11, BoundType.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        public E lower(E e11) {
            return (E) a1.c(a().headMultiset(e11, BoundType.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            return (E) a1.c(a().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            return (E) a1.c(a().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
            return new b(a().subMultiset(fromElement, BoundType.forBoolean(fromInclusive), toElement, BoundType.forBoolean(toInclusive)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E fromElement, boolean inclusive) {
            return new b(a().tailMultiset(fromElement, BoundType.forBoolean(inclusive)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> E c(j0.a<E> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getElement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> E d(j0.a<E> entry) {
        if (entry != null) {
            return entry.getElement();
        }
        throw new NoSuchElementException();
    }
}
