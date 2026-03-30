package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class StringValueTransformer<T> implements d0<T, String>, Serializable {
    private static final d0<Object, String> INSTANCE = new StringValueTransformer();
    private static final long serialVersionUID = 7511110693171758606L;

    private StringValueTransformer() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public static <T> d0<T, String> stringValueTransformer() {
        return (d0<T, String>) INSTANCE;
    }

    @Override // zg0.d0
    public String transform(T t11) {
        return String.valueOf(t11);
    }
}
