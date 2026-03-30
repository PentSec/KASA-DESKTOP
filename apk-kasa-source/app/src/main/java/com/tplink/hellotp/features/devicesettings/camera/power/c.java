package com.tplink.hellotp.features.devicesettings.camera.power;

import android.util.Log;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.GetEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetOutdoorCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.SetEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetEnableResponse;

/* JADX INFO: compiled from: KCPowerSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.camera.power.b> implements com.tplink.hellotp.features.devicesettings.camera.power.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16529e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f16530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f16531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.tplink.hellotp.domain.device.camera.multisetting.a f16532d;

    /* JADX INFO: compiled from: KCPowerSettingPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16533c;

        a(DeviceContext deviceContext) {
            this.f16533c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, GetEnableResponse.class)) {
                GetEnableResponse getEnableResponse = (GetEnableResponse) iOTResponse.getData();
                if (c.this.C8()) {
                    CameraSwitchState cameraSwitchStateFromValue = CameraSwitchState.fromValue((Utils.O(getEnableResponse.getEnable(), false) ? CameraSwitchState.ON : CameraSwitchState.OFF).getValue());
                    c.this.F8(this.f16533c, cameraSwitchStateFromValue);
                    c.this.B8().y8(cameraSwitchStateFromValue);
                    c.this.B8().l0(false);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f16529e, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().l0(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16529e, "onFailed response");
            if (c.this.C8()) {
                c.this.B8().l0(false);
                c.this.B8().gf(iOTResponse);
            }
        }
    }

    /* JADX INFO: compiled from: KCPowerSettingPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f16535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16536d;

        b(boolean z11, DeviceContext deviceContext) {
            this.f16535c = z11;
            this.f16536d = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, SetEnableResponse.class) && c.this.C8()) {
                CameraSwitchState cameraSwitchStateFromValue = CameraSwitchState.fromValue((this.f16535c ? CameraSwitchState.ON : CameraSwitchState.OFF).getValue());
                c.this.F8(this.f16536d, cameraSwitchStateFromValue);
                c.this.B8().y8(cameraSwitchStateFromValue);
                c.this.B8().l0(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f16529e, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f16536d, CameraDeviceState.class);
                if (cameraDeviceState != null && cameraDeviceState.getSwitchState() != null) {
                    c.this.B8().y8(cameraDeviceState.getSwitchState());
                }
                c.this.B8().l0(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16529e, "onFailed response");
            if (c.this.C8()) {
                CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f16536d, CameraDeviceState.class);
                if (cameraDeviceState != null && cameraDeviceState.getSwitchState() != null) {
                    c.this.B8().y8(cameraDeviceState.getSwitchState());
                }
                c.this.B8().l0(false);
                c.this.B8().gf(iOTResponse);
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.power.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KCPowerSettingPresenter.java */
    class C0288c implements p000do.c<IOTResponse<GetDoorbellCameraSettingsResponse>> {
        C0288c() {
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            r.b(c.f16529e, "Failed to get outdoor setting info");
            if (c.this.C8()) {
                c.this.B8().A1();
            }
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<GetDoorbellCameraSettingsResponse> iOTResponse) {
            if (td0.c.c(iOTResponse, GetDoorbellCameraSettingsResponse.class) && c.this.C8()) {
                c.this.B8().h7(iOTResponse);
            }
        }
    }

    /* JADX INFO: compiled from: KCPowerSettingPresenter.java */
    class d implements p000do.c<IOTResponse<GetOutdoorCameraSettingsResponse>> {
        d() {
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            r.b(c.f16529e, "Failed to get outdoor setting info");
            if (c.this.C8()) {
                c.this.B8().x1();
            }
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<GetOutdoorCameraSettingsResponse> iOTResponse) {
            if (td0.c.c(iOTResponse, GetOutdoorCameraSettingsResponse.class) && c.this.C8()) {
                c.this.B8().Ae(iOTResponse);
            }
        }
    }

    c(zd0.a aVar, AppManager appManager, com.tplink.hellotp.domain.device.camera.multisetting.a aVar2) {
        this.f16530b = aVar;
        this.f16531c = appManager;
        this.f16532d = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(DeviceContext deviceContext, CameraSwitchState cameraSwitchState) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            cameraDeviceState.setSwitchState(cameraSwitchState);
            this.f16531c.i0(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.a
    public void e6(DeviceContext deviceContext, boolean z11) {
        SetEnableRequest setEnableRequest = new SetEnableRequest();
        setEnableRequest.setEnable(Boolean.valueOf(z11));
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(td0.c.i(this.f16530b, deviceContext)).withRequest(setEnableRequest).build(), new b(z11, deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(f16529e, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.a
    public void g6(DeviceContext deviceContext) {
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(td0.c.i(this.f16530b, deviceContext)).withRequest(new GetEnableRequest()).build(), new a(deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(f16529e, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.a
    public void x8(DeviceContext deviceContext) {
        this.f16532d.n0(deviceContext).c(new C0288c());
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.a
    public void y1(DeviceContext deviceContext) {
        this.f16532d.g0(deviceContext).c(new d());
    }
}
