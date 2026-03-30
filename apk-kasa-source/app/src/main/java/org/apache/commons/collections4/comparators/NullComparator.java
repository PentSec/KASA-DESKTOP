package org.apache.commons.collections4.comparators;

import java.io.Serializable;
import java.util.Comparator;
import zg0.f;

/* JADX INFO: loaded from: classes8.dex */
public class NullComparator<E> implements Comparator<E>, Serializable {
    private static final long serialVersionUID = -5820772575483504339L;
    private final Comparator<? super E> nonNullComparator;
    private final boolean nullsAreHigh;

    public NullComparator() {
        this(f.f93845a, true);
    }

    @Override // java.util.Comparator
    public int compare(E e11, E e12) {
        if (e11 == e12) {
            return 0;
        }
        return e11 == null ? this.nullsAreHigh ? 1 : -1 : e12 == null ? this.nullsAreHigh ? -1 : 1 : this.nonNullComparator.compare(e11, e12);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!obj.getClass().equals(getClass())) {
            return false;
        }
        NullComparator nullComparator = (NullComparator) obj;
        return this.nullsAreHigh == nullComparator.nullsAreHigh && this.nonNullComparator.equals(nullComparator.nonNullComparator);
    }

    public int hashCode() {
        return (this.nullsAreHigh ? -1 : 1) * this.nonNullComparator.hashCode();
    }

    public NullComparator(Comparator<? super E> comparator) {
        this(comparator, true);
    }

    public NullComparator(boolean z11) {
        this(f.f93845a, z11);
    }

    public NullComparator(Comparator<? super E> comparator, boolean z11) {
        this.nonNullComparator = comparator;
        this.nullsAreHigh = z11;
        if (comparator == null) {
            throw new NullPointerException("null nonNullComparator");
        }
    }
}
