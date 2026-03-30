package dh;

import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.router.impl.GetWirelessConfigRequest;
import com.tplinkra.iot.devices.router.impl.GetWirelessConfigResponse;
import com.tplinkra.iot.devices.router.impl.SetWirelessDualRequest;
import com.tplinkra.router.iotrouter.IOTRouter;
import com.tplinkra.router.iotrouter.xml.KeyFormat;
import java.util.List;

/* JADX INFO: compiled from: SRWifiSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f74714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTRouter f74715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.hellotp.util.b f74716d;

    /* JADX INFO: compiled from: SRWifiSettingPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (g.this.C8()) {
                r.a("SRWifiSettingPresenter", "SR20 getWirelessConfig : onComplete");
                List<AccessPoint> listing = ((GetWirelessConfigResponse) iOTResponse.getData()).getListing();
                AccessPoint accessPoint = listing.get(0);
                AccessPoint accessPoint2 = listing.get(1);
                if (accessPoint == null || accessPoint2 == null) {
                    return;
                }
                g.this.B8().r4(accessPoint, accessPoint2);
                g.this.B8().kg(accessPoint, accessPoint2);
                g.this.B8().Fg();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a("SRWifiSettingPresenter", "SR20 getWirelessConfig : onException");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRWifiSettingPresenter", "SR20 getWirelessConfig : onFailed");
        }
    }

    /* JADX INFO: compiled from: SRWifiSettingPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AccessPoint f74718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AccessPoint f74719e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, AccessPoint accessPoint, AccessPoint accessPoint2) {
            super(bVar);
            this.f74718d = accessPoint;
            this.f74719e = accessPoint2;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (g.this.C8()) {
                r.a("SRWifiSettingPresenter", "SR20 setWirelessDual : onComplete");
                g.this.B8().r4(this.f74718d, this.f74719e);
                g.this.B8().F8();
                g.this.B8().m();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a("SRWifiSettingPresenter", "SR20 setWirelessDual : onException");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRWifiSettingPresenter", "SR20 setWirelessDual : onFailed");
        }
    }

    public g(com.tplink.hellotp.util.b bVar) {
        this.f74716d = bVar;
        UserContext userContextE = bVar.e();
        DeviceContext deviceContextC = bVar.c();
        this.f74714b = new IOTContextImpl(userContextE, deviceContextC);
        try {
            this.f74715c = (IOTRouter) DeviceFactory.resolve(deviceContextC.getDeviceType(), deviceContextC.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    private void D8(AccessPoint accessPoint) {
        if (accessPoint.getKeyType() == AccessPointKeyType.WEP || accessPoint.getKeyType() == AccessPointKeyType.WEP128 || accessPoint.getKeyType() == AccessPointKeyType.WEP64) {
            if (accessPoint.getPassword().length() == 5) {
                accessPoint.setWepKeyFormat(KeyFormat.ASCII.toString());
                accessPoint.setKeyType(AccessPointKeyType.WEP64);
            }
            if (accessPoint.getPassword().length() == 10) {
                accessPoint.setWepKeyFormat(KeyFormat.HEX.toString());
                accessPoint.setKeyType(AccessPointKeyType.WEP64);
            }
            if (accessPoint.getPassword().length() == 13) {
                accessPoint.setWepKeyFormat(KeyFormat.ASCII.toString());
                accessPoint.setKeyType(AccessPointKeyType.WEP128);
            }
            if (accessPoint.getPassword().length() == 26) {
                accessPoint.setWepKeyFormat(KeyFormat.HEX.toString());
                accessPoint.setKeyType(AccessPointKeyType.WEP128);
            }
        }
    }

    @Override // dh.d
    public void Z5() {
        this.f74715c.invoke(new IOTRequest(this.f74714b, new GetWirelessConfigRequest()), new a(this.f74716d));
    }

    @Override // dh.d
    public void z0(AccessPoint accessPoint, AccessPoint accessPoint2) {
        SetWirelessDualRequest setWirelessDualRequest = new SetWirelessDualRequest();
        setWirelessDualRequest.setWlanConfig2G(accessPoint);
        setWirelessDualRequest.setWlanConfig5G(accessPoint2);
        D8(accessPoint);
        D8(accessPoint2);
        this.f74715c.invoke(new IOTRequest(this.f74714b, setWirelessDualRequest), new b(this.f74716d, accessPoint, accessPoint2));
    }
}
