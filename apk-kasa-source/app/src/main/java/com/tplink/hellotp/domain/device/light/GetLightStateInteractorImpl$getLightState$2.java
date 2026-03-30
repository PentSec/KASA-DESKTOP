package com.tplink.hellotp.domain.device.light;

import ae.f;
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

/* JADX INFO: compiled from: GetLightStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/devices/common/LightState;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.light.GetLightStateInteractorImpl$getLightState$2", f = "GetLightStateInteractor.kt", l = {92}, m = "invokeSuspend")
final class GetLightStateInteractorImpl$getLightState$2 extends SuspendLambda implements p<j0, c<? super LightState>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $fromStorage;
    int label;
    final /* synthetic */ GetLightStateInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetLightStateInteractorImpl$getLightState$2(DeviceContext deviceContext, boolean z11, GetLightStateInteractorImpl getLightStateInteractorImpl, c<? super GetLightStateInteractorImpl$getLightState$2> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.$fromStorage = z11;
        this.this$0 = getLightStateInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new GetLightStateInteractorImpl$getLightState$2(this.$deviceContext, this.$fromStorage, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            LightState lightStateS = f.s(this.$deviceContext);
            if (this.$fromStorage) {
                return lightStateS;
            }
            GetLightStateInteractorImpl getLightStateInteractorImpl = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            this.label = 1;
            obj = getLightStateInteractorImpl.X0(deviceContext, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super LightState> cVar) {
        return ((GetLightStateInteractorImpl$getLightState$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
