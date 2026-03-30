package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;

/* JADX INFO: loaded from: classes7.dex */
public enum FlowableInternalHelper$RequestMax implements df0.g<uk0.c> {
    INSTANCE;

    @Override // df0.g
    public void accept(uk0.c cVar) throws Exception {
        cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
    }
}
