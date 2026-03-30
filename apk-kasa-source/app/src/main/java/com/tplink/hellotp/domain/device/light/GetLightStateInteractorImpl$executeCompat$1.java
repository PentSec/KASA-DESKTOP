package com.tplink.hellotp.domain.device.light;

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
@d(c = "com.tplink.hellotp.domain.device.light.GetLightStateInteractorImpl$executeCompat$1", f = "GetLightStateInteractor.kt", l = {114}, m = "invokeSuspend")
final class GetLightStateInteractorImpl$executeCompat$1 extends SuspendLambda implements p<j0, c<? super LightState>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $fromStorage;
    int label;
    final /* synthetic */ GetLightStateInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetLightStateInteractorImpl$executeCompat$1(GetLightStateInteractorImpl getLightStateInteractorImpl, DeviceContext deviceContext, boolean z11, c<? super GetLightStateInteractorImpl$executeCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = getLightStateInteractorImpl;
        this.$deviceContext = deviceContext;
        this.$fromStorage = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new GetLightStateInteractorImpl$executeCompat$1(this.this$0, this.$deviceContext, this.$fromStorage, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            GetLightStateInteractorImpl getLightStateInteractorImpl = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            boolean z11 = this.$fromStorage;
            this.label = 1;
            obj = getLightStateInteractorImpl.e(deviceContext, z11, this);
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
        return ((GetLightStateInteractorImpl$executeCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
