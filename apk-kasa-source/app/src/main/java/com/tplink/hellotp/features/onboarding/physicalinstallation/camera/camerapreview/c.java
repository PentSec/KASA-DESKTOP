package com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeResponse;
import com.tplinkra.iot.devices.camera.impl.SetVideoRotationDegreeRequest;
import com.tplinkra.iot.devices.camera.impl.SetVideoRotationDegreeResponse;

/* JADX INFO: compiled from: LegacyCameraPreviewPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.b> implements com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f19196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTContext f19197c;

    /* JADX INFO: compiled from: LegacyCameraPreviewPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("LegacyCameraPreviewPresenter", "KC getRotation: onComplete");
            if (td0.c.c(iOTResponse, GetVideoRotationDegreeResponse.class) && c.this.C8()) {
                c.this.B8().c0(((GetVideoRotationDegreeResponse) iOTResponse.getData()).getRotationDegree());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("LegacyCameraPreviewPresenter", "KC getRotation: onFailed " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("LegacyCameraPreviewPresenter", "KC getRotation: onFailed " + iOTResponse.getErrorCode());
        }
    }

    /* JADX INFO: compiled from: LegacyCameraPreviewPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Integer f19199c;

        b(Integer num) {
            this.f19199c = num;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("LegacyCameraPreviewPresenter", "KC getRotation: onComplete");
            if (td0.c.c(iOTResponse, SetVideoRotationDegreeResponse.class) && c.this.C8()) {
                c.this.B8().c0(this.f19199c);
                c.this.B8().t9();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("LegacyCameraPreviewPresenter", "KC getRotation: onFailed " + iOTResponse.getException().getMessage());
            if (c.this.C8()) {
                c.this.B8().t9();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("LegacyCameraPreviewPresenter", "KC getRotation: onFailed " + iOTResponse.getErrorCode());
            if (c.this.C8()) {
                c.this.B8().t9();
            }
        }
    }

    public c(DeviceContext deviceContext, zd0.a aVar) {
        this.f19196b = deviceContext;
        this.f19197c = new IOTContextImpl(td0.c.o(aVar), deviceContext);
    }

    @Override // com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.a
    public void m4() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(new GetVideoRotationDegreeRequest()).iotContext(this.f19197c).build();
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, this.f19196b);
        if (smartDeviceM == null) {
            return;
        }
        smartDeviceM.invoke(iOTRequestBuild, new a());
    }

    @Override // com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.a
    public void n(Integer num) {
        SetVideoRotationDegreeRequest setVideoRotationDegreeRequest = new SetVideoRotationDegreeRequest();
        setVideoRotationDegreeRequest.setRotationDegree(num);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setVideoRotationDegreeRequest).iotContext(this.f19197c).build();
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, this.f19196b);
        if (smartDeviceM == null) {
            return;
        }
        smartDeviceM.invoke(iOTRequestBuild, new b(num));
    }
}
