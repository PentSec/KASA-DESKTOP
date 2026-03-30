package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SmartControlAndSensorStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartModeState;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionStateCompact$1", f = "SmartControlAndSensorStateInteractor.kt", l = {111}, m = "invokeSuspend")
final class SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionStateCompact$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super SmartModeState>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ SmartControlAndSensorStateInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionStateCompact$1(SmartControlAndSensorStateInteractorImpl smartControlAndSensorStateInteractorImpl, DeviceContext deviceContext, kotlin.coroutines.c<? super SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionStateCompact$1> cVar) {
        super(2, cVar);
        this.this$0 = smartControlAndSensorStateInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionStateCompact$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            SmartControlAndSensorStateInteractorImpl smartControlAndSensorStateInteractorImpl = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            this.label = 1;
            obj = smartControlAndSensorStateInteractorImpl.T0(deviceContext, this);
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
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super SmartModeState> cVar) {
        return ((SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionStateCompact$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
