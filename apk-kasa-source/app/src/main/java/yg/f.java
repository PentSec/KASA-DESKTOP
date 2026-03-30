package yg;

import android.content.Context;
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
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorEnableRequest;

/* JADX INFO: compiled from: LightSensorPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f93341e = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f93342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f93343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f93344d;

    /* JADX INFO: compiled from: LightSensorPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (f.this.C8() && td0.c.c(iOTResponse, GetLightSensorConfigResponse.class)) {
                GetLightSensorConfigResponse getLightSensorConfigResponse = (GetLightSensorConfigResponse) iOTResponse.getData();
                r.a(f.f93341e, JsonUtils.p(getLightSensorConfigResponse));
                f.this.B8().Yg(LightSensorParameters.createFrom(getLightSensorConfigResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (f.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(f.f93341e, JsonUtils.p(strK));
                f.this.B8().a(strK);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            if (f.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(f.f93341e, JsonUtils.p(strK));
                f.this.B8().a(strK);
            }
        }
    }

    /* JADX INFO: compiled from: LightSensorPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f93346d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f93346d = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (f.this.C8()) {
                f.this.B8().g0(this.f93346d);
            }
            if (this.f93346d) {
                return;
            }
            ie.b.c(f.this.f93344d).d("TAG_SMART_MODE_SENSOR_NEED_DETAIL_INDICATOR" + f.this.f93343c.getDeviceId(), false);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (f.this.C8()) {
                f.this.B8().g0(!this.f93346d);
                f.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            if (f.this.C8()) {
                f.this.B8().g0(!this.f93346d);
                f.this.B8().a(td0.c.k(iOTResponse));
            }
        }
    }

    public f(zd0.a aVar, DeviceContext deviceContext, Context context) {
        this.f93342b = aVar;
        this.f93343c = deviceContext;
        this.f93344d = context;
    }

    @Nullable
    private AbstractSmartDevice G8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext);
        } catch (Exception e11) {
            r.c(f93341e, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // yg.d
    public void I() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetLightSensorConfigRequest()).withIotContext(td0.c.i(this.f93342b, this.f93343c)).build();
        AbstractSmartDevice abstractSmartDeviceG8 = G8(this.f93343c);
        if (abstractSmartDeviceG8 == null) {
            return;
        }
        abstractSmartDeviceG8.invoke(iOTRequestBuild, new a(new b.C0358b().j(td0.c.o(this.f93342b)).g(this.f93343c).f()));
    }

    @Override // yg.d
    public void N6(boolean z11) {
        IOTContext iOTContextI = td0.c.i(this.f93342b, this.f93343c);
        SetLightSensorEnableRequest setLightSensorEnableRequest = new SetLightSensorEnableRequest();
        setLightSensorEnableRequest.setEnable(Integer.valueOf(z11 ? 1 : 0));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setLightSensorEnableRequest).withIotContext(iOTContextI).build();
        AbstractSmartDevice abstractSmartDeviceG8 = G8(this.f93343c);
        if (abstractSmartDeviceG8 == null) {
            return;
        }
        abstractSmartDeviceG8.invoke(iOTRequestBuild, new b(new b.C0358b().j(td0.c.o(this.f93342b)).g(this.f93343c).f(), z11));
    }
}
