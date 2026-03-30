package org.apache.commons.collections4.comparators;

import java.io.Serializable;
import java.util.Comparator;
import zg0.d0;
import zg0.f;

/* JADX INFO: loaded from: classes8.dex */
public class TransformingComparator<I, O> implements Comparator<I>, Serializable {
    private static final long serialVersionUID = 3456940356043606220L;
    private final Comparator<O> decorated;
    private final d0<? super I, ? extends O> transformer;

    public TransformingComparator(d0<? super I, ? extends O> d0Var) {
        this(d0Var, f.f93845a);
    }

    @Override // java.util.Comparator
    public int compare(I i11, I i12) {
        return this.decorated.compare(this.transformer.transform(i11), this.transformer.transform(i12));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        TransformingComparator transformingComparator = (TransformingComparator) obj;
        Comparator<O> comparator = this.decorated;
        if (comparator != null ? comparator.equals(transformingComparator.decorated) : transformingComparator.decorated == null) {
            d0<? super I, ? extends O> d0Var = this.transformer;
            d0<? super I, ? extends O> d0Var2 = transformingComparator.transformer;
            if (d0Var == null) {
                if (d0Var2 == null) {
                    return true;
                }
            } else if (d0Var.equals(d0Var2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Comparator<O> comparator = this.decorated;
        int iHashCode = (629 + (comparator == null ? 0 : comparator.hashCode())) * 37;
        d0<? super I, ? extends O> d0Var = this.transformer;
        return iHashCode + (d0Var != null ? d0Var.hashCode() : 0);
    }

    public TransformingComparator(d0<? super I, ? extends O> d0Var, Comparator<O> comparator) {
        this.decorated = comparator;
        this.transformer = d0Var;
    }
}
