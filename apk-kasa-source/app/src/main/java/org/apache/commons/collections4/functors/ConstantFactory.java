package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.h;

/* JADX INFO: loaded from: classes8.dex */
public class ConstantFactory<T> implements h<T>, Serializable {
    public static final h NULL_INSTANCE = new ConstantFactory(null);
    private static final long serialVersionUID = -3520677225766901240L;
    private final T iConstant;

    public ConstantFactory(T t11) {
        this.iConstant = t11;
    }

    public static <T> h<T> constantFactory(T t11) {
        return t11 == null ? NULL_INSTANCE : new ConstantFactory(t11);
    }

    @Override // zg0.h
    public T create() {
        return this.iConstant;
    }

    public T getConstant() {
        return this.iConstant;
    }
}
