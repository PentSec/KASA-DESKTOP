package org.apache.commons.collections4.functors;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import zg0.d;

/* JADX INFO: loaded from: classes8.dex */
public class ChainedClosure<E> implements d<E>, Serializable {
    private static final long serialVersionUID = -3520677225766901240L;
    private final d<? super E>[] iClosures;

    private ChainedClosure(boolean z11, d<? super E>... dVarArr) {
        this.iClosures = z11 ? a.b(dVarArr) : dVarArr;
    }

    public static <E> d<E> chainedClosure(d<? super E>... dVarArr) {
        a.e(dVarArr);
        return dVarArr.length == 0 ? NOPClosure.nopClosure() : new ChainedClosure(dVarArr);
    }

    @Override // zg0.d
    public void execute(E e11) {
        for (d<? super E> dVar : this.iClosures) {
            dVar.execute(e11);
        }
    }

    public d<? super E>[] getClosures() {
        return a.b(this.iClosures);
    }

    public ChainedClosure(d<? super E>... dVarArr) {
        this(true, dVarArr);
    }

    public static <E> d<E> chainedClosure(Collection<? extends d<? super E>> collection) {
        if (collection != null) {
            if (collection.size() == 0) {
                return NOPClosure.nopClosure();
            }
            d[] dVarArr = new d[collection.size()];
            Iterator<? extends d<? super E>> it = collection.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                dVarArr[i11] = it.next();
                i11++;
            }
            a.e(dVarArr);
            return new ChainedClosure(false, dVarArr);
        }
        throw new NullPointerException("Closure collection must not be null");
    }
}
