package org.apache.commons.collections4.functors;

import java.util.Collection;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class AnyPredicate<T> extends AbstractQuantifierPredicate<T> {
    private static final long serialVersionUID = 7429999530934647542L;

    public AnyPredicate(x<? super T>... xVarArr) {
        super(xVarArr);
    }

    public static <T> x<T> anyPredicate(x<? super T>... xVarArr) {
        a.f(xVarArr);
        return xVarArr.length == 0 ? FalsePredicate.falsePredicate() : xVarArr.length == 1 ? (x<T>) xVarArr[0] : new AnyPredicate(a.c(xVarArr));
    }

    @Override // org.apache.commons.collections4.functors.AbstractQuantifierPredicate, zg0.x
    public boolean evaluate(T t11) {
        for (x<? super T> xVar : this.iPredicates) {
            if (xVar.evaluate(t11)) {
                return true;
            }
        }
        return false;
    }

    public static <T> x<T> anyPredicate(Collection<? extends x<? super T>> collection) {
        x<T>[] xVarArrH = a.h(collection);
        if (xVarArrH.length == 0) {
            return FalsePredicate.falsePredicate();
        }
        if (xVarArrH.length == 1) {
            return xVarArrH[0];
        }
        return new AnyPredicate(xVarArrH);
    }
}
