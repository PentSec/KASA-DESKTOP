package org.apache.commons.collections4.functors;

import java.io.Serializable;
import java.util.Map;
import zg0.d;
import zg0.x;

/* JADX INFO: loaded from: classes8.dex */
public class SwitchClosure<E> implements d<E>, Serializable {
    private static final long serialVersionUID = 3518477308466486130L;
    private final d<? super E>[] iClosures;
    private final d<? super E> iDefault;
    private final x<? super E>[] iPredicates;

    private SwitchClosure(boolean z11, x<? super E>[] xVarArr, d<? super E>[] dVarArr, d<? super E> dVar) {
        this.iPredicates = z11 ? a.c(xVarArr) : xVarArr;
        this.iClosures = z11 ? a.b(dVarArr) : dVarArr;
        this.iDefault = dVar == null ? NOPClosure.nopClosure() : dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> d<E> switchClosure(x<? super E>[] xVarArr, d<? super E>[] dVarArr, d<? super E> dVar) {
        a.f(xVarArr);
        a.e(dVarArr);
        if (xVarArr.length == dVarArr.length) {
            return xVarArr.length == 0 ? dVar == 0 ? NOPClosure.nopClosure() : dVar : new SwitchClosure(xVarArr, dVarArr, dVar);
        }
        throw new IllegalArgumentException("The predicate and closure arrays must be the same size");
    }

    @Override // zg0.d
    public void execute(E e11) {
        int i11 = 0;
        while (true) {
            x<? super E>[] xVarArr = this.iPredicates;
            if (i11 >= xVarArr.length) {
                this.iDefault.execute(e11);
                return;
            } else {
                if (xVarArr[i11].evaluate(e11)) {
                    this.iClosures[i11].execute(e11);
                    return;
                }
                i11++;
            }
        }
    }

    public d<? super E>[] getClosures() {
        return a.b(this.iClosures);
    }

    public d<? super E> getDefaultClosure() {
        return this.iDefault;
    }

    public x<? super E>[] getPredicates() {
        return a.c(this.iPredicates);
    }

    public SwitchClosure(x<? super E>[] xVarArr, d<? super E>[] dVarArr, d<? super E> dVar) {
        this(true, xVarArr, dVarArr, dVar);
    }

    public static <E> d<E> switchClosure(Map<x<E>, d<E>> map) {
        if (map != null) {
            d<E> dVarRemove = map.remove(null);
            int size = map.size();
            if (size == 0) {
                return dVarRemove == null ? NOPClosure.nopClosure() : dVarRemove;
            }
            d[] dVarArr = new d[size];
            x[] xVarArr = new x[size];
            int i11 = 0;
            for (Map.Entry<x<E>, d<E>> entry : map.entrySet()) {
                xVarArr[i11] = entry.getKey();
                dVarArr[i11] = entry.getValue();
                i11++;
            }
            return new SwitchClosure(false, xVarArr, dVarArr, dVarRemove);
        }
        throw new NullPointerException("The predicate and closure map must not be null");
    }
}
