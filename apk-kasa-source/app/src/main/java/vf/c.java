package vf;

import com.tplink.hellotp.util.b;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;
import com.tplinkra.iot.devices.camera.impl.SetPowerSaveModeRequest;

/* JADX INFO: compiled from: PowerSaveModeEnabledOverlayPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements vf.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f91467b;

    /* JADX INFO: compiled from: PowerSaveModeEnabledOverlayPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().D();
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

    public c(zd0.a aVar) {
        this.f91467b = aVar;
    }

    private com.tplink.hellotp.util.b D8(DeviceContext deviceContext, UserContext userContext) {
        return new b.C0358b().j(userContext).g(deviceContext).i(Boolean.TRUE).f();
    }

    @Override // vf.a
    public void k8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return;
        }
        SetPowerSaveModeRequest setPowerSaveModeRequest = new SetPowerSaveModeRequest();
        setPowerSaveModeRequest.setPowerSaveModeType(PowerSaveModeType.OFF);
        UserContext userContextO = td0.c.o(this.f91467b);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setPowerSaveModeRequest).withUserContext(userContextO).withDeviceContext(deviceContext).build();
        AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) td0.c.r(deviceContext, iOTRequestBuild);
        if (abstractSmartDevice == null) {
            return;
        }
        abstractSmartDevice.invoke(iOTRequestBuild, new a(D8(deviceContext, userContextO)));
    }
}
