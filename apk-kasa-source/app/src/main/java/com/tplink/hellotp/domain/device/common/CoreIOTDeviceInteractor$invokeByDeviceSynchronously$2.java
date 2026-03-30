package com.tplink.hellotp.domain.device.common;

import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.ServiceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: Add missing generic type declarations: [RES] */
/* JADX INFO: compiled from: CoreIOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00018\u00018\u0001 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00018\u00018\u0001\u0018\u00010\u00050\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u00020\u0004H\u008a@"}, d2 = {"Lcom/tplinkra/iot/common/Request;", "REQ", "Lcom/tplinkra/iot/common/Response;", "RES", "Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDeviceSynchronously$2", f = "CoreIOTDeviceInteractor.kt", l = {57}, m = "invokeSuspend")
final class CoreIOTDeviceInteractor$invokeByDeviceSynchronously$2<RES> extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<RES>>, Object> {
    final /* synthetic */ IOTRequest<REQ> $iotRequest;
    final /* synthetic */ AndroidResponseHandler $responseHandlerToForward;
    Object L$0;
    int label;
    final /* synthetic */ CoreIOTDeviceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreIOTDeviceInteractor$invokeByDeviceSynchronously$2(CoreIOTDeviceInteractor coreIOTDeviceInteractor, IOTRequest<REQ> iOTRequest, AndroidResponseHandler androidResponseHandler, kotlin.coroutines.c<? super CoreIOTDeviceInteractor$invokeByDeviceSynchronously$2> cVar) {
        super(2, cVar);
        this.this$0 = coreIOTDeviceInteractor;
        this.$iotRequest = iOTRequest;
        this.$responseHandlerToForward = androidResponseHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CoreIOTDeviceInteractor$invokeByDeviceSynchronously$2(this.this$0, this.$iotRequest, this.$responseHandlerToForward, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        mo.b bVar;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            mo.b bVar2 = new mo.b();
            CoreIOTDeviceInteractor coreIOTDeviceInteractor = this.this$0;
            ServiceContext serviceContext = this.$iotRequest;
            this.L$0 = bVar2;
            this.label = 1;
            if (coreIOTDeviceInteractor.P0(serviceContext, bVar2, this) == objD) {
                return objD;
            }
            bVar = bVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (mo.b) this.L$0;
            g.b(obj);
        }
        IOTResponse iOTResponseK = bVar.k();
        AndroidResponseHandler androidResponseHandler = this.$responseHandlerToForward;
        if (androidResponseHandler != null) {
            bVar.m(iOTResponseK, androidResponseHandler);
        }
        return iOTResponseK;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<RES>> cVar) {
        return ((CoreIOTDeviceInteractor$invokeByDeviceSynchronously$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
