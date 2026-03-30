package org.apache.commons.collections4.functors;

import java.util.Collection;
import zg0.d;
import zg0.d0;
import zg0.x;

/* JADX INFO: compiled from: FunctorUtils.java */
/* JADX INFO: loaded from: classes8.dex */
class a {
    static <E> d<E>[] b(d<? super E>... dVarArr) {
        if (dVarArr == null) {
            return null;
        }
        return (d[]) dVarArr.clone();
    }

    static <T> x<T>[] c(x<? super T>... xVarArr) {
        if (xVarArr == null) {
            return null;
        }
        return (x[]) xVarArr.clone();
    }

    static <I, O> d0<I, O>[] d(d0<? super I, ? extends O>... d0VarArr) {
        if (d0VarArr == null) {
            return null;
        }
        return (d0[]) d0VarArr.clone();
    }

    static void e(d<?>... dVarArr) {
        if (dVarArr == null) {
            throw new NullPointerException("The closure array must not be null");
        }
        for (int i11 = 0; i11 < dVarArr.length; i11++) {
            if (dVarArr[i11] == null) {
                throw new NullPointerException("The closure array must not contain a null closure, index " + i11 + " was null");
            }
        }
    }

    static void f(x<?>... xVarArr) {
        if (xVarArr == null) {
            throw new NullPointerException("The predicate array must not be null");
        }
        for (int i11 = 0; i11 < xVarArr.length; i11++) {
            if (xVarArr[i11] == null) {
                throw new NullPointerException("The predicate array must not contain a null predicate, index " + i11 + " was null");
            }
        }
    }

    static void g(d0<?, ?>... d0VarArr) {
        if (d0VarArr == null) {
            throw new NullPointerException("The transformer array must not be null");
        }
        for (int i11 = 0; i11 < d0VarArr.length; i11++) {
            if (d0VarArr[i11] == null) {
                throw new NullPointerException("The transformer array must not contain a null transformer, index " + i11 + " was null");
            }
        }
    }

    static <T> x<? super T>[] h(Collection<? extends x<? super T>> collection) {
        if (collection == null) {
            throw new NullPointerException("The predicate collection must not be null");
        }
        x<? super T>[] xVarArr = new x[collection.size()];
        int i11 = 0;
        for (x<? super T> xVar : collection) {
            xVarArr[i11] = xVar;
            if (xVar == null) {
                throw new NullPointerException("The predicate collection must not contain a null predicate, index " + i11 + " was null");
            }
            i11++;
        }
        return xVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T> x<T> a(x<? super T> xVar) {
        return xVar;
    }
}
