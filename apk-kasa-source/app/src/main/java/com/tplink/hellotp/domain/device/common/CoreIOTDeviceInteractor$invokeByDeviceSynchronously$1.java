package com.tplink.hellotp.domain.device.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: CoreIOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor", f = "CoreIOTDeviceInteractor.kt", l = {55}, m = "invokeByDeviceSynchronously")
final class CoreIOTDeviceInteractor$invokeByDeviceSynchronously$1<REQ extends Request, RES extends Response> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CoreIOTDeviceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreIOTDeviceInteractor$invokeByDeviceSynchronously$1(CoreIOTDeviceInteractor coreIOTDeviceInteractor, kotlin.coroutines.c<? super CoreIOTDeviceInteractor$invokeByDeviceSynchronously$1> cVar) {
        super(cVar);
        this.this$0 = coreIOTDeviceInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.p(null, null, this);
    }
}
