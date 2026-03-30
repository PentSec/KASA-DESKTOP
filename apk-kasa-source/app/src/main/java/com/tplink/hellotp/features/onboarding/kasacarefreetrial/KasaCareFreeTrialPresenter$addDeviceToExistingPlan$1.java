package com.tplink.hellotp.features.onboarding.kasacarefreetrial;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareFreeTrialPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.onboarding.kasacarefreetrial.KasaCareFreeTrialPresenter$addDeviceToExistingPlan$1", f = "KasaCareFreeTrialPresenter.kt", l = {69}, m = "invokeSuspend")
final class KasaCareFreeTrialPresenter$addDeviceToExistingPlan$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ KasaCareFreeTrialPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareFreeTrialPresenter$addDeviceToExistingPlan$1(KasaCareFreeTrialPresenter kasaCareFreeTrialPresenter, DeviceContext deviceContext, kotlin.coroutines.c<? super KasaCareFreeTrialPresenter$addDeviceToExistingPlan$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareFreeTrialPresenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFreeTrialPresenter$addDeviceToExistingPlan$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            KasaCareFreeTrialPresenter kasaCareFreeTrialPresenter = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            this.label = 1;
            obj = kasaCareFreeTrialPresenter.G8(deviceContext, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        IOTResponse iOTResponse = (IOTResponse) obj;
        if ((iOTResponse != null ? iOTResponse.getStatus() : null) == IOTResponseStatus.SUCCESS) {
            d dVar = (d) this.this$0.B8();
            if (dVar != null) {
                dVar.J1();
            }
        } else {
            if ((iOTResponse != null ? iOTResponse.getStatus() : null) == IOTResponseStatus.FAILED) {
                String errorMsg = td0.c.j(iOTResponse);
                d dVar2 = (d) this.this$0.B8();
                if (dVar2 != null) {
                    kotlin.jvm.internal.j.g(errorMsg, "errorMsg");
                    dVar2.a(errorMsg);
                }
            } else {
                String errorMsg2 = td0.c.k(iOTResponse);
                d dVar3 = (d) this.this$0.B8();
                if (dVar3 != null) {
                    kotlin.jvm.internal.j.g(errorMsg2, "errorMsg");
                    dVar3.a(errorMsg2);
                }
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((KasaCareFreeTrialPresenter$addDeviceToExistingPlan$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
