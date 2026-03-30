package com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: SaveCustomPredefinedEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl", f = "SaveCustomPredefinedEffectInteractor.kt", l = {62, 64, 74}, m = "updateEffect")
final class SaveCustomPredefinedEffectInteractorImpl$updateEffect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveCustomPredefinedEffectInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SaveCustomPredefinedEffectInteractorImpl$updateEffect$1(SaveCustomPredefinedEffectInteractorImpl saveCustomPredefinedEffectInteractorImpl, c<? super SaveCustomPredefinedEffectInteractorImpl$updateEffect$1> cVar) {
        super(cVar);
        this.this$0 = saveCustomPredefinedEffectInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.S0(null, null, this);
    }
}
