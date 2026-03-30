package com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode;

import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.NightVisionMode;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionModeResponse;
import com.tplinkra.iot.devices.camera.impl.SetNightVisionModeRequest;

/* JADX INFO: compiled from: KCNightVisionModePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode.b> implements com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f16427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartDevice f16428c;

    /* JADX INFO: compiled from: KCNightVisionModePresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ NightVisionMode f16429c;

        a(NightVisionMode nightVisionMode) {
            this.f16429c = nightVisionMode;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.B8() == null || iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            c.this.B8().Dc(this.f16429c);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }
    }

    /* JADX INFO: compiled from: KCNightVisionModePresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.B8() == null || iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            c.this.B8().J4(((GetNightVisionModeResponse) iOTResponse.getData()).getNightVisionMode());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().m1();
            }
        }
    }

    public c(DeviceContext deviceContext, UserContext userContext) {
        this.f16427b = new IOTContextImpl(userContext, deviceContext);
        try {
            this.f16428c = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode.a
    public void getMode() {
        IOTRequest iOTRequest = new IOTRequest(this.f16427b, new GetNightVisionModeRequest());
        SmartDevice smartDevice = this.f16428c;
        if (smartDevice != null) {
            smartDevice.invoke(iOTRequest, new b());
        } else if (B8() != null) {
            B8().m1();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode.a
    public void r(NightVisionMode nightVisionMode) {
        SetNightVisionModeRequest setNightVisionModeRequest = new SetNightVisionModeRequest();
        setNightVisionModeRequest.setNightVisionMode(nightVisionMode);
        IOTRequest iOTRequest = new IOTRequest(this.f16427b, setNightVisionModeRequest);
        SmartDevice smartDevice = this.f16428c;
        if (smartDevice != null) {
            smartDevice.invoke(iOTRequest, new a(nightVisionMode));
        } else if (B8() != null) {
            B8().m1();
        }
    }
}
