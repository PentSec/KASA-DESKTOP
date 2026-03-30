package hd;

import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import hd.b;

/* JADX INFO: compiled from: SmartPlugCommonDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c<P extends hd.b> extends e<P> implements hd.a<P> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f77230f = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f77231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AppManager f77232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ql.a f77233e = new ql.a();

    /* JADX INFO: compiled from: SmartPlugCommonDetailPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f77234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f77235e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, boolean z11) {
            super(bVar);
            this.f77234d = deviceContext;
            this.f77235e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            c.this.G8(this.f77234d, this.f77235e);
            if (c.this.C8()) {
                ((hd.b) c.this.B8()).K1(this.f77235e, false, true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f77230f, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                ((hd.b) c.this.B8()).l(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f77230f, "Could not set relay state");
            if (c.this.C8()) {
                if (he.a.e(iOTResponse)) {
                    ((hd.b) c.this.B8()).N6();
                } else {
                    ((hd.b) c.this.B8()).l(iOTResponse);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c.this.F8(this.f77234d, this.f77235e, iOTResponse);
            if (td0.c.q(iOTResponse) || !c.this.C8()) {
                return;
            }
            ((hd.b) c.this.B8()).K1(false, false, false);
        }
    }

    /* JADX INFO: compiled from: SmartPlugCommonDetailPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f77237d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f77237d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, GetDeviceContextResponse.class)) {
                DeviceContext deviceContext = ((GetDeviceContextResponse) iOTResponse.getData()).getDeviceContext();
                if (c.this.C8()) {
                    DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f77237d;
                    deviceContextImpl.mergeFrom((DeviceContextImpl) deviceContext);
                    ((hd.b) c.this.B8()).E1(deviceContextImpl);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f77230f, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f77230f, "Could not update device context");
        }
    }

    public c(zd0.a aVar, AppManager appManager) {
        this.f77231c = aVar;
        this.f77232d = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(DeviceContext deviceContext, boolean z11, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, "setRelayState").c("value", z11 ? 1 : 0).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", "device_detail").g(AnalyticsUtil.a(deviceContext)).h());
    }

    protected void G8(DeviceContext deviceContext, boolean z11) {
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.e(deviceContext, SmartPlugDeviceState.class);
        if (smartPlugDeviceState == null) {
            return;
        }
        smartPlugDeviceState.setRelayState(Integer.valueOf(z11 ? 1 : 0));
        this.f77232d.i0(deviceContext);
    }

    @Override // hd.a
    public void W4(DeviceContext deviceContext) {
        GetDeviceContextRequest getDeviceContextRequest = new GetDeviceContextRequest();
        IOTContext iOTContextI = td0.c.i(this.f77231c, deviceContext);
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))).invoke(new IOTRequest(iOTContextI, getDeviceContextRequest), new b(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext));
        } catch (Exception e11) {
            r.b(f77230f, Log.getStackTraceString(e11));
        }
    }

    @Override // hd.a
    public void p(DeviceContext deviceContext, boolean z11) {
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z11 ? 1 : 0));
        IOTContext iOTContextI = td0.c.i(this.f77231c, deviceContext);
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))).invoke(new IOTRequest(iOTContextI, setRelayStateRequest), new a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext, z11));
        } catch (Exception e11) {
            r.b(f77230f, Log.getStackTraceString(e11));
        }
    }
}
