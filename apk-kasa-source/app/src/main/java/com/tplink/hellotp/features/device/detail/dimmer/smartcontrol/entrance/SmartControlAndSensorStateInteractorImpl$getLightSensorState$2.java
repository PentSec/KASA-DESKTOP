package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SmartControlAndSensorStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl$getLightSensorState$2", f = "SmartControlAndSensorStateInteractor.kt", l = {}, m = "invokeSuspend")
final class SmartControlAndSensorStateInteractorImpl$getLightSensorState$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super Boolean>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ SmartControlAndSensorStateInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartControlAndSensorStateInteractorImpl$getLightSensorState$2(SmartControlAndSensorStateInteractorImpl smartControlAndSensorStateInteractorImpl, DeviceContext deviceContext, kotlin.coroutines.c<? super SmartControlAndSensorStateInteractorImpl$getLightSensorState$2> cVar) {
        super(2, cVar);
        this.this$0 = smartControlAndSensorStateInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SmartControlAndSensorStateInteractorImpl$getLightSensorState$2(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<GetLightSensorConfigResponse.Dev> devs;
        GetLightSensorConfigResponse.Dev dev;
        Integer enable;
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(td0.c.i(this.this$0.appConfig, this.$deviceContext)).request(new GetLightSensorConfigRequest()).build();
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, this.$deviceContext);
        IOTResponse iOTResponseInvoke = smartDeviceM != null ? smartDeviceM.invoke(iOTRequestBuild) : null;
        if (!td0.c.c(iOTResponseInvoke, GetLightSensorConfigResponse.class)) {
            return null;
        }
        GetLightSensorConfigResponse getLightSensorConfigResponse = (GetLightSensorConfigResponse) (iOTResponseInvoke != null ? iOTResponseInvoke.getData() : null);
        boolean z11 = false;
        if (getLightSensorConfigResponse != null && (devs = getLightSensorConfigResponse.getDevs()) != null && (dev = devs.get(0)) != null && (enable = dev.getEnable()) != null && enable.intValue() == 1) {
            z11 = true;
        }
        return kotlin.coroutines.jvm.internal.a.a(z11);
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super Boolean> cVar) {
        return ((SmartControlAndSensorStateInteractorImpl$getLightSensorState$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
