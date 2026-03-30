package com.tplink.hellotp.domain.lightingeffects;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ApplyLightingEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/lightingeffects/impl/ExecuteLightingEffectResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.lightingeffects.ApplyLightingEffectInteractorImpl$execute$2", f = "ApplyLightingEffectInteractor.kt", l = {73, 74, 79, 102}, m = "invokeSuspend")
final class ApplyLightingEffectInteractorImpl$execute$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<ExecuteLightingEffectResponse>>, Object> {
    final /* synthetic */ String $context;
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ LightState $lightState;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ApplyLightingEffectInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplyLightingEffectInteractorImpl$execute$2(LightState lightState, ApplyLightingEffectInteractorImpl applyLightingEffectInteractorImpl, DeviceContext deviceContext, String str, kotlin.coroutines.c<? super ApplyLightingEffectInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.$lightState = lightState;
        this.this$0 = applyLightingEffectInteractorImpl;
        this.$deviceContext = deviceContext;
        this.$context = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ApplyLightingEffectInteractorImpl$execute$2(this.$lightState, this.this$0, this.$deviceContext, this.$context, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.ApplyLightingEffectInteractorImpl$execute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<ExecuteLightingEffectResponse>> cVar) {
        return ((ApplyLightingEffectInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
