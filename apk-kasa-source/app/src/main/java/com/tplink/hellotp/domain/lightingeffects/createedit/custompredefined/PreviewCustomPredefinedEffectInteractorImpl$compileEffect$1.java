package com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: PreviewCustomPredefinedEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl", f = "PreviewCustomPredefinedEffectInteractor.kt", l = {57}, m = "compileEffect")
final class PreviewCustomPredefinedEffectInteractorImpl$compileEffect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PreviewCustomPredefinedEffectInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreviewCustomPredefinedEffectInteractorImpl$compileEffect$1(PreviewCustomPredefinedEffectInteractorImpl previewCustomPredefinedEffectInteractorImpl, c<? super PreviewCustomPredefinedEffectInteractorImpl$compileEffect$1> cVar) {
        super(cVar);
        this.this$0 = previewCustomPredefinedEffectInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.R0(null, null, false, this);
    }
}
