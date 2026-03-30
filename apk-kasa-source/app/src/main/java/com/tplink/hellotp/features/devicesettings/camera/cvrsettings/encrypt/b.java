package com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt;

import android.util.Log;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetSdEncConfigRequest;
import com.tplinkra.iot.devices.camera.impl.GetSdEncConfigResponse;
import com.tplinkra.iot.devices.camera.impl.SetSdEncConfigRequest;
import com.tplinkra.iot.devices.camera.impl.SetSdEncConfigResponse;
import td0.c;

/* JADX INFO: compiled from: SdcardEncryptionPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.tplink.hellotp.ui.mvp.a<p001if.a> implements com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f16325c = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f16326b;

    /* JADX INFO: compiled from: SdcardEncryptionPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetSdEncConfigResponse getSdEncConfigResponse;
            if (c.c(iOTResponse, GetSdEncConfigResponse.class) && (getSdEncConfigResponse = (GetSdEncConfigResponse) iOTResponse.getData()) != null && b.this.C8()) {
                b.this.B8().z5(getSdEncConfigResponse.isEnable());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !b.this.C8()) {
                return;
            }
            b.this.B8().e2(iOTResponse.getException().toString(), false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !b.this.C8()) {
                return;
            }
            b.this.B8().e2(iOTResponse.getException().toString(), false);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SdcardEncryptionPresenter.java */
    class C0286b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f16328c;

        C0286b(boolean z11) {
            this.f16328c = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.c(iOTResponse, SetSdEncConfigResponse.class) && c.q(iOTResponse)) {
                if (b.this.C8()) {
                    b.this.B8().s5(this.f16328c);
                }
            } else if (b.this.C8()) {
                b.this.B8().s5(!this.f16328c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !b.this.C8()) {
                return;
            }
            b.this.B8().e2(iOTResponse.getException().toString(), !this.f16328c);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !b.this.C8()) {
                return;
            }
            b.this.B8().e2(iOTResponse.getException().toString(), !this.f16328c);
        }
    }

    public b(zd0.a aVar) {
        this.f16326b = aVar;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.a
    public void V6(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = c.i(this.f16326b, deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(new GetSdEncConfigRequest()).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e(f16325c, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            B8().e2("", false);
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new a());
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.a
    public void W0(DeviceContext deviceContext, boolean z11) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = c.i(this.f16326b, deviceContext);
        SetSdEncConfigRequest setSdEncConfigRequest = new SetSdEncConfigRequest();
        setSdEncConfigRequest.setSdEncEnable(z11);
        setSdEncConfigRequest.setUserKeyEnable(false);
        setSdEncConfigRequest.setKey("");
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(setSdEncConfigRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e(f16325c, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            B8().e2("", !z11);
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new C0286b(z11));
        }
    }
}
