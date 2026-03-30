package com.tplink.hellotp.data.lightingeffects.custom;

import androidx.databinding.library.baseAdapters.BR;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: CustomizedEffectsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl", f = "CustomizedEffectsRepository.kt", l = {BR.specialFunctionVisiable}, m = "invokeGetCustomizedFromTapo")
final class CustomizedEffectsRepositoryImpl$invokeGetCustomizedFromTapo$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomizedEffectsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomizedEffectsRepositoryImpl$invokeGetCustomizedFromTapo$1(CustomizedEffectsRepositoryImpl customizedEffectsRepositoryImpl, kotlin.coroutines.c<? super CustomizedEffectsRepositoryImpl$invokeGetCustomizedFromTapo$1> cVar) {
        super(cVar);
        this.this$0 = customizedEffectsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f1(null, this);
    }
}
