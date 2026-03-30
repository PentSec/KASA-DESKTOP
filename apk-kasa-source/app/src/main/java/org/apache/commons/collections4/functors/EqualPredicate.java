package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.g;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class EqualPredicate<T> implements x<T>, Serializable {
    private static final long serialVersionUID = 5633766978029907089L;
    private final g<T> equator;
    private final T iValue;

    public EqualPredicate(T t11) {
        this(t11, null);
    }

    public static <T> x<T> equalPredicate(T t11) {
        return t11 == null ? NullPredicate.nullPredicate() : new EqualPredicate(t11);
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        g<T> gVar = this.equator;
        return gVar != null ? gVar.equate(this.iValue, t11) : this.iValue.equals(t11);
    }

    public Object getValue() {
        return this.iValue;
    }

    public EqualPredicate(T t11, g<T> gVar) {
        this.iValue = t11;
        this.equator = gVar;
    }

    public static <T> x<T> equalPredicate(T t11, g<T> gVar) {
        if (t11 == null) {
            return NullPredicate.nullPredicate();
        }
        return new EqualPredicate(t11, gVar);
    }
}
