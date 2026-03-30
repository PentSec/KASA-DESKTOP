package com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.SetDeviceServerRequest;

/* JADX INFO: compiled from: PreSetupBackgroundTaskExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19807c = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zd0.a f19808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19809b = j7.c.a().booleanValue();

    /* JADX INFO: compiled from: PreSetupBackgroundTaskExecutor.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f19810c;

        a(DeviceContext deviceContext) {
            this.f19810c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f19807c, "setServerURL onComplete: " + qd0.a.a().c());
            ((DeviceContextImpl) this.f19810c).setDeviceServer(qd0.a.a().c());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f19807c, "Set device url onException: " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f19807c, "setServerURL onFailed: " + iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: PreSetupBackgroundTaskExecutor.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f19812c;

        b(DeviceContext deviceContext) {
            this.f19812c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f19807c, "bind onComplete: ");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f19807c, "bind onException: " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f19807c, "bind onFailed: " + iOTResponse.getMsg());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c.this.f(this.f19812c, iOTResponse);
        }
    }

    public c(zd0.a aVar) {
        this.f19808a = aVar;
    }

    private void c(DeviceContext deviceContext) {
        SmartDevice smartDeviceN;
        if (deviceContext == null || (smartDeviceN = td0.c.n(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))) == null) {
            return;
        }
        BindCloudRequest bindCloudRequest = new BindCloudRequest();
        bindCloudRequest.setUsername(this.f19808a.E());
        bindCloudRequest.setPassword(this.f19808a.P());
        IOTContext iOTContextI = td0.c.i(this.f19808a, deviceContext);
        if (td0.b.J(deviceContext)) {
            ((UserContextImpl) iOTContextI.getUserContext()).setEmail("kasa@tp-link.net");
        }
        smartDeviceN.invoke(new IOTRequest(iOTContextI, bindCloudRequest), new b(deviceContext));
    }

    private void e(DeviceContext deviceContext) {
        SmartDevice smartDeviceN;
        if (deviceContext == null || (smartDeviceN = td0.c.n(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))) == null) {
            return;
        }
        SetDeviceServerRequest setDeviceServerRequest = new SetDeviceServerRequest();
        setDeviceServerRequest.setDeviceServer(qd0.a.a().c());
        setDeviceServerRequest.setSefServer(qd0.a.a().h());
        IOTContext iOTContextI = td0.c.i(this.f19808a, deviceContext);
        if (td0.b.J(deviceContext)) {
            ((UserContextImpl) iOTContextI.getUserContext()).setEmail("kasa@tp-link.net");
        }
        smartDeviceN.invoke(new IOTRequest(iOTContextI, setDeviceServerRequest), new a(deviceContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(DeviceContext deviceContext, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractSmartDevice.bindCloud).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", ResetParams.ON_BOARDING).g(AnalyticsUtil.a(deviceContext)).h());
    }

    public void d(DeviceContext deviceContext) {
        if (this.f19809b) {
            e(deviceContext);
        }
        c(deviceContext);
    }
}
