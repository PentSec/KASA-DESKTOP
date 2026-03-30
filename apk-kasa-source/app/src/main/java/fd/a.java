package fd;

import android.text.TextUtils;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.GetWANConnectivityRequest;
import com.tplinkra.iot.devices.router.impl.GetWANConnectivityResponse;

/* JADX INFO: compiled from: SRInternetStatusPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<c> implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f75989d = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f75990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f75991c;

    /* JADX INFO: renamed from: fd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SRInternetStatusPresenter.java */
    class C0483a extends com.tplink.hellotp.util.c {
        C0483a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetWANConnectivityResponse) || !a.this.C8()) {
                return;
            }
            a.this.B8().Ie(((GetWANConnectivityResponse) iOTResponse.getData()).getInternetStatus());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (iOTResponse == null || iOTResponse.getException() == null || !a.this.C8()) {
                return;
            }
            r.b(a.f75989d, iOTResponse.getException().getMessage());
            a.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !a.this.C8()) {
                return;
            }
            r.b(a.f75989d, iOTResponse.getMsg());
            a.this.B8().a(iOTResponse.getMsg());
        }
    }

    public a(DeviceContext deviceContext, zd0.a aVar) {
        this.f75990b = deviceContext;
        this.f75991c = aVar;
    }

    @Override // fd.b
    public void r1() {
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f75991c, this.f75990b), new GetWANConnectivityRequest());
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f75990b.getDeviceType(), td0.c.t(this.f75990b.getModel()))).invoke(iOTRequestL, new C0483a(new b.C0358b().g(this.f75990b).j(iOTRequestL.getIotContext().getUserContext()).i(Boolean.FALSE).f()));
    }
}
