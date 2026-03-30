package com.tplink.hellotp.features.devicesettings.camera.rotation;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeResponse;

/* JADX INFO: compiled from: KCRotationSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.devicesettings.camera.rotation.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f16594b;

    /* JADX INFO: compiled from: KCRotationSettingPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("KCNightVisionSettingPresenter", "KC getRotation in setting: onComplete");
            if (c.this.B8() == null || iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            c.this.B8().c0(((GetVideoRotationDegreeResponse) iOTResponse.getData()).getRotationDegree());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("KCNightVisionSettingPresenter", "KC getRotation in setting: onFailed " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("KCNightVisionSettingPresenter", "KC getRotation in setting: onFailed " + iOTResponse.getErrorCode());
        }
    }

    public c(zd0.a aVar) {
        this.f16594b = aVar;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.rotation.a
    public void E0(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f16594b, deviceContext);
        try {
            smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            return;
        }
        smartDeviceResolve.invoke(new IOTRequest(iOTContextI, new GetVideoRotationDegreeRequest()), new a());
    }
}
