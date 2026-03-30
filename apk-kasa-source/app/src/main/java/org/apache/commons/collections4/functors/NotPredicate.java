package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class NotPredicate<T> implements x, Serializable {
    private static final long serialVersionUID = -2654603322338049674L;
    private final x<? super T> iPredicate;

    public NotPredicate(x<? super T> xVar) {
        this.iPredicate = xVar;
    }

    public static <T> x<T> notPredicate(x<? super T> xVar) {
        if (xVar != null) {
            return new NotPredicate(xVar);
        }
        throw new NullPointerException("Predicate must not be null");
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        return !this.iPredicate.evaluate(t11);
    }

    public x<? super T>[] getPredicates() {
        return new x[]{this.iPredicate};
    }
}
