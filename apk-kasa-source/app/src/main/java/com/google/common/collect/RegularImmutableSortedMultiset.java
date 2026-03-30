package com.google.common.collect;

import com.google.common.collect.j0;
import com.google.common.primitives.Ints;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient long[] f7690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f7691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f7692c;
    final transient RegularImmutableSortedSet<E> elementSet;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f7689d = {0};
    static final ImmutableSortedMultiset<Comparable> NATURAL_EMPTY_MULTISET = new RegularImmutableSortedMultiset(Ordering.natural());

    RegularImmutableSortedMultiset(Comparator<? super E> comparator) {
        this.elementSet = ImmutableSortedSet.emptySet(comparator);
        this.f7690a = f7689d;
        this.f7691b = 0;
        this.f7692c = 0;
    }

    private int a(int index) {
        long[] jArr = this.f7690a;
        int i11 = this.f7691b;
        return (int) (jArr[(i11 + index) + 1] - jArr[i11 + index]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableSortedMultisetFauxverideShim, com.google.common.collect.ImmutableMultiset, com.google.common.collect.j0
    public int count(Object element) {
        int iIndexOf = this.elementSet.indexOf(element);
        if (iIndexOf >= 0) {
            return a(iIndexOf);
        }
        return 0;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.z0
    public j0.a<E> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return getEntry(0);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    j0.a<E> getEntry(int index) {
        return Multisets.g(this.elementSet.asList().get(index), a(index));
    }

    ImmutableSortedMultiset<E> getSubMultiset(int from, int to2) {
        com.google.common.base.l.v(from, to2, this.f7692c);
        return from == to2 ? ImmutableSortedMultiset.emptyMultiset(comparator()) : (from == 0 && to2 == this.f7692c) ? this : new RegularImmutableSortedMultiset(this.elementSet.getSubSet(from, to2), this.f7690a, this.f7691b + from, to2 - from);
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return this.f7691b > 0 || this.f7692c < this.f7690a.length - 1;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.z0
    public j0.a<E> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return getEntry(this.f7692c - 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public int size() {
        long[] jArr = this.f7690a;
        int i11 = this.f7691b;
        return Ints.k(jArr[this.f7692c + i11] - jArr[i11]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.z0
    public ImmutableSortedMultiset<E> headMultiset(E upperBound, BoundType boundType) {
        return getSubMultiset(0, this.elementSet.headIndex(upperBound, com.google.common.base.l.r(boundType) == BoundType.CLOSED));
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.z0
    public ImmutableSortedMultiset<E> tailMultiset(E lowerBound, BoundType boundType) {
        return getSubMultiset(this.elementSet.tailIndex(lowerBound, com.google.common.base.l.r(boundType) == BoundType.CLOSED), this.f7692c);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.j0
    public ImmutableSortedSet<E> elementSet() {
        return this.elementSet;
    }

    RegularImmutableSortedMultiset(RegularImmutableSortedSet<E> elementSet, long[] cumulativeCounts, int offset, int length) {
        this.elementSet = elementSet;
        this.f7690a = cumulativeCounts;
        this.f7691b = offset;
        this.f7692c = length;
    }
}
