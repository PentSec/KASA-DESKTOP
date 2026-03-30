package wf;

import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeResponse;

/* JADX INFO: compiled from: KCPowerSaveModeSettingItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements wf.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f92078c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f92079b;

    /* JADX INFO: compiled from: KCPowerSaveModeSettingItemPresenter.java */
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
                    c.this.B8().I2(getPowerSaveModeResponse.getDevicePowerSaveModeSetting());
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            String strJ = td0.c.j(iOTResponse);
            r.b(c.f92078c, "Failed to check power save mode info " + strJ);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            String strK = td0.c.k(iOTResponse);
            r.b(c.f92078c, "Failed to check power save mode info " + strK);
        }
    }

    public c(zd0.a aVar) {
        this.f92079b = aVar;
    }

    private com.tplink.hellotp.util.b E8(DeviceContext deviceContext, UserContext userContext) {
        return new b.C0358b().j(userContext).g(deviceContext).i(Boolean.TRUE).f();
    }

    @Override // wf.a
    public void F7(DeviceContext deviceContext) {
        UserContext userContextO = td0.c.o(this.f92079b);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetPowerSaveModeRequest()).withUserContext(userContextO).withDeviceContext(deviceContext).build();
        AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) td0.c.r(deviceContext, iOTRequestBuild);
        if (abstractSmartDevice == null) {
            return;
        }
        abstractSmartDevice.invoke(iOTRequestBuild, new a(E8(deviceContext, userContextO)));
    }
}
