package qg;

import android.util.Log;
import com.tplink.hellotp.util.b;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.GetPreferredStateRequest;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.r;

/* JADX INFO: compiled from: SmartBulbDefaultStatesPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0011B\u000f\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lqg/f;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lqg/e;", "Lqg/d;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/UserContext;", "userContext", "Lpf0/j;", "B5", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "appExecutor", "<init>", "(Ljava/util/concurrent/Executor;)V", "c", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f87136d = f.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Executor appExecutor;

    /* JADX INFO: compiled from: SmartBulbDefaultStatesPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"qg/f$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "p0", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f87138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f87139e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, f fVar) {
            super(bVar);
            this.f87138d = deviceContext;
            this.f87139e = fVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            Log.d(f.f87136d, "onComplete");
            if (td0.c.c(iOTResponse, vd0.c.class)) {
                Object data = iOTResponse != null ? iOTResponse.getData() : null;
                kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplink.sdk_shim.iot.multicommand.MultiCommandResponse");
                vd0.c cVar = (vd0.c) data;
                GetPreferredStateResponse getPreferredStateResponse = (GetPreferredStateResponse) vd0.d.b(cVar, "getPreferredState");
                GetDefaultBehaviorResponse getDefaultBehaviorResponse = (GetDefaultBehaviorResponse) vd0.d.b(cVar, "getDefaultBehavior");
                DeviceState deviceState = this.f87138d.getDeviceState();
                kotlin.jvm.internal.j.f(deviceState, "null cannot be cast to non-null type com.tplinkra.iot.devices.light.impl.LightDeviceState");
                LightDeviceState lightDeviceState = (LightDeviceState) deviceState;
                lightDeviceState.setPreferredState(getPreferredStateResponse != null ? getPreferredStateResponse.getPreferredStates() : null);
                lightDeviceState.setDefaultLightStateApp(getDefaultBehaviorResponse != null ? getDefaultBehaviorResponse.getSoftOn() : null);
                lightDeviceState.setDefaultLightStatePower(getDefaultBehaviorResponse != null ? getDefaultBehaviorResponse.getHardOn() : null);
                lightDeviceState.setDefaultRePowerState(getDefaultBehaviorResponse != null ? getDefaultBehaviorResponse.getRePowerState() : null);
                e eVarB8 = this.f87139e.B8();
                if (eVarB8 != null) {
                    eVarB8.i9(this.f87138d);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            Log.d(f.f87136d, "onException");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            Log.d(f.f87136d, "onFailed");
        }
    }

    public f(Executor appExecutor) {
        kotlin.jvm.internal.j.h(appExecutor, "appExecutor");
        this.appExecutor = appExecutor;
    }

    @Override // qg.d
    public void B5(DeviceContext deviceContext, UserContext userContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(userContext, "userContext");
        Log.d(f87136d, "loadDefaultStates");
        List<Request> listL = r.l(new GetPreferredStateRequest(), new GetDefaultBehaviorRequest());
        vd0.b bVar = new vd0.b();
        bVar.b(listL);
        new vd0.a(this.appExecutor).d(IOTRequest.builder().withIotContext(new IOTContextImpl(userContext, deviceContext)).withRequest(bVar).build(), new b(new b.C0358b().g(deviceContext).j(userContext).i(Boolean.FALSE).f(), deviceContext, this));
    }
}
