package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class ClosureTransformer<T> implements d0<T, T>, Serializable {
    private static final long serialVersionUID = 478466901448617286L;
    private final d<? super T> iClosure;

    public ClosureTransformer(d<? super T> dVar) {
        this.iClosure = dVar;
    }

    public static <T> d0<T, T> closureTransformer(d<? super T> dVar) {
        if (dVar != null) {
            return new ClosureTransformer(dVar);
        }
        throw new NullPointerException("Closure must not be null");
    }

    public d<? super T> getClosure() {
        return this.iClosure;
    }

    @Override // zg0.d0
    public T transform(T t11) {
        this.iClosure.execute(t11);
        return t11;
    }
}
