package org.apache.commons.collections4.functors;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public final class UniquePredicate<T> implements x<T>, Serializable {
    private static final long serialVersionUID = -3319417438027438040L;
    private final Set<T> iSet = new HashSet();

    public static <T> x<T> uniquePredicate() {
        return new UniquePredicate();
    }

    @Override // zg0.x
    public boolean evaluate(T t11) {
        return this.iSet.add(t11);
    }
}
