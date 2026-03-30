package com.tplink.hellotp.domain.device.common;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.util.IOTUtils;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CoreIOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u00020\u0004H\u008a@"}, d2 = {"Lcom/tplinkra/iot/common/Request;", "REQ", "Lcom/tplinkra/iot/common/Response;", "RES", "Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDevice$2", f = "CoreIOTDeviceInteractor.kt", l = {}, m = "invokeSuspend")
final class CoreIOTDeviceInteractor$invokeByDevice$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ IOTRequest<REQ> $iotRequest;
    final /* synthetic */ AndroidResponseHandler $responseHandler;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreIOTDeviceInteractor$invokeByDevice$2(IOTRequest<REQ> iOTRequest, AndroidResponseHandler androidResponseHandler, kotlin.coroutines.c<? super CoreIOTDeviceInteractor$invokeByDevice$2> cVar) {
        super(2, cVar);
        this.$iotRequest = iOTRequest;
        this.$responseHandler = androidResponseHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CoreIOTDeviceInteractor$invokeByDevice$2(this.$iotRequest, this.$responseHandler, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        try {
            IOTRequest<REQ> iOTRequest = this.$iotRequest;
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequest, iOTRequest.getIotContext().getDeviceContext());
            if (smartDeviceResolve != null) {
                smartDeviceResolve.invoke(this.$iotRequest, this.$responseHandler);
            }
            return j.f86523a;
        } catch (UnknownDeviceException e11) {
            r.b(CoreIOTDeviceInteractor.INSTANCE.a(), Log.getStackTraceString(e11));
            this.$responseHandler.handle(IOTUtils.I(this.$iotRequest, e11));
            return j.f86523a;
        }
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CoreIOTDeviceInteractor$invokeByDevice$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
