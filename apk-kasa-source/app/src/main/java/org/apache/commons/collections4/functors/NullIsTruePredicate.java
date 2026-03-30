package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class NullIsTruePredicate<T> implements x, Serializable {
    private static final long serialVersionUID = -7625133768987126273L;
    private final x<? super T> iPredicate;

    public NullIsTruePredicate(x<? super T> xVar) {
        this.iPredicate = xVar;
    }

    public static <T> x<T> nullIsTruePredicate(x<? super T> xVar) {
        if (xVar != null) {
            return new NullIsTruePredicate(xVar);
        }
        throw new NullPointerException("Predicate must not be null");
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        if (t11 == null) {
            return true;
        }
        return this.iPredicate.evaluate(t11);
    }

    public x<? super T>[] getPredicates() {
        return new x[]{this.iPredicate};
    }
}
