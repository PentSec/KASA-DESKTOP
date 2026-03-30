package com.tplink.hellotp.domain.device.light;

import com.tplink.hellotp.util.b;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.GetLightStateResponse;
import com.tplinkra.iot.util.IOTUtils;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: GetLightStateInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/devices/common/LightState;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.light.GetLightStateInteractorImpl$getLightStateFromDevice$2", f = "GetLightStateInteractor.kt", l = {104}, m = "invokeSuspend")
final class GetLightStateInteractorImpl$getLightStateFromDevice$2 extends SuspendLambda implements p<j0, c<? super LightState>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ GetLightStateInteractorImpl this$0;

    /* JADX INFO: compiled from: GetLightStateInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/device/light/GetLightStateInteractorImpl$getLightStateFromDevice$2$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetLightStateInteractorImpl$getLightStateFromDevice$2(GetLightStateInteractorImpl getLightStateInteractorImpl, DeviceContext deviceContext, c<? super GetLightStateInteractorImpl$getLightStateFromDevice$2> cVar) {
        super(2, cVar);
        this.this$0 = getLightStateInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new GetLightStateInteractorImpl$getLightStateFromDevice$2(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            IOTRequest iOTRequestV0 = this.this$0.V0(this.$deviceContext);
            a aVar = new a(new b.C0358b().g(this.$deviceContext).j(td0.c.o(this.this$0.appConfig)).i(kotlin.coroutines.jvm.internal.a.a(true)).f());
            GetLightStateInteractorImpl getLightStateInteractorImpl = this.this$0;
            this.label = 1;
            obj = getLightStateInteractorImpl.p(iOTRequestV0, aVar, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        IOTResponse iOTResponse = (IOTResponse) obj;
        if (IOTUtils.Q(iOTResponse)) {
            return ((GetLightStateResponse) iOTResponse.getData()).getState();
        }
        return null;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super LightState> cVar) {
        return ((GetLightStateInteractorImpl$getLightStateFromDevice$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
