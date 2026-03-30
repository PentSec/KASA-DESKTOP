package org.apache.commons.collections4.functors;

import java.io.Serializable;
import org.apache.commons.collections4.FunctorException;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class NullIsExceptionPredicate<T> implements x, Serializable {
    private static final long serialVersionUID = 3243449850504576071L;
    private final x<? super T> iPredicate;

    public NullIsExceptionPredicate(x<? super T> xVar) {
        this.iPredicate = xVar;
    }

    public static <T> x<T> nullIsExceptionPredicate(x<? super T> xVar) {
        if (xVar != null) {
            return new NullIsExceptionPredicate(xVar);
        }
        throw new NullPointerException("Predicate must not be null");
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        if (t11 != null) {
            return this.iPredicate.evaluate(t11);
        }
        throw new FunctorException("Input Object must not be null");
    }

    public x<? super T>[] getPredicates() {
        return new x[]{this.iPredicate};
    }
}
