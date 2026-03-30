package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d0;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class TransformedPredicate<T> implements x, Serializable {
    private static final long serialVersionUID = -5596090919668315834L;
    private final x<? super T> iPredicate;
    private final d0<? super T, ? extends T> iTransformer;

    public TransformedPredicate(d0<? super T, ? extends T> d0Var, x<? super T> xVar) {
        this.iTransformer = d0Var;
        this.iPredicate = xVar;
    }

    public static <T> x<T> transformedPredicate(d0<? super T, ? extends T> d0Var, x<? super T> xVar) {
        if (d0Var == null) {
            throw new NullPointerException("The transformer to call must not be null");
        }
        if (xVar != null) {
            return new TransformedPredicate(d0Var, xVar);
        }
        throw new NullPointerException("The predicate to call must not be null");
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        return this.iPredicate.evaluate(this.iTransformer.transform(t11));
    }

    public x<? super T>[] getPredicates() {
        return new x[]{this.iPredicate};
    }

    public d0<? super T, ? extends T> getTransformer() {
        return this.iTransformer;
    }
}
