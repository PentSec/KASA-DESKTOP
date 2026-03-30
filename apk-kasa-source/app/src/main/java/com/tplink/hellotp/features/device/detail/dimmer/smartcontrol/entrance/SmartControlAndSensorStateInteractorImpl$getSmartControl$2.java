package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.smartplug.impl.GetWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SmartControlAndSensorStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl$getSmartControl$2", f = "SmartControlAndSensorStateInteractor.kt", l = {}, m = "invokeSuspend")
final class SmartControlAndSensorStateInteractorImpl$getSmartControl$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super SmartMode>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ SmartControlAndSensorStateInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartControlAndSensorStateInteractorImpl$getSmartControl$2(SmartControlAndSensorStateInteractorImpl smartControlAndSensorStateInteractorImpl, DeviceContext deviceContext, kotlin.coroutines.c<? super SmartControlAndSensorStateInteractorImpl$getSmartControl$2> cVar) {
        super(2, cVar);
        this.this$0 = smartControlAndSensorStateInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SmartControlAndSensorStateInteractorImpl$getSmartControl$2(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<SmartMode> smartModeList;
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        try {
            IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(td0.c.i(this.this$0.appConfig, this.$deviceContext)).request(new GetWeekdayRoutineRequest()).build();
            SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, this.$deviceContext);
            IOTResponse iOTResponseInvoke = smartDeviceM != null ? smartDeviceM.invoke(iOTRequestBuild) : null;
            if (td0.c.c(iOTResponseInvoke, GetWeekdayRoutineResponse.class)) {
                GetWeekdayRoutineResponse getWeekdayRoutineResponse = (GetWeekdayRoutineResponse) (iOTResponseInvoke != null ? iOTResponseInvoke.getData() : null);
                if (getWeekdayRoutineResponse != null && (smartModeList = getWeekdayRoutineResponse.getSmartModeList()) != null && smartModeList.size() != 0) {
                    return smartModeList.get(0);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super SmartMode> cVar) {
        return ((SmartControlAndSensorStateInteractorImpl$getSmartControl$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
