package com.google.common.collect;

import com.google.common.collect.j0;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: SortedMultiset.java */
/* JADX INFO: loaded from: classes2.dex */
public interface z0<E> extends j0, x0<E> {
    Comparator<? super E> comparator();

    z0<E> descendingMultiset();

    @Override // com.google.common.collect.j0
    NavigableSet<E> elementSet();

    @Override // com.google.common.collect.j0
    Set<j0.a<E>> entrySet();

    j0.a<E> firstEntry();

    z0<E> headMultiset(E upperBound, BoundType boundType);

    j0.a<E> lastEntry();

    j0.a<E> pollFirstEntry();

    j0.a<E> pollLastEntry();

    z0<E> subMultiset(E lowerBound, BoundType lowerBoundType, E upperBound, BoundType upperBoundType);

    z0<E> tailMultiset(E lowerBound, BoundType boundType);
}
