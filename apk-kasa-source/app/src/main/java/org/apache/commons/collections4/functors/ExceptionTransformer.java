package org.apache.commons.collections4.functors;

import java.io.Serializable;
import org.apache.commons.collections4.FunctorException;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class ExceptionTransformer<I, O> implements d0<I, O>, Serializable {
    public static final d0 INSTANCE = new ExceptionTransformer();
    private static final long serialVersionUID = 7179106032121985545L;

    private ExceptionTransformer() {
    }

    public static <I, O> d0<I, O> exceptionTransformer() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // zg0.d0
    public O transform(I i11) {
        throw new FunctorException("ExceptionTransformer invoked");
    }
}
