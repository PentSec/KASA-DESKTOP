package com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: PreviewCustomPredefinedEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl", f = "PreviewCustomPredefinedEffectInteractor.kt", l = {73, 75, 78}, m = "resolveTemplate")
final class PreviewCustomPredefinedEffectInteractorImpl$resolveTemplate$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PreviewCustomPredefinedEffectInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreviewCustomPredefinedEffectInteractorImpl$resolveTemplate$1(PreviewCustomPredefinedEffectInteractorImpl previewCustomPredefinedEffectInteractorImpl, c<? super PreviewCustomPredefinedEffectInteractorImpl$resolveTemplate$1> cVar) {
        super(cVar);
        this.this$0 = previewCustomPredefinedEffectInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.S0(null, false, this);
    }
}
