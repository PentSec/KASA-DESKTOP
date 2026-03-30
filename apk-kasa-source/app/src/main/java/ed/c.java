package ed;

import android.text.TextUtils;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.router.impl.GetGuestWirelessRequest;
import com.tplinkra.iot.devices.router.impl.GetGuestWirelessResponse;

/* JADX INFO: compiled from: SRGuestNetworkPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements ed.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f75136d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f75137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f75138c;

    /* JADX INFO: compiled from: SRGuestNetworkPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetGuestWirelessResponse)) {
                return;
            }
            GetGuestWirelessResponse getGuestWirelessResponse = (GetGuestWirelessResponse) iOTResponse.getData();
            if (!c.this.C8() || getGuestWirelessResponse.getAccessPoints() == null || getGuestWirelessResponse.getAccessPoints().isEmpty()) {
                return;
            }
            for (AccessPoint accessPoint : getGuestWirelessResponse.getAccessPoints()) {
                if (accessPoint != null && accessPoint.isEnabled().booleanValue()) {
                    c.this.B8().ad(accessPoint.getSsid(), accessPoint.getPassword());
                    return;
                }
            }
            c.this.B8().ja();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            r.b(c.f75136d, iOTResponse.getException().getMessage());
            c.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            r.b(c.f75136d, iOTResponse.getMsg());
            c.this.B8().a(iOTResponse.getMsg());
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f75137b = aVar;
        this.f75138c = deviceContext;
    }

    @Override // ed.a
    public void Z3() {
        IOTContext iOTContextI = td0.c.i(this.f75137b, this.f75138c);
        GetGuestWirelessRequest getGuestWirelessRequest = new GetGuestWirelessRequest();
        getGuestWirelessRequest.setWirelessBand(WirelessBand.BAND_2G.toString());
        IOTRequest iOTRequestL = td0.c.l(iOTContextI, getGuestWirelessRequest);
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f75138c.getDeviceType(), td0.c.t(this.f75138c.getModel()))).invoke(iOTRequestL, new a(new b.C0358b().g(this.f75138c).j(iOTRequestL.getIotContext().getUserContext()).i(Boolean.FALSE).f()));
    }
}
