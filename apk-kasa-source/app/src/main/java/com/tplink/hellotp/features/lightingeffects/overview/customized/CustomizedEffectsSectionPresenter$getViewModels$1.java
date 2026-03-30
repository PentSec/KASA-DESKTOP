package com.tplink.hellotp.features.lightingeffects.overview.customized;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: CustomizedEffectsSectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter", f = "CustomizedEffectsSectionPresenter.kt", l = {69}, m = "getViewModels")
final class CustomizedEffectsSectionPresenter$getViewModels$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomizedEffectsSectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomizedEffectsSectionPresenter$getViewModels$1(CustomizedEffectsSectionPresenter customizedEffectsSectionPresenter, kotlin.coroutines.c<? super CustomizedEffectsSectionPresenter$getViewModels$1> cVar) {
        super(cVar);
        this.this$0 = customizedEffectsSectionPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.I8(null, null, false, null, this);
    }
}
