package xf;

import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeResponse;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;

/* JADX INFO: compiled from: PowerSaveModeHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f92736c = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zd0.a f92737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f92738b;

    /* JADX INFO: compiled from: PowerSaveModeHelper.java */
    class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ xf.a f92739d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, xf.a aVar) {
            super(bVar);
            this.f92739d = aVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, GetPowerSaveModeResponse.class)) {
                GetPowerSaveModeResponse getPowerSaveModeResponse = (GetPowerSaveModeResponse) iOTResponse.getData();
                PowerSaveModeType powerSaveModeType = PowerSaveModeType.ON;
                if (powerSaveModeType == getPowerSaveModeResponse.getDevicePowerSaveModeSetting() || (PowerSaveModeType.AUTO == getPowerSaveModeResponse.getDevicePowerSaveModeSetting() && powerSaveModeType == getPowerSaveModeResponse.getCurrentPowerSaveModeStatus())) {
                    this.f92739d.a();
                } else {
                    this.f92739d.D();
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            String strJ = td0.c.j(iOTResponse);
            r.b(b.f92736c, "Failed to check power save mode info " + strJ);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            String strK = td0.c.k(iOTResponse);
            r.b(b.f92736c, "Failed to check power save mode info " + strK);
        }
    }

    public b(zd0.a aVar, DeviceContext deviceContext) {
        this.f92737a = aVar;
        this.f92738b = deviceContext;
    }

    private com.tplink.hellotp.util.b c(DeviceContext deviceContext, UserContext userContext) {
        return new b.C0358b().j(userContext).g(deviceContext).i(Boolean.TRUE).f();
    }

    private void d(xf.a aVar) {
        UserContext userContextO = td0.c.o(this.f92737a);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetPowerSaveModeRequest()).withUserContext(userContextO).withDeviceContext(this.f92738b).build();
        AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) td0.c.r(this.f92738b, iOTRequestBuild);
        if (abstractSmartDevice == null) {
            return;
        }
        abstractSmartDevice.invoke(iOTRequestBuild, new a(c(this.f92738b, userContextO), aVar));
    }

    public static boolean e(DeviceContext deviceContext) {
        return td0.b.m(deviceContext, "traits.devices.PowerSavingMode");
    }

    public void b(xf.a aVar) {
        d(aVar);
    }
}
