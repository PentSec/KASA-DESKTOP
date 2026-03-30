package com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.NotifyScreenAccessPinRequest;
import com.tplinkra.router.iotrouter.IOTRouter;

/* JADX INFO: compiled from: SRSetPinPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17486e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f17487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTRouter f17488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.hellotp.util.b f17489d;

    /* JADX INFO: compiled from: SRSetPinPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.B8() != null) {
                c.this.B8().Oe();
                r.a(c.f17486e, "SR20 notifyScreenAccessPin : onComplete");
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f17486e, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(c.f17486e, "SR20 notifyScreenAccessPin : onFailed");
        }
    }

    public c(com.tplink.hellotp.util.b bVar) {
        this.f17489d = bVar;
        DeviceContext deviceContextC = bVar.c();
        this.f17487b = new IOTContextImpl(bVar.e(), deviceContextC);
        try {
            this.f17488c = (IOTRouter) DeviceFactory.resolve(deviceContextC.getDeviceType(), td0.c.t(deviceContextC.getModel()));
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin.a
    public void a8(String str) {
        NotifyScreenAccessPinRequest notifyScreenAccessPinRequest = new NotifyScreenAccessPinRequest();
        notifyScreenAccessPinRequest.setEnabled(Boolean.TRUE);
        notifyScreenAccessPinRequest.setPinCode(str);
        IOTRequest iOTRequest = new IOTRequest(this.f17487b, notifyScreenAccessPinRequest);
        IOTRouter iOTRouter = this.f17488c;
        if (iOTRouter == null) {
            return;
        }
        iOTRouter.invoke(iOTRequest, new a(this.f17489d));
    }
}
