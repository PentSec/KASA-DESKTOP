package com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks;

import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.smartplug.impl.AddWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.AddWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SmartModeBackgroundInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.SmartModeBackgroundInteractorImpl$setDefaultSmartMode$2", f = "SmartModeBackgroundInteractor.kt", l = {}, m = "invokeSuspend")
final class SmartModeBackgroundInteractorImpl$setDefaultSmartMode$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ SmartModeBackgroundInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartModeBackgroundInteractorImpl$setDefaultSmartMode$2(SmartModeBackgroundInteractorImpl smartModeBackgroundInteractorImpl, DeviceContext deviceContext, kotlin.coroutines.c<? super SmartModeBackgroundInteractorImpl$setDefaultSmartMode$2> cVar) {
        super(2, cVar);
        this.this$0 = smartModeBackgroundInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SmartModeBackgroundInteractorImpl$setDefaultSmartMode$2(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        IOTContext iOTContextI = td0.c.i(this.this$0.appConfig, this.$deviceContext);
        SmartMode smartModeC = oc.a.c();
        AddWeekdayRoutineRequest addWeekdayRoutineRequest = new AddWeekdayRoutineRequest();
        addWeekdayRoutineRequest.setSmartMode(smartModeC);
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(addWeekdayRoutineRequest).build();
        kotlin.jvm.internal.j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        SmartDevice smartDeviceR = td0.c.r(this.$deviceContext, iOTRequestBuild);
        if (smartDeviceR != null) {
            if (td0.c.c(smartDeviceR.invoke(iOTRequestBuild), AddWeekdayRoutineResponse.class)) {
                r.a("SmartModeBackgroundInteractorImpl", "createDefaultSmartMode onComplete");
            } else {
                r.a("SmartModeBackgroundInteractorImpl", "createDefaultSmartMode onFailed");
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((SmartModeBackgroundInteractorImpl$setDefaultSmartMode$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
