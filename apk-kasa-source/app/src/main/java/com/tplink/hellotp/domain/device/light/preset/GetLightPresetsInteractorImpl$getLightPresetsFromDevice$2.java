package com.tplink.hellotp.domain.device.light.preset;

import com.tplink.hellotp.util.b;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetPreferredStateRequest;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.util.IOTUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: GetLightPresetsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0010\u0005\u001a(\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u0001 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "Lcom/tplinkra/iot/devices/common/LightState;", "kotlin.jvm.PlatformType", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.device.light.preset.GetLightPresetsInteractorImpl$getLightPresetsFromDevice$2", f = "GetLightPresetsInteractor.kt", l = {88}, m = "invokeSuspend")
final class GetLightPresetsInteractorImpl$getLightPresetsFromDevice$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super List<LightState>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ GetLightPresetsInteractorImpl this$0;

    /* JADX INFO: compiled from: GetLightPresetsInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/device/light/preset/GetLightPresetsInteractorImpl$getLightPresetsFromDevice$2$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetLightPresetsInteractorImpl$getLightPresetsFromDevice$2(GetLightPresetsInteractorImpl getLightPresetsInteractorImpl, DeviceContext deviceContext, kotlin.coroutines.c<? super GetLightPresetsInteractorImpl$getLightPresetsFromDevice$2> cVar) {
        super(2, cVar);
        this.this$0 = getLightPresetsInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new GetLightPresetsInteractorImpl$getLightPresetsFromDevice$2(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            GetPreferredStateRequest getPreferredStateRequest = new GetPreferredStateRequest();
            IOTContext iOTContextI = td0.c.i(this.this$0.appConfig, this.$deviceContext);
            IOTRequest iotRequest = IOTRequest.builder().request(getPreferredStateRequest).iotContext(iOTContextI).build();
            a aVar = new a(new b.C0358b().g(this.$deviceContext).j(iOTContextI.getUserContext()).i(kotlin.coroutines.jvm.internal.a.a(false)).f());
            GetLightPresetsInteractorImpl getLightPresetsInteractorImpl = this.this$0;
            kotlin.jvm.internal.j.g(iotRequest, "iotRequest");
            this.label = 1;
            obj = getLightPresetsInteractorImpl.p(iotRequest, aVar, this);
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
            return ((GetPreferredStateResponse) iOTResponse.getData()).getPreferredStates();
        }
        return null;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super List<LightState>> cVar) {
        return ((GetLightPresetsInteractorImpl$getLightPresetsFromDevice$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
