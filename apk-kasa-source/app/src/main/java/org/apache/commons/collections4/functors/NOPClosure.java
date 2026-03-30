package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d;

/* JADX INFO: loaded from: classes8.dex */
public final class NOPClosure<E> implements d<E>, Serializable {
    public static final d INSTANCE = new NOPClosure();
    private static final long serialVersionUID = 3518477308466486130L;

    private NOPClosure() {
    }

    public static <E> d<E> nopClosure() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // zg0.d
    public void execute(E e11) {
    }
}
