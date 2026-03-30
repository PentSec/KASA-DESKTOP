package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SmartControlAndSensorStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartModeState;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionState$2", f = "SmartControlAndSensorStateInteractor.kt", l = {99, 101, 103}, m = "invokeSuspend")
final class SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionState$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super SmartModeState>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SmartControlAndSensorStateInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionState$2(SmartControlAndSensorStateInteractorImpl smartControlAndSensorStateInteractorImpl, DeviceContext deviceContext, kotlin.coroutines.c<? super SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionState$2> cVar) {
        super(2, cVar);
        this.this$0 = smartControlAndSensorStateInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionState$2(this.this$0, this.$deviceContext, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r6.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L31
            if (r1 == r4) goto L2d
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            java.lang.Object r0 = r6.L$1
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            java.lang.Object r1 = r6.L$0
            com.tplinkra.iot.devices.smartplug.impl.model.SmartMode r1 = (com.tplinkra.iot.devices.smartplug.impl.model.SmartMode) r1
            pf0.g.b(r7)
            goto L6a
        L1d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L25:
            java.lang.Object r1 = r6.L$0
            com.tplinkra.iot.devices.smartplug.impl.model.SmartMode r1 = (com.tplinkra.iot.devices.smartplug.impl.model.SmartMode) r1
            pf0.g.b(r7)
            goto L55
        L2d:
            pf0.g.b(r7)
            goto L41
        L31:
            pf0.g.b(r7)
            com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl r7 = r6.this$0
            com.tplinkra.iot.devices.DeviceContext r1 = r6.$deviceContext
            r6.label = r4
            java.lang.Object r7 = r7.S0(r1, r6)
            if (r7 != r0) goto L41
            return r0
        L41:
            com.tplinkra.iot.devices.smartplug.impl.model.SmartMode r7 = (com.tplinkra.iot.devices.smartplug.impl.model.SmartMode) r7
            com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl r1 = r6.this$0
            com.tplinkra.iot.devices.DeviceContext r4 = r6.$deviceContext
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r1 = r1.R0(r4, r6)
            if (r1 != r0) goto L52
            return r0
        L52:
            r5 = r1
            r1 = r7
            r7 = r5
        L55:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl r3 = r6.this$0
            com.tplinkra.iot.devices.DeviceContext r4 = r6.$deviceContext
            r6.L$0 = r1
            r6.L$1 = r7
            r6.label = r2
            java.lang.Object r2 = r3.Q0(r4, r6)
            if (r2 != r0) goto L68
            return r0
        L68:
            r0 = r7
            r7 = r2
        L6a:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartModeState r2 = new com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartModeState
            r2.<init>(r1, r0, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionState$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super SmartModeState> cVar) {
        return ((SmartControlAndSensorStateInteractorImpl$getSmartModeAndMotionState$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
