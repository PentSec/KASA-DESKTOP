package com.tplink.hellotp.features.onboarding.kasacarefreetrial;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.kasacare.v3.impl.KCAddDeviceToFreeTrialRequest;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareFreeTrialPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.onboarding.kasacarefreetrial.KasaCareFreeTrialPresenter$addDeviceToFreeTrial$2", f = "KasaCareFreeTrialPresenter.kt", l = {}, m = "invokeSuspend")
final class KasaCareFreeTrialPresenter$addDeviceToFreeTrial$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<?>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ KasaCareFreeTrialPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareFreeTrialPresenter$addDeviceToFreeTrial$2(DeviceContext deviceContext, KasaCareFreeTrialPresenter kasaCareFreeTrialPresenter, kotlin.coroutines.c<? super KasaCareFreeTrialPresenter$addDeviceToFreeTrial$2> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = kasaCareFreeTrialPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFreeTrialPresenter$addDeviceToFreeTrial$2(this.$deviceContext, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        KCAddDeviceToFreeTrialRequest kCAddDeviceToFreeTrialRequest = new KCAddDeviceToFreeTrialRequest();
        kCAddDeviceToFreeTrialRequest.setDeviceId(this.$deviceContext.getDeviceId());
        return this.this$0.cloudClient.invoke(new IOTRequest.RequestBuilder().request(kCAddDeviceToFreeTrialRequest).userContext(td0.c.o(this.this$0.appConfig)).build());
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return ((KasaCareFreeTrialPresenter$addDeviceToFreeTrial$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
