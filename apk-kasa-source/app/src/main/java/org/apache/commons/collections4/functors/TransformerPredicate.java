package org.apache.commons.collections4.functors;

import java.io.Serializable;
import org.apache.commons.collections4.FunctorException;
import zg0.d0;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class TransformerPredicate<T> implements x<T>, Serializable {
    private static final long serialVersionUID = -2407966402920578741L;
    private final d0<? super T, Boolean> iTransformer;

    public TransformerPredicate(d0<? super T, Boolean> d0Var) {
        this.iTransformer = d0Var;
    }

    public static <T> x<T> transformerPredicate(d0<? super T, Boolean> d0Var) {
        if (d0Var != null) {
            return new TransformerPredicate(d0Var);
        }
        throw new NullPointerException("The transformer to call must not be null");
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        Boolean boolTransform = this.iTransformer.transform(t11);
        if (boolTransform != null) {
            return boolTransform.booleanValue();
        }
        throw new FunctorException("Transformer must return an instanceof Boolean, it was a null object");
    }

    public d0<? super T, Boolean> getTransformer() {
        return this.iTransformer;
    }
}
