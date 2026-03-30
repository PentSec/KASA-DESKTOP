package com.tplink.hellotp.domain.device.light.preset;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ApplyLightPresetInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.light.preset.ApplyLightPresetInteractorImpl$executePreset$2", f = "ApplyLightPresetInteractor.kt", l = {46, 49, 52}, m = "invokeSuspend")
final class ApplyLightPresetInteractorImpl$executePreset$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<? extends Object>>, Object> {
    final /* synthetic */ String $context;
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ LightState $lightState;
    int label;
    final /* synthetic */ ApplyLightPresetInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplyLightPresetInteractorImpl$executePreset$2(LightState lightState, ApplyLightPresetInteractorImpl applyLightPresetInteractorImpl, DeviceContext deviceContext, String str, kotlin.coroutines.c<? super ApplyLightPresetInteractorImpl$executePreset$2> cVar) {
        super(2, cVar);
        this.$lightState = lightState;
        this.this$0 = applyLightPresetInteractorImpl;
        this.$deviceContext = deviceContext;
        this.$context = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ApplyLightPresetInteractorImpl$executePreset$2(this.$lightState, this.this$0, this.$deviceContext, this.$context, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                g.b(obj);
            }
            if (i11 == 2) {
                g.b(obj);
            }
            if (i11 == 3) {
                g.b(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        Integer relayState = this.$lightState.getRelayState();
        if (relayState != null && relayState.intValue() == 0) {
            com.tplink.hellotp.domain.device.light.a aVar = this.this$0.applyLightStateInteractor;
            DeviceContext deviceContext = this.$deviceContext;
            LightState lightState = this.$lightState;
            String str = this.$context;
            this.label = 1;
            obj = aVar.j(deviceContext, lightState, str, this);
            return obj == objD ? objD : obj;
        }
        if (ae.d.e(this.$lightState)) {
            com.tplink.hellotp.domain.lightingeffects.a aVar2 = this.this$0.applyLightingEffectInteractor;
            DeviceContext deviceContext2 = this.$deviceContext;
            LightState lightState2 = this.$lightState;
            String str2 = this.$context;
            this.label = 2;
            obj = aVar2.j(deviceContext2, lightState2, str2, this);
            return obj == objD ? objD : obj;
        }
        com.tplink.hellotp.domain.device.light.a aVar3 = this.this$0.applyLightStateInteractor;
        DeviceContext deviceContext3 = this.$deviceContext;
        LightState lightState3 = this.$lightState;
        String str3 = this.$context;
        this.label = 3;
        obj = aVar3.j(deviceContext3, lightState3, str3, this);
        return obj == objD ? objD : obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<? extends Object>> cVar) {
        return ((ApplyLightPresetInteractorImpl$executePreset$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
