package org.apache.commons.collections4.functors;

import java.util.Collection;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class AllPredicate<T> extends AbstractQuantifierPredicate<T> {
    private static final long serialVersionUID = -3094696765038308799L;

    public AllPredicate(x<? super T>... xVarArr) {
        super(xVarArr);
    }

    public static <T> x<T> allPredicate(x<? super T>... xVarArr) {
        a.f(xVarArr);
        return xVarArr.length == 0 ? TruePredicate.truePredicate() : xVarArr.length == 1 ? a.a(xVarArr[0]) : new AllPredicate(a.c(xVarArr));
    }

    @Override // org.apache.commons.collections4.functors.AbstractQuantifierPredicate, zg0.x
    public boolean evaluate(T t11) {
        for (x<? super T> xVar : this.iPredicates) {
            if (!xVar.evaluate(t11)) {
                return false;
            }
        }
        return true;
    }

    public static <T> x<T> allPredicate(Collection<? extends x<? super T>> collection) {
        x[] xVarArrH = a.h(collection);
        if (xVarArrH.length == 0) {
            return TruePredicate.truePredicate();
        }
        if (xVarArrH.length == 1) {
            return a.a(xVarArrH[0]);
        }
        return new AllPredicate(xVarArrH);
    }
}
