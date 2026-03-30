package com.google.common.collect;

import java.lang.Comparable;
import java.util.Set;

/* JADX INFO: compiled from: RangeSet.java */
/* JADX INFO: loaded from: classes2.dex */
public interface s0<C extends Comparable> {
    Set<Range<C>> asRanges();

    s0<C> complement();

    boolean encloses(Range<C> otherRange);

    boolean isEmpty();

    void removeAll(s0<C> other);

    s0<C> subRangeSet(Range<C> view);
}
