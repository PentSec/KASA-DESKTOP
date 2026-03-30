package org.apache.commons.collections4.functors;

import java.io.Serializable;
import zg0.d0;
import zg0.h;

/* JADX INFO: loaded from: classes8.dex */
public class FactoryTransformer<I, O> implements d0<I, O>, Serializable {
    private static final long serialVersionUID = -6817674502475353160L;
    private final h<? extends O> iFactory;

    public FactoryTransformer(h<? extends O> hVar) {
        this.iFactory = hVar;
    }

    public static <I, O> d0<I, O> factoryTransformer(h<? extends O> hVar) {
        if (hVar != null) {
            return new FactoryTransformer(hVar);
        }
        throw new NullPointerException("Factory must not be null");
    }

    public h<? extends O> getFactory() {
        return this.iFactory;
    }

    @Override // zg0.d0
    public O transform(I i11) {
        return this.iFactory.create();
    }
}
