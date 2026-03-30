package com.google.common.collect;

import com.google.common.collect.a1;
import com.google.common.collect.j0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: AbstractSortedMultiset.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class h<E> extends d<E> implements z0<E> {
    final Comparator<? super E> comparator;
    private transient z0<E> descendingMultiset;

    /* JADX INFO: compiled from: AbstractSortedMultiset.java */
    class a extends p<E> {
        a() {
        }

        @Override // com.google.common.collect.p
        Iterator<j0.a<E>> g() {
            return h.this.descendingEntryIterator();
        }

        @Override // com.google.common.collect.p
        z0<E> h() {
            return h.this;
        }

        @Override // com.google.common.collect.r, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return h.this.descendingIterator();
        }
    }

    h() {
        this(Ordering.natural());
    }

    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    z0<E> createDescendingMultiset() {
        return new a();
    }

    abstract Iterator<j0.a<E>> descendingEntryIterator();

    Iterator<E> descendingIterator() {
        return Multisets.i(descendingMultiset());
    }

    public z0<E> descendingMultiset() {
        z0<E> z0Var = this.descendingMultiset;
        if (z0Var != null) {
            return z0Var;
        }
        z0<E> z0VarCreateDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = z0VarCreateDescendingMultiset;
        return z0VarCreateDescendingMultiset;
    }

    public j0.a<E> firstEntry() {
        Iterator<j0.a<E>> itEntryIterator = entryIterator();
        if (itEntryIterator.hasNext()) {
            return itEntryIterator.next();
        }
        return null;
    }

    public j0.a<E> lastEntry() {
        Iterator<j0.a<E>> itDescendingEntryIterator = descendingEntryIterator();
        if (itDescendingEntryIterator.hasNext()) {
            return itDescendingEntryIterator.next();
        }
        return null;
    }

    public j0.a<E> pollFirstEntry() {
        Iterator<j0.a<E>> itEntryIterator = entryIterator();
        if (!itEntryIterator.hasNext()) {
            return null;
        }
        j0.a<E> next = itEntryIterator.next();
        j0.a<E> aVarG = Multisets.g(next.getElement(), next.getCount());
        itEntryIterator.remove();
        return aVarG;
    }

    public j0.a<E> pollLastEntry() {
        Iterator<j0.a<E>> itDescendingEntryIterator = descendingEntryIterator();
        if (!itDescendingEntryIterator.hasNext()) {
            return null;
        }
        j0.a<E> next = itDescendingEntryIterator.next();
        j0.a<E> aVarG = Multisets.g(next.getElement(), next.getCount());
        itDescendingEntryIterator.remove();
        return aVarG;
    }

    public z0<E> subMultiset(E fromElement, BoundType fromBoundType, E toElement, BoundType toBoundType) {
        com.google.common.base.l.r(fromBoundType);
        com.google.common.base.l.r(toBoundType);
        return tailMultiset(fromElement, fromBoundType).headMultiset(toElement, toBoundType);
    }

    h(Comparator<? super E> comparator) {
        this.comparator = (Comparator) com.google.common.base.l.r(comparator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    public NavigableSet<E> createElementSet() {
        return new a1.b(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.j0
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
