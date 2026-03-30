package com.tplink.hellotp.domain.kasacare;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: KasaCareCameraFreeOfferingEligibilityInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl", f = "KasaCareCameraFreeOfferingEligibilityInteractor.kt", l = {62}, m = "getFreePlanInfoIfApplicable")
final class KasaCareCameraFreeOfferingEligibilityInteractorImpl$getFreePlanInfoIfApplicable$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ KasaCareCameraFreeOfferingEligibilityInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareCameraFreeOfferingEligibilityInteractorImpl$getFreePlanInfoIfApplicable$1(KasaCareCameraFreeOfferingEligibilityInteractorImpl kasaCareCameraFreeOfferingEligibilityInteractorImpl, c<? super KasaCareCameraFreeOfferingEligibilityInteractorImpl$getFreePlanInfoIfApplicable$1> cVar) {
        super(cVar);
        this.this$0 = kasaCareCameraFreeOfferingEligibilityInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.P0(null, this);
    }
}
