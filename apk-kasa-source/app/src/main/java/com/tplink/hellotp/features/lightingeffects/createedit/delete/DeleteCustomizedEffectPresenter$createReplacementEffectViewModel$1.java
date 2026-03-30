package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: DeleteCustomizedEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter", f = "DeleteCustomizedEffectPresenter.kt", l = {77, 85, 95}, m = "createReplacementEffectViewModel")
final class DeleteCustomizedEffectPresenter$createReplacementEffectViewModel$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeleteCustomizedEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeleteCustomizedEffectPresenter$createReplacementEffectViewModel$1(DeleteCustomizedEffectPresenter deleteCustomizedEffectPresenter, kotlin.coroutines.c<? super DeleteCustomizedEffectPresenter$createReplacementEffectViewModel$1> cVar) {
        super(cVar);
        this.this$0 = deleteCustomizedEffectPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.N8(null, this);
    }
}
