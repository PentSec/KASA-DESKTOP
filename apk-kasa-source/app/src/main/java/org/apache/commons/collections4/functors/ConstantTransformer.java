package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class ConstantTransformer<I, O> implements d0<I, O>, Serializable {
    public static final d0 NULL_INSTANCE = new ConstantTransformer(null);
    private static final long serialVersionUID = 6374440726369055124L;
    private final O iConstant;

    public ConstantTransformer(O o11) {
        this.iConstant = o11;
    }

    public static <I, O> d0<I, O> constantTransformer(O o11) {
        return o11 == null ? nullTransformer() : new ConstantTransformer(o11);
    }

    public static <I, O> d0<I, O> nullTransformer() {
        return NULL_INSTANCE;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConstantTransformer)) {
            return false;
        }
        Object constant = ((ConstantTransformer) obj).getConstant();
        if (constant != getConstant()) {
            return constant != null && constant.equals(getConstant());
        }
        return true;
    }

    public O getConstant() {
        return this.iConstant;
    }

    public int hashCode() {
        if (getConstant() != null) {
            return (-144463148) | getConstant().hashCode();
        }
        return -144463148;
    }

    @Override // zg0.d0
    public O transform(I i11) {
        return this.iConstant;
    }
}
