package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class IdentityPredicate<T> implements x<T>, Serializable {
    private static final long serialVersionUID = -89901658494523293L;
    private final T iValue;

    public IdentityPredicate(T t11) {
        this.iValue = t11;
    }

    public static <T> x<T> identityPredicate(T t11) {
        return t11 == null ? NullPredicate.nullPredicate() : new IdentityPredicate(t11);
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        return this.iValue == t11;
    }

    public T getValue() {
        return this.iValue;
    }
}
