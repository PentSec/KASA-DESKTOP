package com.tplink.hellotp.domain.device.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: AuthenticatingIOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor", f = "AuthenticatingIOTDeviceInteractor.kt", l = {49, 53, 60}, m = "invokeByDeviceSynchronously")
final class AuthenticatingIOTDeviceInteractor$invokeByDeviceSynchronously$1<REQ extends Request, RES extends Response> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthenticatingIOTDeviceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticatingIOTDeviceInteractor$invokeByDeviceSynchronously$1(AuthenticatingIOTDeviceInteractor authenticatingIOTDeviceInteractor, kotlin.coroutines.c<? super AuthenticatingIOTDeviceInteractor$invokeByDeviceSynchronously$1> cVar) {
        super(cVar);
        this.this$0 = authenticatingIOTDeviceInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.p(null, null, this);
    }
}
