package com.tplink.hellotp.domain.device.common;

import com.tplink.hellotp.domain.device.authentication.a;
import com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: AuthenticatingIOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u00020\u0004H\u008a@"}, d2 = {"Lcom/tplinkra/iot/common/Request;", "REQ", "Lcom/tplinkra/iot/common/Response;", "RES", "Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor$invokeByDeviceCompat$1$onFinish$1", f = "AuthenticatingIOTDeviceInteractor.kt", l = {79}, m = "invokeSuspend")
final class AuthenticatingIOTDeviceInteractor$invokeByDeviceCompat$1$onFinish$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ IOTRequest<REQ> $iotRequest;
    final /* synthetic */ IOTResponse<?> $iotResponse;
    final /* synthetic */ AndroidResponseHandler $responseHandler;
    int label;
    final /* synthetic */ AuthenticatingIOTDeviceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticatingIOTDeviceInteractor$invokeByDeviceCompat$1$onFinish$1(AuthenticatingIOTDeviceInteractor authenticatingIOTDeviceInteractor, IOTRequest<REQ> iOTRequest, IOTResponse<?> iOTResponse, AndroidResponseHandler androidResponseHandler, kotlin.coroutines.c<? super AuthenticatingIOTDeviceInteractor$invokeByDeviceCompat$1$onFinish$1> cVar) {
        super(2, cVar);
        this.this$0 = authenticatingIOTDeviceInteractor;
        this.$iotRequest = iOTRequest;
        this.$iotResponse = iOTResponse;
        this.$responseHandler = androidResponseHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new AuthenticatingIOTDeviceInteractor$invokeByDeviceCompat$1$onFinish$1(this.this$0, this.$iotRequest, this.$iotResponse, this.$responseHandler, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            AuthenticatingIOTDeviceInteractor authenticatingIOTDeviceInteractor = this.this$0;
            IOTRequest<REQ> iOTRequest = this.$iotRequest;
            IOTResponse<?> iOTResponse = this.$iotResponse;
            kotlin.jvm.internal.j.f(iOTResponse, "null cannot be cast to non-null type com.tplinkra.iot.IOTResponse<RES of com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor.invokeByDeviceCompat>");
            if (!authenticatingIOTDeviceInteractor.U0(iOTRequest, iOTResponse)) {
                td0.c.f(this.$iotResponse, this.$responseHandler);
                return j.f86523a;
            }
            com.tplink.hellotp.domain.device.authentication.a aVar = this.this$0.setDeviceLocalPasswordInteractor;
            DeviceContextImpl deviceContext = this.$iotRequest.getIotContext().getDeviceContext();
            kotlin.jvm.internal.j.g(deviceContext, "iotRequest.iotContext.deviceContext");
            this.label = 1;
            obj = a.b.a(aVar, deviceContext, null, this, 2, null);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        IOTResponse iOTResponse2 = (IOTResponse) obj;
        if (td0.c.q(iOTResponse2)) {
            this.this$0.core.K0(this.$iotRequest, this.$responseHandler);
        } else {
            AuthenticatingIOTDeviceInteractor.Companion companion = AuthenticatingIOTDeviceInteractor.INSTANCE;
            r.g(companion.a(), iOTResponse2.getMsg());
            r.g(companion.a(), r.d(iOTResponse2.getException()));
            td0.c.f(this.$iotResponse, this.$responseHandler);
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((AuthenticatingIOTDeviceInteractor$invokeByDeviceCompat$1$onFinish$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
