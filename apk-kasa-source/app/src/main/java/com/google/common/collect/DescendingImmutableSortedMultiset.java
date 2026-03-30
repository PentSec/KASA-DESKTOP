package com.google.common.collect;

import com.google.common.collect.j0;

/* JADX INFO: loaded from: classes2.dex */
final class DescendingImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient ImmutableSortedMultiset<E> f7419a;

    DescendingImmutableSortedMultiset(ImmutableSortedMultiset<E> forward) {
        this.f7419a = forward;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableSortedMultisetFauxverideShim, com.google.common.collect.ImmutableMultiset, com.google.common.collect.j0
    public int count(Object element) {
        return this.f7419a.count(element);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.z0
    public j0.a<E> firstEntry() {
        return this.f7419a.lastEntry();
    }

    @Override // com.google.common.collect.ImmutableMultiset
    j0.a<E> getEntry(int index) {
        return this.f7419a.entrySet().asList().reverse().get(index);
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return this.f7419a.isPartialView();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.z0
    public j0.a<E> lastEntry() {
        return this.f7419a.firstEntry();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.j0
    public int size() {
        return this.f7419a.size();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.z0
    public ImmutableSortedMultiset<E> descendingMultiset() {
        return this.f7419a;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.z0
    public ImmutableSortedMultiset<E> headMultiset(E upperBound, BoundType boundType) {
        return this.f7419a.tailMultiset((Object) upperBound, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.z0
    public ImmutableSortedMultiset<E> tailMultiset(E lowerBound, BoundType boundType) {
        return this.f7419a.headMultiset((Object) lowerBound, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.j0
    public ImmutableSortedSet<E> elementSet() {
        return this.f7419a.elementSet().descendingSet();
    }
}
