package com.tplink.hellotp.domain.device.common;

import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.util.IOTUtils;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: GetDeviceContextInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/common/GetDeviceContextResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.device.common.GetDeviceContextInteractorImpl$execute$2", f = "GetDeviceContextInteractor.kt", l = {53}, m = "invokeSuspend")
final class GetDeviceContextInteractorImpl$execute$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<GetDeviceContextResponse>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $updateValueInStorage;
    Object L$0;
    int label;
    final /* synthetic */ GetDeviceContextInteractorImpl this$0;

    /* JADX INFO: compiled from: GetDeviceContextInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/device/common/GetDeviceContextInteractorImpl$execute$2$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetDeviceContextInteractorImpl$execute$2(GetDeviceContextInteractorImpl getDeviceContextInteractorImpl, DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super GetDeviceContextInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.this$0 = getDeviceContextInteractorImpl;
        this.$deviceContext = deviceContext;
        this.$updateValueInStorage = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new GetDeviceContextInteractorImpl$execute$2(this.this$0, this.$deviceContext, this.$updateValueInStorage, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IOTRequest iOTRequest;
        Exception e11;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            IOTRequest iOTRequestS0 = this.this$0.S0(this.$deviceContext);
            try {
                a aVar = new a(new b.C0358b().g(this.$deviceContext).j(iOTRequestS0.getIotContext().getUserContext()).i(kotlin.coroutines.jvm.internal.a.a(false)).f());
                GetDeviceContextInteractorImpl getDeviceContextInteractorImpl = this.this$0;
                this.L$0 = iOTRequestS0;
                this.label = 1;
                Object objP = getDeviceContextInteractorImpl.p(iOTRequestS0, aVar, this);
                if (objP == objD) {
                    return objD;
                }
                iOTRequest = iOTRequestS0;
                obj = objP;
            } catch (Exception e12) {
                iOTRequest = iOTRequestS0;
                e11 = e12;
                r.b(GetDeviceContextInteractorImpl.INSTANCE.a(), r.d(e11));
                IOTResponse iOTResponseI = IOTUtils.I(iOTRequest, e11);
                iOTResponseI.setRequest(iOTRequest);
                kotlin.jvm.internal.j.g(iOTResponseI, "try {\n            val ap…    iotResponse\n        }");
                return iOTResponseI;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iOTRequest = (IOTRequest) this.L$0;
            try {
                g.b(obj);
            } catch (Exception e13) {
                e11 = e13;
                r.b(GetDeviceContextInteractorImpl.INSTANCE.a(), r.d(e11));
                IOTResponse iOTResponseI2 = IOTUtils.I(iOTRequest, e11);
                iOTResponseI2.setRequest(iOTRequest);
                kotlin.jvm.internal.j.g(iOTResponseI2, "try {\n            val ap…    iotResponse\n        }");
                return iOTResponseI2;
            }
        }
        IOTResponse iOTResponse = (IOTResponse) obj;
        if (this.$updateValueInStorage && td0.c.q(iOTResponse)) {
            this.this$0.appManager.i0(((GetDeviceContextResponse) iOTResponse.getData()).getDeviceContext());
        }
        return iOTResponse;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<GetDeviceContextResponse>> cVar) {
        return ((GetDeviceContextInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
