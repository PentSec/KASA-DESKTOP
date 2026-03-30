package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.g;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultEquator<T> implements g<T>, Serializable {
    public static final int HASHCODE_NULL = -1;
    public static final DefaultEquator INSTANCE = new DefaultEquator();
    private static final long serialVersionUID = 825802648423525485L;

    private DefaultEquator() {
    }

    public static <T> DefaultEquator<T> defaultEquator() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // zg0.g
    public boolean equate(T t11, T t12) {
        return t11 == t12 || (t11 != null && t11.equals(t12));
    }

    public int hash(T t11) {
        if (t11 == null) {
            return -1;
        }
        return t11.hashCode();
    }
}
