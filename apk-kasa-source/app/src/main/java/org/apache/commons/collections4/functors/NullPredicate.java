package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class NullPredicate<T> implements x<T>, Serializable {
    public static final x INSTANCE = new NullPredicate();
    private static final long serialVersionUID = 7533784454832764388L;

    private NullPredicate() {
    }

    public static <T> x<T> nullPredicate() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        return t11 == null;
    }
}
