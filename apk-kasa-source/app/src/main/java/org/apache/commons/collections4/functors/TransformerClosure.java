package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class TransformerClosure<E> implements d<E>, Serializable {
    private static final long serialVersionUID = -5194992589193388969L;
    private final d0<? super E, ?> iTransformer;

    public TransformerClosure(d0<? super E, ?> d0Var) {
        this.iTransformer = d0Var;
    }

    public static <E> d<E> transformerClosure(d0<? super E, ?> d0Var) {
        return d0Var == null ? NOPClosure.nopClosure() : new TransformerClosure(d0Var);
    }

    @Override // zg0.d
    public void execute(E e11) {
        this.iTransformer.transform(e11);
    }

    public d0<? super E, ?> getTransformer() {
        return this.iTransformer;
    }
}
