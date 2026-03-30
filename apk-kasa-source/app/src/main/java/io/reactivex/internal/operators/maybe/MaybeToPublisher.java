package io.reactivex.internal.operators.maybe;

import df0.l;
import ze0.o;

/* JADX INFO: loaded from: classes7.dex */
public enum MaybeToPublisher implements l<o<Object>, uk0.a<Object>> {
    INSTANCE;

    public static <T> l<o<T>, uk0.a<T>> instance() {
        return INSTANCE;
    }

    @Override // df0.l
    public uk0.a<Object> apply(o<Object> oVar) throws Exception {
        return new MaybeToFlowable(oVar);
    }
}
