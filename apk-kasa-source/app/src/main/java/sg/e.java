package sg;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterResponse;

/* JADX INFO: compiled from: CustomActionEntrancePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends com.tplink.hellotp.ui.mvp.a<d> implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88926d = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f88927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f88928c;

    /* JADX INFO: compiled from: CustomActionEntrancePresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (!td0.c.c(iOTResponse, GetDefaultBehaviorResponse.class)) {
                if (e.this.C8()) {
                    e.this.B8().W0(false);
                }
            } else if (e.this.C8()) {
                e.this.B8().u1(com.tplink.hellotp.features.devicesettings.smartdimmer.a.a((GetDefaultBehaviorResponse) iOTResponse.getData()));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(e.f88926d, Log.getStackTraceString(iOTResponse.getException()));
            if (e.this.C8()) {
                e.this.B8().K0(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(e.f88926d, "Could not get dimmer parameters");
            if (e.this.C8()) {
                e.this.B8().K0(td0.c.k(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: CustomActionEntrancePresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (!td0.c.c(iOTResponse, GetDimmerParameterResponse.class)) {
                if (e.this.C8()) {
                    e.this.B8().W0(false);
                }
            } else if (e.this.C8()) {
                e.this.B8().f0(com.tplink.hellotp.features.devicesettings.smartdimmer.b.a((GetDimmerParameterResponse) iOTResponse.getData()));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(e.f88926d, Log.getStackTraceString(iOTResponse.getException()));
            if (e.this.C8()) {
                e.this.B8().W0(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(e.f88926d, "Could not get dimmer parameters");
            if (e.this.C8()) {
                e.this.B8().W0(false);
            }
        }
    }

    public e(zd0.a aVar, DeviceContext deviceContext) {
        this.f88927b = aVar;
        this.f88928c = deviceContext;
    }

    @Override // sg.c
    public void F(DeviceContext deviceContext) {
        IOTContext iOTContextI = td0.c.i(this.f88927b, deviceContext);
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(new IOTRequest.RequestBuilder().withIotContext(iOTContextI).withRequest(new GetDimmerParameterRequest()).build(), new b());
        } catch (Exception e11) {
            r.b(f88926d, Log.getStackTraceString(e11));
        }
    }

    @Override // sg.c
    public void u(DeviceContext deviceContext) {
        IOTContext iOTContextI = td0.c.i(this.f88927b, deviceContext);
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(new IOTRequest.RequestBuilder().withIotContext(iOTContextI).withRequest(new GetDefaultBehaviorRequest()).build(), new a());
        } catch (Exception e11) {
            r.b(f88926d, Log.getStackTraceString(e11));
        }
    }
}
