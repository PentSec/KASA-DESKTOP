package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d0;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class IfTransformer<I, O> implements d0<I, O>, Serializable {
    private static final long serialVersionUID = 8069309411242014252L;
    private final d0<? super I, ? extends O> iFalseTransformer;
    private final x<? super I> iPredicate;
    private final d0<? super I, ? extends O> iTrueTransformer;

    public IfTransformer(x<? super I> xVar, d0<? super I, ? extends O> d0Var, d0<? super I, ? extends O> d0Var2) {
        this.iPredicate = xVar;
        this.iTrueTransformer = d0Var;
        this.iFalseTransformer = d0Var2;
    }

    public static <I, O> d0<I, O> ifTransformer(x<? super I> xVar, d0<? super I, ? extends O> d0Var, d0<? super I, ? extends O> d0Var2) {
        if (xVar == null) {
            throw new NullPointerException("Predicate must not be null");
        }
        if (d0Var == null || d0Var2 == null) {
            throw new NullPointerException("Transformers must not be null");
        }
        return new IfTransformer(xVar, d0Var, d0Var2);
    }

    public d0<? super I, ? extends O> getFalseTransformer() {
        return this.iFalseTransformer;
    }

    public x<? super I> getPredicate() {
        return this.iPredicate;
    }

    public d0<? super I, ? extends O> getTrueTransformer() {
        return this.iTrueTransformer;
    }

    @Override // zg0.d0
    public O transform(I i11) {
        return this.iPredicate.evaluate(i11) ? this.iTrueTransformer.transform(i11) : this.iFalseTransformer.transform(i11);
    }

    public static <T> d0<T, T> ifTransformer(x<? super T> xVar, d0<? super T, ? extends T> d0Var) {
        if (xVar == null) {
            throw new NullPointerException("Predicate must not be null");
        }
        if (d0Var != null) {
            return new IfTransformer(xVar, d0Var, NOPTransformer.nopTransformer());
        }
        throw new NullPointerException("Transformer must not be null");
    }
}
