package mf;

import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplink.hellotp.features.kasacare.model.legacy.GetDeviceKasaCareInfoResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: LegacyCameraKasaCareDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements mf.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f82869b;

    /* JADX INFO: compiled from: LegacyCameraKasaCareDetailPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            DeviceKasaCareInfo deviceKasaCareInfo;
            if (td0.c.c(iOTResponse, GetDeviceKasaCareInfoResponse.class) && (deviceKasaCareInfo = ((GetDeviceKasaCareInfoResponse) iOTResponse.getData()).getDeviceKasaCareInfo()) != null && c.this.C8()) {
                c.this.B8().eg(c.this.f82869b.l(deviceKasaCareInfo.getKasaCareId()));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            String strK = td0.c.k(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().b(strK);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            String strJ = td0.c.j(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().b(strJ);
            }
        }
    }

    public c(h hVar) {
        this.f82869b = hVar;
    }

    @Override // mf.a
    public void D6(DeviceContext deviceContext) {
        KasaCareSubscriptionPlan kasaCareSubscriptionPlanL;
        DeviceKasaCareInfo deviceKasaCareInfoF = this.f82869b.f(deviceContext);
        if (deviceKasaCareInfoF != null && (kasaCareSubscriptionPlanL = this.f82869b.l(deviceKasaCareInfoF.getKasaCareId())) != null && C8()) {
            B8().eg(kasaCareSubscriptionPlanL);
        }
        this.f82869b.h(deviceContext, new a());
    }
}
