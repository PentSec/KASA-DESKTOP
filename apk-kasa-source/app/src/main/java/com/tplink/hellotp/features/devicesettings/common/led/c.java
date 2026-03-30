package com.tplink.hellotp.features.devicesettings.common.led;

import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.GetLedRequest;
import com.tplinkra.iot.devices.common.GetLedResponse;
import com.tplinkra.iot.devices.common.SetLedRequest;
import com.tplinkra.iot.devices.common.SetLedResponse;

/* JADX INFO: compiled from: LEDSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.common.led.b> implements com.tplink.hellotp.features.devicesettings.common.led.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f16884c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f16885b;

    /* JADX INFO: compiled from: LEDSettingPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetLedResponse getLedResponse;
            if (td0.c.c(iOTResponse, GetLedResponse.class) && (getLedResponse = (GetLedResponse) iOTResponse.getData()) != null && c.this.C8()) {
                c.this.B8().d6(Utils.J(getLedResponse.getEnable(), 0) == 1);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.c(c.f16884c, "Failed to get LED status", iOTResponse.getException());
            }
            if (c.this.C8()) {
                c.this.B8().d6(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16884c, "Failed to get LED status");
            if (c.this.C8()) {
                c.this.B8().d6(false);
            }
        }
    }

    /* JADX INFO: compiled from: LEDSettingPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f16887c;

        b(boolean z11) {
            this.f16887c = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, SetLedResponse.class) && c.this.C8()) {
                c.this.B8().d6(this.f16887c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.c(c.f16884c, "Failed to set power status", iOTResponse.getException());
            }
            if (c.this.C8()) {
                c.this.B8().d6(!this.f16887c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().d6(!this.f16887c);
            }
        }
    }

    public c(zd0.a aVar) {
        this.f16885b = aVar;
    }

    @Nullable
    private SmartDevice E8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f16884c, "Resolve device failed", e11);
            return null;
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.led.a
    public void A0(DeviceContext deviceContext) {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.f16885b, deviceContext)).withRequest(new GetLedRequest()).build();
        SmartDevice smartDeviceE8 = E8(deviceContext);
        if (smartDeviceE8 != null) {
            smartDeviceE8.invoke(iOTRequestBuild, new a());
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.led.a
    public void s(DeviceContext deviceContext, boolean z11) {
        SetLedRequest setLedRequest = new SetLedRequest();
        setLedRequest.setEnable(Integer.valueOf(z11 ? 1 : 0));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.f16885b, deviceContext)).withRequest(setLedRequest).build();
        SmartDevice smartDeviceE8 = E8(deviceContext);
        if (smartDeviceE8 != null) {
            smartDeviceE8.invoke(iOTRequestBuild, new b(z11));
        }
    }
}
