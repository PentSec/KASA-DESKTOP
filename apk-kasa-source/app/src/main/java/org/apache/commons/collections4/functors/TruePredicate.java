package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class TruePredicate<T> implements x<T>, Serializable {
    public static final x INSTANCE = new TruePredicate();
    private static final long serialVersionUID = 3374767158756189740L;

    private TruePredicate() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public static <T> x<T> truePredicate() {
        return INSTANCE;
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        return true;
    }
}
