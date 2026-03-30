package com.google.common.collect;

import java.lang.Comparable;
import java.util.Iterator;

/* JADX INFO: compiled from: AbstractRangeSet.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class f<C extends Comparable> implements s0<C> {
    f() {
    }

    public void add(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    public void addAll(s0<C> other) {
        addAll(other.asRanges());
    }

    public void clear() {
        remove(Range.all());
    }

    public boolean contains(C value) {
        return rangeContaining(value) != null;
    }

    @Override // com.google.common.collect.s0
    public abstract boolean encloses(Range<C> otherRange);

    public boolean enclosesAll(s0<C> other) {
        return enclosesAll(other.asRanges());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s0) {
            return asRanges().equals(((s0) obj).asRanges());
        }
        return false;
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    public boolean intersects(Range<C> otherRange) {
        return !subRangeSet(otherRange).isEmpty();
    }

    @Override // com.google.common.collect.s0
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    public abstract Range<C> rangeContaining(C value);

    public void remove(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.s0
    public void removeAll(s0<C> other) {
        removeAll(other.asRanges());
    }

    public final String toString() {
        return asRanges().toString();
    }

    public void addAll(Iterable<Range<C>> ranges) {
        Iterator<Range<C>> it = ranges.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public boolean enclosesAll(Iterable<Range<C>> ranges) {
        Iterator<Range<C>> it = ranges.iterator();
        while (it.hasNext()) {
            if (!encloses(it.next())) {
                return false;
            }
        }
        return true;
    }

    public void removeAll(Iterable<Range<C>> ranges) {
        Iterator<Range<C>> it = ranges.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }
}
