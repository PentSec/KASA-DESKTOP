package uf;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeResponse;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;
import com.tplinkra.iot.devices.camera.impl.SetPowerSaveModeRequest;

/* JADX INFO: compiled from: PowerSaveModePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<uf.b> implements uf.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f90776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f90777c;

    /* JADX INFO: compiled from: PowerSaveModePresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, GetPowerSaveModeResponse.class)) {
                GetPowerSaveModeResponse getPowerSaveModeResponse = (GetPowerSaveModeResponse) iOTResponse.getData();
                if (c.this.C8()) {
                    c.this.B8().of(getPowerSaveModeResponse.getDevicePowerSaveModeSetting());
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            String strJ = td0.c.j(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().a(strJ);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            String strK = td0.c.k(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().a(strK);
            }
        }
    }

    /* JADX INFO: compiled from: PowerSaveModePresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ PowerSaveModeType f90779d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, PowerSaveModeType powerSaveModeType) {
            super(bVar);
            this.f90779d = powerSaveModeType;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            String strJ = td0.c.j(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().a(strJ);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            String strK = td0.c.k(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().a(strK);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c cVar = c.this;
            cVar.G8(cVar.f90777c, this.f90779d.getValue(), iOTResponse);
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f90776b = aVar;
        this.f90777c = deviceContext;
    }

    private com.tplink.hellotp.util.b F8(DeviceContext deviceContext, UserContext userContext) {
        return new b.C0358b().j(userContext).g(deviceContext).i(Boolean.TRUE).f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(DeviceContext deviceContext, String str, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractCamera.setPowerSaveMode).e("value", str).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", "device_settings").g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // uf.a
    public void S2(PowerSaveModeType powerSaveModeType) {
        SetPowerSaveModeRequest setPowerSaveModeRequest = new SetPowerSaveModeRequest();
        setPowerSaveModeRequest.setPowerSaveModeType(powerSaveModeType);
        UserContext userContextO = td0.c.o(this.f90776b);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setPowerSaveModeRequest).withUserContext(userContextO).withDeviceContext(this.f90777c).build();
        AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) td0.c.r(this.f90777c, iOTRequestBuild);
        if (abstractSmartDevice == null) {
            return;
        }
        abstractSmartDevice.invoke(iOTRequestBuild, new b(F8(this.f90777c, userContextO), powerSaveModeType));
    }

    @Override // uf.a
    public void g5() {
        UserContext userContextO = td0.c.o(this.f90776b);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetPowerSaveModeRequest()).withUserContext(userContextO).withDeviceContext(this.f90777c).build();
        AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) td0.c.r(this.f90777c, iOTRequestBuild);
        if (abstractSmartDevice == null) {
            return;
        }
        abstractSmartDevice.invoke(iOTRequestBuild, new a(F8(this.f90777c, userContextO)));
    }
}
