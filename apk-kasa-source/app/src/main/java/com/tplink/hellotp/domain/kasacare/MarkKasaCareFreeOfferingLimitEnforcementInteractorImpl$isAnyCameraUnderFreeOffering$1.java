package com.tplink.hellotp.domain.kasacare;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: MarkKasaCareFreeOfferingLimitEnforcementInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.domain.kasacare.MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl", f = "MarkKasaCareFreeOfferingLimitEnforcementInteractor.kt", l = {107}, m = "isAnyCameraUnderFreeOffering")
final class MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$isAnyCameraUnderFreeOffering$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$isAnyCameraUnderFreeOffering$1(MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl markKasaCareFreeOfferingLimitEnforcementInteractorImpl, c<? super MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl$isAnyCameraUnderFreeOffering$1> cVar) {
        super(cVar);
        this.this$0 = markKasaCareFreeOfferingLimitEnforcementInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.U0(this);
    }
}
