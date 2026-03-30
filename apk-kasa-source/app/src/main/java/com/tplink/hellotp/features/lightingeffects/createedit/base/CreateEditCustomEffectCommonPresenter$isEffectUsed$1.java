package com.tplink.hellotp.features.lightingeffects.createedit.base;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: CreateEditCustomEffectCommonPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter", f = "CreateEditCustomEffectCommonPresenter.kt", l = {79}, m = "isEffectUsed")
final class CreateEditCustomEffectCommonPresenter$isEffectUsed$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreateEditCustomEffectCommonPresenter<V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditCustomEffectCommonPresenter$isEffectUsed$1(CreateEditCustomEffectCommonPresenter<V> createEditCustomEffectCommonPresenter, kotlin.coroutines.c<? super CreateEditCustomEffectCommonPresenter$isEffectUsed$1> cVar) {
        super(cVar);
        this.this$0 = createEditCustomEffectCommonPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.G8(null, null, this);
    }
}
