package com.tplink.hellotp.data.lightingeffects.predefined;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: PredefinedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl", f = "PredefinedEffectsRepository.kt", l = {253}, m = "invokeListPredefinedFromTapo")
final class PredefinedEffectsRepositoryImpl$invokeListPredefinedFromTapo$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PredefinedEffectsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsRepositoryImpl$invokeListPredefinedFromTapo$1(PredefinedEffectsRepositoryImpl predefinedEffectsRepositoryImpl, c<? super PredefinedEffectsRepositoryImpl$invokeListPredefinedFromTapo$1> cVar) {
        super(cVar);
        this.this$0 = predefinedEffectsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c1(this);
    }
}
