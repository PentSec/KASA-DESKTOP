package com.tplink.hellotp.domain.device.common;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: GetDeviceContextInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/common/GetDeviceContextResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.device.common.GetDeviceContextInteractorImpl$executeCompat$1", f = "GetDeviceContextInteractor.kt", l = {73}, m = "invokeSuspend")
final class GetDeviceContextInteractorImpl$executeCompat$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<GetDeviceContextResponse>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $updateValueInStorage;
    int label;
    final /* synthetic */ GetDeviceContextInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetDeviceContextInteractorImpl$executeCompat$1(GetDeviceContextInteractorImpl getDeviceContextInteractorImpl, DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super GetDeviceContextInteractorImpl$executeCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = getDeviceContextInteractorImpl;
        this.$deviceContext = deviceContext;
        this.$updateValueInStorage = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new GetDeviceContextInteractorImpl$executeCompat$1(this.this$0, this.$deviceContext, this.$updateValueInStorage, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            GetDeviceContextInteractorImpl getDeviceContextInteractorImpl = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            boolean z11 = this.$updateValueInStorage;
            this.label = 1;
            obj = getDeviceContextInteractorImpl.e(deviceContext, z11, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<GetDeviceContextResponse>> cVar) {
        return ((GetDeviceContextInteractorImpl$executeCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
