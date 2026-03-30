package gd;

import android.text.TextUtils;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.Client;
import com.tplinkra.iot.devices.router.impl.ConnectionMode;
import com.tplinkra.iot.devices.router.impl.GetBlockedClientCountRequest;
import com.tplinkra.iot.devices.router.impl.GetBlockedClientCountResponse;
import com.tplinkra.iot.devices.router.impl.GetClientsRequest;
import com.tplinkra.iot.devices.router.impl.GetClientsResponse;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SRDetailClientsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<gd.b> implements gd.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f76558d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f76559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f76560c;

    /* JADX INFO: compiled from: SRDetailClientsPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            List<Client> listing;
            super.d(iOTResponse);
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetClientsResponse) || (listing = ((GetClientsResponse) iOTResponse.getData()).getListing()) == null || !c.this.C8()) {
                return;
            }
            c.this.B8().Mg(listing.size() - c.this.E8(listing));
            c.this.B8().F7(c.this.E8(listing));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            r.b(c.f76558d, iOTResponse.getException().getMessage());
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            r.b(c.f76558d, iOTResponse.getMsg());
            c.this.B8().b(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: SRDetailClientsPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetBlockedClientCountResponse)) {
                return;
            }
            GetBlockedClientCountResponse getBlockedClientCountResponse = (GetBlockedClientCountResponse) iOTResponse.getData();
            if (c.this.C8()) {
                c.this.B8().sc(getBlockedClientCountResponse.getBlockedClientNumber());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            r.b(c.f76558d, iOTResponse.getException().getMessage());
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            r.b(c.f76558d, iOTResponse.getMsg());
            c.this.B8().b(iOTResponse.getMsg());
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f76559b = aVar;
        this.f76560c = deviceContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int E8(List<Client> list) {
        Iterator<Client> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().isPaused()) {
                i11++;
            }
        }
        return i11;
    }

    @Override // gd.a
    public void N5() {
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f76560c.getDeviceType(), td0.c.t(this.f76560c.getModel()))).invoke(td0.c.l(td0.c.i(this.f76559b, this.f76560c), new GetBlockedClientCountRequest()), new b());
    }

    @Override // gd.a
    public void k1() {
        IOTContext iOTContextI = td0.c.i(this.f76559b, this.f76560c);
        GetClientsRequest getClientsRequest = new GetClientsRequest();
        getClientsRequest.setConnectionMode(ConnectionMode.WIRELESS);
        IOTRequest iOTRequestL = td0.c.l(iOTContextI, getClientsRequest);
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f76560c.getDeviceType(), td0.c.t(this.f76560c.getModel()))).invoke(iOTRequestL, new a(new b.C0358b().g(this.f76560c).j(iOTRequestL.getIotContext().getUserContext()).i(Boolean.FALSE).f()));
    }
}
