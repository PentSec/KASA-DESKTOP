package org.apache.commons.collections4.functors;

import java.io.Serializable;
import org.apache.commons.collections4.FunctorException;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class ExceptionPredicate<T> implements x<T>, Serializable {
    public static final x INSTANCE = new ExceptionPredicate();
    private static final long serialVersionUID = 7179106032121985545L;

    private ExceptionPredicate() {
    }

    public static <T> x<T> exceptionPredicate() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        throw new FunctorException("ExceptionPredicate invoked");
    }
}
