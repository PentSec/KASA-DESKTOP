package yg;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.smartdimmer.lightsensor.LightSensorParameters;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.GetCurrentAmbianceRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetCurrentAmbianceResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetBrightnessLevelRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorDarkIndexRequest;

/* JADX INFO: compiled from: LightSensorAmbiancePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<yg.b> implements yg.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f93334d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f93335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f93336c;

    /* JADX INFO: compiled from: LightSensorAmbiancePresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8() && td0.c.c(iOTResponse, GetLightSensorConfigResponse.class)) {
                GetLightSensorConfigResponse getLightSensorConfigResponse = (GetLightSensorConfigResponse) iOTResponse.getData();
                r.a(c.f93334d, JsonUtils.p(getLightSensorConfigResponse));
                c.this.B8().T9(LightSensorParameters.createFrom(getLightSensorConfigResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(c.f93334d, JsonUtils.p(strK));
                c.this.B8().e6(strK, 0);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            if (c.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(c.f93334d, JsonUtils.p(strK));
                c.this.B8().e6(strK, 0);
            }
        }
    }

    /* JADX INFO: compiled from: LightSensorAmbiancePresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8() && td0.c.c(iOTResponse, GetCurrentAmbianceResponse.class)) {
                GetCurrentAmbianceResponse getCurrentAmbianceResponse = (GetCurrentAmbianceResponse) iOTResponse.getData();
                r.a(c.f93334d, JsonUtils.p(getCurrentAmbianceResponse));
                c.this.B8().od(getCurrentAmbianceResponse.getValue().intValue());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(c.f93334d, JsonUtils.p(strK));
                c.this.B8().e6(strK, 1);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            if (c.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(c.f93334d, JsonUtils.p(strK));
                c.this.B8().e6(strK, 1);
            }
        }
    }

    /* JADX INFO: renamed from: yg.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LightSensorAmbiancePresenter.java */
    class C0815c extends com.tplink.hellotp.util.c {
        C0815c(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(c.f93334d, JsonUtils.p(strK));
                c.this.B8().e6(strK, 2);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            if (c.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(c.f93334d, JsonUtils.p(strK));
                c.this.B8().e6(strK, 2);
            }
        }
    }

    /* JADX INFO: compiled from: LightSensorAmbiancePresenter.java */
    class d extends com.tplink.hellotp.util.c {
        d(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(c.f93334d, JsonUtils.p(strK));
                c.this.B8().e6(strK, 2);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            if (c.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(c.f93334d, JsonUtils.p(strK));
                c.this.B8().e6(strK, 2);
            }
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f93335b = aVar;
        this.f93336c = deviceContext;
    }

    @Nullable
    private AbstractSmartDevice E8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext);
        } catch (Exception e11) {
            r.c(f93334d, "Failed to resolve device", e11);
            return null;
        }
    }

    private void F8(int i11, int i12) {
        IOTContext iOTContextI = td0.c.i(this.f93335b, this.f93336c);
        SetBrightnessLevelRequest setBrightnessLevelRequest = new SetBrightnessLevelRequest();
        setBrightnessLevelRequest.setIndex(Integer.valueOf(i11));
        setBrightnessLevelRequest.setValue(Integer.valueOf(i12));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setBrightnessLevelRequest).withIotContext(iOTContextI).build();
        AbstractSmartDevice abstractSmartDeviceE8 = E8(this.f93336c);
        if (abstractSmartDeviceE8 == null) {
            return;
        }
        abstractSmartDeviceE8.invoke(iOTRequestBuild, new C0815c(new b.C0358b().j(td0.c.o(this.f93335b)).g(this.f93336c).f()));
    }

    private void G8(int i11) {
        IOTContext iOTContextI = td0.c.i(this.f93335b, this.f93336c);
        SetLightSensorDarkIndexRequest setLightSensorDarkIndexRequest = new SetLightSensorDarkIndexRequest();
        setLightSensorDarkIndexRequest.setDarkIndex(Integer.valueOf(i11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setLightSensorDarkIndexRequest).withIotContext(iOTContextI).build();
        AbstractSmartDevice abstractSmartDeviceE8 = E8(this.f93336c);
        if (abstractSmartDeviceE8 == null) {
            return;
        }
        abstractSmartDeviceE8.invoke(iOTRequestBuild, new d(new b.C0358b().j(td0.c.o(this.f93335b)).g(this.f93336c).f()));
    }

    @Override // yg.a
    public void I() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetLightSensorConfigRequest()).withIotContext(td0.c.i(this.f93335b, this.f93336c)).build();
        AbstractSmartDevice abstractSmartDeviceE8 = E8(this.f93336c);
        if (abstractSmartDeviceE8 == null) {
            return;
        }
        abstractSmartDeviceE8.invoke(iOTRequestBuild, new a(new b.C0358b().j(td0.c.o(this.f93335b)).g(this.f93336c).f()));
    }

    @Override // yg.a
    public void f8() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetCurrentAmbianceRequest()).withIotContext(td0.c.i(this.f93335b, this.f93336c)).build();
        AbstractSmartDevice abstractSmartDeviceE8 = E8(this.f93336c);
        if (abstractSmartDeviceE8 == null) {
            return;
        }
        abstractSmartDeviceE8.invoke(iOTRequestBuild, new b(new b.C0358b().j(td0.c.o(this.f93335b)).g(this.f93336c).f()));
    }

    @Override // yg.a
    public void l4(int i11, int i12) {
        F8(i11, i12);
        G8(i11);
    }
}
