package com.tplink.hellotp.features.onboarding.settingsetup.nightvisionmode;

import com.tplink.hellotp.util.r;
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
import com.tplinkra.iot.devices.camera.impl.SetNightVisionModeRequest;

/* JADX INFO: compiled from: SelectNightVisionModePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.tplink.hellotp.ui.mvp.a<Object> implements com.tplink.hellotp.features.onboarding.settingsetup.nightvisionmode.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f19468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartDevice f19469c;

    /* JADX INFO: compiled from: SelectNightVisionModePresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("SelectNightVisionModePresenter", "setMode onComplete...");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("SelectNightVisionModePresenter", "setMode onException...");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SelectNightVisionModePresenter", "setMode onFailed...");
        }
    }

    public b(DeviceContext deviceContext, UserContext userContext) {
        this.f19468b = new IOTContextImpl(userContext, deviceContext);
        try {
            this.f19469c = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.settingsetup.nightvisionmode.a
    public void r(NightVisionMode nightVisionMode) {
        SetNightVisionModeRequest setNightVisionModeRequest = new SetNightVisionModeRequest();
        setNightVisionModeRequest.setNightVisionMode(nightVisionMode);
        IOTRequest iOTRequest = new IOTRequest(this.f19468b, setNightVisionModeRequest);
        SmartDevice smartDevice = this.f19469c;
        if (smartDevice == null) {
            r.a("SelectNightVisionModePresenter", "setMode mSmartDevice == null");
        } else {
            smartDevice.invoke(iOTRequest, new a());
        }
    }
}
