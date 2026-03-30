package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class NOPTransformer<T> implements d0<T, T>, Serializable {
    public static final d0 INSTANCE = new NOPTransformer();
    private static final long serialVersionUID = 2133891748318574490L;

    private NOPTransformer() {
    }

    public static <T> d0<T, T> nopTransformer() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // zg0.d0
    public T transform(T t11) {
        return t11;
    }
}
