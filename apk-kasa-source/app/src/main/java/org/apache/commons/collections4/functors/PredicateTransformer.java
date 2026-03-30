package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d0;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class PredicateTransformer<T> implements d0<T, Boolean>, Serializable {
    private static final long serialVersionUID = 5278818408044349346L;
    private final x<? super T> iPredicate;

    public PredicateTransformer(x<? super T> xVar) {
        this.iPredicate = xVar;
    }

    public static <T> d0<T, Boolean> predicateTransformer(x<? super T> xVar) {
        if (xVar != null) {
            return new PredicateTransformer(xVar);
        }
        throw new IllegalArgumentException("Predicate must not be null");
    }

    public x<? super T> getPredicate() {
        return this.iPredicate;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // zg0.d0
    public Boolean transform(T t11) {
        return Boolean.valueOf(this.iPredicate.evaluate(t11));
    }
}
