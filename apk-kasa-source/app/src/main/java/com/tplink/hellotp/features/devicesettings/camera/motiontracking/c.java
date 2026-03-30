package com.tplink.hellotp.features.devicesettings.camera.motiontracking;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.GetPanTiltMotionTrackingEnabledRequest;
import com.tplinkra.iot.devices.camera.impl.GetPanTiltMotionTrackingEnabledResponse;
import com.tplinkra.iot.devices.camera.impl.SetPanTiltMotionTrackingEnabledRequest;
import com.tplinkra.iot.devices.camera.impl.SetPanTiltMotionTrackingEnabledResponse;

/* JADX INFO: compiled from: SpotPanTiltMotionTrackingSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.camera.motiontracking.b> implements com.tplink.hellotp.features.devicesettings.camera.motiontracking.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f16397c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f16398b;

    /* JADX INFO: compiled from: SpotPanTiltMotionTrackingSettingPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16399c;

        a(DeviceContext deviceContext) {
            this.f16399c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, GetPanTiltMotionTrackingEnabledResponse.class)) {
                GetPanTiltMotionTrackingEnabledResponse getPanTiltMotionTrackingEnabledResponse = (GetPanTiltMotionTrackingEnabledResponse) iOTResponse.getData();
                CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f16399c, CameraDeviceState.class);
                if (cameraDeviceState != null) {
                    cameraDeviceState.setMotionTrackingOn(getPanTiltMotionTrackingEnabledResponse.getEnabled());
                }
                if (getPanTiltMotionTrackingEnabledResponse == null || !c.this.C8()) {
                    return;
                }
                c.this.B8().l0(false);
                c.this.B8().d4(getPanTiltMotionTrackingEnabledResponse.getEnabled().booleanValue());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f16397c, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().l0(false);
                c.this.B8().d4(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16397c, "onFailed response");
            if (c.this.C8()) {
                c.this.B8().l0(false);
                c.this.B8().d4(false);
            }
        }
    }

    /* JADX INFO: compiled from: SpotPanTiltMotionTrackingSettingPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16401c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f16402d;

        b(DeviceContext deviceContext, boolean z11) {
            this.f16401c = deviceContext;
            this.f16402d = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, SetPanTiltMotionTrackingEnabledResponse.class)) {
                CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f16401c, CameraDeviceState.class);
                if (cameraDeviceState != null) {
                    cameraDeviceState.setMotionTrackingOn(Boolean.valueOf(this.f16402d));
                }
                if (c.this.C8()) {
                    c.this.B8().l0(false);
                    c.this.B8().d4(this.f16402d);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f16397c, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().l0(false);
                c.this.B8().d4(!this.f16402d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16397c, "onFailed response");
            if (c.this.C8()) {
                c.this.B8().l0(false);
                c.this.B8().d4(!this.f16402d);
            }
        }
    }

    c(zd0.a aVar) {
        this.f16398b = aVar;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.motiontracking.a
    public void t7(DeviceContext deviceContext) {
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(td0.c.i(this.f16398b, deviceContext)).withRequest(new GetPanTiltMotionTrackingEnabledRequest()).build(), new a(deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(f16397c, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.motiontracking.a
    public void x7(DeviceContext deviceContext, boolean z11) {
        SetPanTiltMotionTrackingEnabledRequest setPanTiltMotionTrackingEnabledRequest = new SetPanTiltMotionTrackingEnabledRequest();
        setPanTiltMotionTrackingEnabledRequest.setEnable(Boolean.valueOf(z11));
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(td0.c.i(this.f16398b, deviceContext)).withRequest(setPanTiltMotionTrackingEnabledRequest).build(), new b(deviceContext, z11));
        } catch (UnknownDeviceException e11) {
            r.b(f16397c, Log.getStackTraceString(e11));
        }
    }
}
