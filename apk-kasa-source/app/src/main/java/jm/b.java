package jm;

import com.tplink.hellotp.model.HostAP;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.rangeextender.linkie.LinkieRE;
import gm.m;
import gm.n;
import java.util.List;

/* JADX INFO: compiled from: SmartRENetworkListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.tplink.hellotp.ui.mvp.a<n> implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f80201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f80202c;

    /* JADX INFO: compiled from: SmartRENetworkListPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            List<HostAP> hostAPList = HostAP.getHostAPList(((ScanWiFiResponse) iOTResponse.getData()).getAccessPoints());
            if (b.this.C8()) {
                b.this.B8().Cf(hostAPList);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (!b.this.C8() || iOTResponse == null) {
                return;
            }
            b.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (!b.this.C8() || iOTResponse == null) {
                return;
            }
            b.this.B8().a(iOTResponse.getMsg());
        }
    }

    public b(zd0.a aVar, DeviceContext deviceContext) {
        this.f80201b = aVar;
        this.f80202c = deviceContext;
    }

    @Override // gm.m
    public void p4() {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f80202c.getDeviceType(), this.f80202c.getModel());
        if (linkieRE == null) {
            return;
        }
        linkieRE.invoke(td0.c.l(td0.c.i(this.f80201b, this.f80202c), new ScanWiFiRequest()), new a());
    }
}
