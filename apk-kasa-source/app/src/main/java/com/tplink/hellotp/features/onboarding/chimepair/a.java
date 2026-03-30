package com.tplink.hellotp.features.onboarding.chimepair;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.SetChimeRequest;
import td0.c;

/* JADX INFO: compiled from: ChimePairPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18665c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zd0.a f18666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f18667b;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.chimepair.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChimePairPresenter.java */
    class C0316a extends AndroidResponseHandler {
        C0316a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(a.f18665c, "chime pair success");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f18665c, "onFailed: " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f18665c, "onFailed: " + iOTResponse.getMsg());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            r.e(a.f18665c, "onFinish");
        }
    }

    /* JADX INFO: compiled from: ChimePairPresenter.java */
    interface b {
        void s4();
    }

    public a(zd0.a aVar, b bVar) {
        this.f18666a = aVar;
        this.f18667b = bVar;
    }

    public void b(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        if (deviceContext == null) {
            this.f18667b.s4();
            return;
        }
        IOTContext iOTContextI = c.i(this.f18666a, deviceContext);
        SetChimeRequest setChimeRequest = new SetChimeRequest();
        setChimeRequest.setDuration(2000L);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(setChimeRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            r.b(f18665c, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequestBuild, new C0316a());
        } else {
            r.b(f18665c, "Could not resolve smart device");
            this.f18667b.s4();
        }
    }
}
