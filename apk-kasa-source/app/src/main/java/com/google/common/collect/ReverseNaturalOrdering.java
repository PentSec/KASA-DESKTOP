package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class ReverseNaturalOrdering extends Ordering<Comparable<?>> implements Serializable {
    static final ReverseNaturalOrdering INSTANCE = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    private ReverseNaturalOrdering() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.Ordering
    public <S extends Comparable<?>> Ordering<S> reverse() {
        return Ordering.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Comparable<?> left, Comparable<?> right) {
        com.google.common.base.l.r(left);
        if (left == right) {
            return 0;
        }
        return right.compareTo(left);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E max(E a11, E b11) {
        return (E) NaturalOrdering.INSTANCE.min(a11, b11);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E min(E a11, E b11) {
        return (E) NaturalOrdering.INSTANCE.max(a11, b11);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E max(E a11, E b11, E c11, E... rest) {
        return (E) NaturalOrdering.INSTANCE.min(a11, b11, c11, rest);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E min(E a11, E b11, E c11, E... rest) {
        return (E) NaturalOrdering.INSTANCE.max(a11, b11, c11, rest);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E max(Iterator<E> iterator) {
        return (E) NaturalOrdering.INSTANCE.min(iterator);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E min(Iterator<E> iterator) {
        return (E) NaturalOrdering.INSTANCE.max(iterator);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.min(iterable);
    }

    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.max(iterable);
    }
}
