package com.tplink.hellotp.data.kasacare;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: KasaCareRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl", f = "KasaCareRepository.kt", l = {281}, m = "retrieveKasaCareInfo")
final class KasaCareRepositoryImpl$retrieveKasaCareInfo$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ KasaCareRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareRepositoryImpl$retrieveKasaCareInfo$1(KasaCareRepositoryImpl kasaCareRepositoryImpl, kotlin.coroutines.c<? super KasaCareRepositoryImpl$retrieveKasaCareInfo$1> cVar) {
        super(cVar);
        this.this$0 = kasaCareRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i1(this);
    }
}
