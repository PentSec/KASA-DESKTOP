package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class AndPredicate<T> implements x, Serializable {
    private static final long serialVersionUID = 4189014213763186912L;
    private final x<? super T> iPredicate1;
    private final x<? super T> iPredicate2;

    public AndPredicate(x<? super T> xVar, x<? super T> xVar2) {
        this.iPredicate1 = xVar;
        this.iPredicate2 = xVar2;
    }

    public static <T> x<T> andPredicate(x<? super T> xVar, x<? super T> xVar2) {
        if (xVar == null || xVar2 == null) {
            throw new NullPointerException("Predicate must not be null");
        }
        return new AndPredicate(xVar, xVar2);
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        return this.iPredicate1.evaluate(t11) && this.iPredicate2.evaluate(t11);
    }

    public x<? super T>[] getPredicates() {
        return new x[]{this.iPredicate1, this.iPredicate2};
    }
}
