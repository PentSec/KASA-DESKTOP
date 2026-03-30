package org.apache.commons.collections4.functors;

import java.io.Serializable;
import java.util.Collection;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public class ChainedTransformer<T> implements d0<T, T>, Serializable {
    private static final long serialVersionUID = 3514945074733160196L;
    private final d0<? super T, ? extends T>[] iTransformers;

    private ChainedTransformer(boolean z11, d0<? super T, ? extends T>[] d0VarArr) {
        this.iTransformers = z11 ? a.d(d0VarArr) : d0VarArr;
    }

    public static <T> d0<T, T> chainedTransformer(d0<? super T, ? extends T>... d0VarArr) {
        a.g(d0VarArr);
        return d0VarArr.length == 0 ? NOPTransformer.nopTransformer() : new ChainedTransformer(d0VarArr);
    }

    public d0<? super T, ? extends T>[] getTransformers() {
        return a.d(this.iTransformers);
    }

    @Override // zg0.d0
    public T transform(T t11) {
        for (d0<? super T, ? extends T> d0Var : this.iTransformers) {
            t11 = d0Var.transform(t11);
        }
        return t11;
    }

    public ChainedTransformer(d0<? super T, ? extends T>... d0VarArr) {
        this(true, d0VarArr);
    }

    public static <T> d0<T, T> chainedTransformer(Collection<? extends d0<? super T, ? extends T>> collection) {
        if (collection != null) {
            if (collection.size() == 0) {
                return NOPTransformer.nopTransformer();
            }
            d0[] d0VarArr = (d0[]) collection.toArray(new d0[collection.size()]);
            a.g(d0VarArr);
            return new ChainedTransformer(false, d0VarArr);
        }
        throw new NullPointerException("Transformer collection must not be null");
    }
}
