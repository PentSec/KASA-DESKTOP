package com.tplink.hellotp.features.onboarding.kasacaresubsription;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCarePremiumSubscriptionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.onboarding.kasacaresubsription.KasaCarePremiumSubscriptionPresenter$addDeviceToSubscribedPlan$1", f = "KasaCarePremiumSubscriptionPresenter.kt", l = {53, 63}, m = "invokeSuspend")
final class KasaCarePremiumSubscriptionPresenter$addDeviceToSubscribedPlan$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    Object L$0;
    int label;
    final /* synthetic */ KasaCarePremiumSubscriptionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCarePremiumSubscriptionPresenter$addDeviceToSubscribedPlan$1(DeviceContext deviceContext, KasaCarePremiumSubscriptionPresenter kasaCarePremiumSubscriptionPresenter, kotlin.coroutines.c<? super KasaCarePremiumSubscriptionPresenter$addDeviceToSubscribedPlan$1> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = kasaCarePremiumSubscriptionPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCarePremiumSubscriptionPresenter$addDeviceToSubscribedPlan$1(this.$deviceContext, this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.kasacaresubsription.KasaCarePremiumSubscriptionPresenter$addDeviceToSubscribedPlan$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((KasaCarePremiumSubscriptionPresenter$addDeviceToSubscribedPlan$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
