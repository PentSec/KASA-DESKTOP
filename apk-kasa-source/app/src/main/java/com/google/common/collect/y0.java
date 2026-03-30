package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: SortedIterables.java */
/* JADX INFO: loaded from: classes2.dex */
final class y0 {
    public static <E> Comparator<? super E> a(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? Ordering.natural() : comparator;
    }

    public static boolean b(Comparator<?> comparator, Iterable<?> elements) {
        Comparator comparator2;
        com.google.common.base.l.r(comparator);
        com.google.common.base.l.r(elements);
        if (elements instanceof SortedSet) {
            comparator2 = a((SortedSet) elements);
        } else {
            if (!(elements instanceof x0)) {
                return false;
            }
            comparator2 = ((x0) elements).comparator();
        }
        return comparator.equals(comparator2);
    }
}
