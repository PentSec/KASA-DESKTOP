package com.tplink.hellotp.domain.device.light;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ApplyLightStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl$execute$3", f = "ApplyLightStateInteractor.kt", l = {72, 74}, m = "invokeSuspend")
final class ApplyLightStateInteractorImpl$execute$3 extends SuspendLambda implements p<j0, c<? super IOTResponse<? extends Object>>, Object> {
    final /* synthetic */ String $context;
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ LightState $lightState;
    int label;
    final /* synthetic */ ApplyLightStateInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplyLightStateInteractorImpl$execute$3(ApplyLightStateInteractorImpl applyLightStateInteractorImpl, DeviceContext deviceContext, LightState lightState, String str, c<? super ApplyLightStateInteractorImpl$execute$3> cVar) {
        super(2, cVar);
        this.this$0 = applyLightStateInteractorImpl;
        this.$deviceContext = deviceContext;
        this.$lightState = lightState;
        this.$context = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new ApplyLightStateInteractorImpl$execute$3(this.this$0, this.$deviceContext, this.$lightState, this.$context, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                g.b(obj);
                return (IOTResponse) obj;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
            return (IOTResponse) obj;
        }
        g.b(obj);
        if (this.this$0.X0(this.$deviceContext)) {
            ApplyLightStateInteractorImpl applyLightStateInteractorImpl = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            LightState lightState = this.$lightState;
            this.label = 1;
            obj = applyLightStateInteractorImpl.W0(deviceContext, lightState, this);
            if (obj == objD) {
                return objD;
            }
            return (IOTResponse) obj;
        }
        ApplyLightStateInteractorImpl applyLightStateInteractorImpl2 = this.this$0;
        DeviceContext deviceContext2 = this.$deviceContext;
        LightState lightState2 = this.$lightState;
        String str = this.$context;
        this.label = 2;
        obj = applyLightStateInteractorImpl2.V0(deviceContext2, lightState2, str, this);
        if (obj == objD) {
            return objD;
        }
        return (IOTResponse) obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<? extends Object>> cVar) {
        return ((ApplyLightStateInteractorImpl$execute$3) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
