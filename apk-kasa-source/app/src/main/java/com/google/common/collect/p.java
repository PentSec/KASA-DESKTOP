package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.a1;
import com.google.common.collect.j0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: DescendingMultiset.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class p<E> extends w<E> implements z0<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Comparator<? super E> f7835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient NavigableSet<E> f7836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Set<j0.a<E>> f7837c;

    /* JADX INFO: compiled from: DescendingMultiset.java */
    class a extends Multisets.d<E> {
        a() {
        }

        @Override // com.google.common.collect.Multisets.d
        j0<E> a() {
            return p.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<j0.a<E>> iterator() {
            return p.this.g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return p.this.h().entrySet().size();
        }
    }

    p() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.r, com.google.common.collect.x
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public j0<E> delegate() {
        return h();
    }

    Set<j0.a<E>> b() {
        return new a();
    }

    @Override // com.google.common.collect.z0, com.google.common.collect.x0
    public Comparator<? super E> comparator() {
        Comparator<? super E> comparator = this.f7835a;
        if (comparator != null) {
            return comparator;
        }
        Ordering orderingReverse = Ordering.from(h().comparator()).reverse();
        this.f7835a = orderingReverse;
        return orderingReverse;
    }

    @Override // com.google.common.collect.z0
    public z0<E> descendingMultiset() {
        return h();
    }

    @Override // com.google.common.collect.w, com.google.common.collect.j0
    public Set<j0.a<E>> entrySet() {
        Set<j0.a<E>> set = this.f7837c;
        if (set != null) {
            return set;
        }
        Set<j0.a<E>> setB = b();
        this.f7837c = setB;
        return setB;
    }

    @Override // com.google.common.collect.z0
    public j0.a<E> firstEntry() {
        return h().lastEntry();
    }

    abstract Iterator<j0.a<E>> g();

    abstract z0<E> h();

    @Override // com.google.common.collect.z0
    public z0<E> headMultiset(E toElement, BoundType boundType) {
        return h().tailMultiset(toElement, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.z0
    public j0.a<E> lastEntry() {
        return h().firstEntry();
    }

    @Override // com.google.common.collect.z0
    public j0.a<E> pollFirstEntry() {
        return h().pollLastEntry();
    }

    @Override // com.google.common.collect.z0
    public j0.a<E> pollLastEntry() {
        return h().pollFirstEntry();
    }

    @Override // com.google.common.collect.z0
    public z0<E> subMultiset(E fromElement, BoundType fromBoundType, E toElement, BoundType toBoundType) {
        return h().subMultiset(toElement, toBoundType, fromElement, fromBoundType).descendingMultiset();
    }

    @Override // com.google.common.collect.z0
    public z0<E> tailMultiset(E fromElement, BoundType boundType) {
        return h().headMultiset(fromElement, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.r, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return standardToArray();
    }

    @Override // com.google.common.collect.x
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.j0
    public NavigableSet<E> elementSet() {
        NavigableSet<E> navigableSet = this.f7836b;
        if (navigableSet != null) {
            return navigableSet;
        }
        a1.b bVar = new a1.b(this);
        this.f7836b = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.r, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) standardToArray(tArr);
    }
}
