package com.tplink.hellotp.domain.device.common;

import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.ServiceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CoreIOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u00020\u0004H\u008a@"}, d2 = {"Lcom/tplinkra/iot/common/Request;", "REQ", "Lcom/tplinkra/iot/common/Response;", "RES", "Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor$invokeByDeviceCompat$1", f = "CoreIOTDeviceInteractor.kt", l = {66}, m = "invokeSuspend")
final class CoreIOTDeviceInteractor$invokeByDeviceCompat$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ IOTRequest<REQ> $iotRequest;
    final /* synthetic */ AndroidResponseHandler $responseHandler;
    int label;
    final /* synthetic */ CoreIOTDeviceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreIOTDeviceInteractor$invokeByDeviceCompat$1(CoreIOTDeviceInteractor coreIOTDeviceInteractor, IOTRequest<REQ> iOTRequest, AndroidResponseHandler androidResponseHandler, kotlin.coroutines.c<? super CoreIOTDeviceInteractor$invokeByDeviceCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = coreIOTDeviceInteractor;
        this.$iotRequest = iOTRequest;
        this.$responseHandler = androidResponseHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CoreIOTDeviceInteractor$invokeByDeviceCompat$1(this.this$0, this.$iotRequest, this.$responseHandler, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            CoreIOTDeviceInteractor coreIOTDeviceInteractor = this.this$0;
            ServiceContext serviceContext = this.$iotRequest;
            AndroidResponseHandler androidResponseHandler = this.$responseHandler;
            this.label = 1;
            if (coreIOTDeviceInteractor.P0(serviceContext, androidResponseHandler, this) == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CoreIOTDeviceInteractor$invokeByDeviceCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
