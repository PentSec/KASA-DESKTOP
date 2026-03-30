package org.apache.commons.collections4.comparators;

import java.io.Serializable;
import java.util.Comparator;
import zg0.f;

/* JADX INFO: loaded from: classes8.dex */
public class ReverseComparator<E> implements Comparator<E>, Serializable {
    private static final long serialVersionUID = 2858887242028539265L;
    private final Comparator<? super E> comparator;

    public ReverseComparator() {
        this(null);
    }

    @Override // java.util.Comparator
    public int compare(E e11, E e12) {
        return this.comparator.compare(e12, e11);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            return this.comparator.equals(((ReverseComparator) obj).comparator);
        }
        return false;
    }

    public int hashCode() {
        return this.comparator.hashCode() ^ 175311160;
    }

    public ReverseComparator(Comparator<? super E> comparator) {
        this.comparator = comparator == null ? f.f93845a : comparator;
    }
}
