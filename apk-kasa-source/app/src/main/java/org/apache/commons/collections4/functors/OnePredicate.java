package org.apache.commons.collections4.functors;

import java.util.Collection;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class OnePredicate<T> extends AbstractQuantifierPredicate<T> {
    private static final long serialVersionUID = -8125389089924745785L;

    public OnePredicate(x<? super T>... xVarArr) {
        super(xVarArr);
    }

    public static <T> x<T> onePredicate(x<? super T>... xVarArr) {
        a.f(xVarArr);
        return xVarArr.length == 0 ? FalsePredicate.falsePredicate() : xVarArr.length == 1 ? (x<T>) xVarArr[0] : new OnePredicate(a.c(xVarArr));
    }

    @Override // org.apache.commons.collections4.functors.AbstractQuantifierPredicate, zg0.x
    public boolean evaluate(T t11) {
        boolean z11 = false;
        for (x<? super T> xVar : this.iPredicates) {
            if (xVar.evaluate(t11)) {
                if (z11) {
                    return false;
                }
                z11 = true;
            }
        }
        return z11;
    }

    public static <T> x<T> onePredicate(Collection<? extends x<? super T>> collection) {
        return new OnePredicate(a.h(collection));
    }
}
