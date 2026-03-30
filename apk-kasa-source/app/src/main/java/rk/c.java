package rk;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;
import com.tplinkra.iot.devices.camera.impl.SetPowerSaveModeRequest;
import com.tplinkra.iot.devices.camera.impl.SetPowerSaveModeResponse;

/* JADX INFO: compiled from: CameraPowerSaveModePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements rk.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f88378b;

    /* JADX INFO: compiled from: CameraPowerSaveModePresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f88379d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PowerSaveModeType f88380e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, PowerSaveModeType powerSaveModeType) {
            super(bVar);
            this.f88379d = deviceContext;
            this.f88380e = powerSaveModeType;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, SetPowerSaveModeResponse.class) && c.this.C8()) {
                c.this.B8().F3();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            String strJ = td0.c.j(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().ke(strJ);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            String strK = td0.c.k(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().ke(strK);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c.this.E8(this.f88379d, this.f88380e.getValue(), iOTResponse);
            if (c.this.C8()) {
                c.this.B8().h0();
            }
        }
    }

    public c(zd0.a aVar) {
        this.f88378b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E8(DeviceContext deviceContext, String str, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractCamera.setPowerSaveMode).e("value", str).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", ResetParams.ON_BOARDING).g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // rk.a
    public void N7(PowerSaveModeType powerSaveModeType, DeviceContext deviceContext) {
        if (deviceContext == null && C8()) {
            B8().ke("DeviceContext Null");
        }
        SetPowerSaveModeRequest setPowerSaveModeRequest = new SetPowerSaveModeRequest();
        setPowerSaveModeRequest.setPowerSaveModeType(powerSaveModeType);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.f88378b, deviceContext)).withRequest(setPowerSaveModeRequest).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null && C8()) {
            B8().ke("Can not resolve device");
        }
        smartDeviceR.invoke(iOTRequestBuild, new a(new b.C0358b().f(), deviceContext, powerSaveModeType));
    }
}
