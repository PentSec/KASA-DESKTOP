package com.tplink.hellotp.features.devicesettings.camera.sirensettings;

import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateWithDurationRequest;

/* JADX INFO: compiled from: KCSirenConfigPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.camera.sirensettings.c> implements com.tplink.hellotp.features.devicesettings.camera.sirensettings.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f16748f = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f16749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartDevice f16750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f16751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppManager f16752e;

    /* JADX INFO: compiled from: KCSirenConfigPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(d.f16748f, "Get Siren Config Request: onComplete ");
            if (!td0.c.c(iOTResponse, GetSirenConfigResponse.class)) {
                if (d.this.C8()) {
                    d.this.B8().e9();
                }
            } else {
                GetSirenConfigResponse getSirenConfigResponse = (GetSirenConfigResponse) iOTResponse.getData();
                d.this.H8(getSirenConfigResponse.getDuration());
                if (d.this.C8()) {
                    d.this.B8().p8(new CameraSirenConfig(Utils.O(getSirenConfigResponse.getEnable(), true), AlertSoundVolume.g(d.this.f16751d, Utils.J(getSirenConfigResponse.getVolume(), 80)), Utils.J(getSirenConfigResponse.getDuration(), SirenDuration.SHORT.getValue())));
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(d.f16748f, "Get Siren Config Request: onException " + iOTResponse.getException().getMessage());
            if (d.this.C8()) {
                d.this.B8().e9();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(d.f16748f, "Get Siren Config Request: onFailed " + iOTResponse.getErrorCode());
            if (d.this.C8()) {
                d.this.B8().e9();
            }
        }
    }

    /* JADX INFO: compiled from: KCSirenConfigPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CameraSirenConfig f16754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f16755e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, CameraSirenConfig cameraSirenConfig, boolean z11) {
            super(bVar);
            this.f16754d = cameraSirenConfig;
            this.f16755e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(d.f16748f, "Set Siren Config Request: onComplete ");
            if (!td0.c.c(iOTResponse, SetSirenConfigResponse.class)) {
                if (d.this.C8()) {
                    d.this.B8().e9();
                    return;
                }
                return;
            }
            d.this.H8(Integer.valueOf(this.f16754d.getSirenDuration().getValue()));
            if (d.this.C8()) {
                if (!this.f16755e) {
                    d.this.G8(3);
                } else {
                    d.this.B8().p8(this.f16754d);
                    d.this.B8().Bg();
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(d.f16748f, "Set Siren Config Request: onException " + iOTResponse.getException().getMessage());
            if (d.this.C8()) {
                d.this.B8().e9();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(d.f16748f, "Set Siren Config Request: onFailed " + iOTResponse.getErrorCode());
            if (d.this.C8()) {
                d.this.B8().e9();
            }
        }
    }

    /* JADX INFO: compiled from: KCSirenConfigPresenter.java */
    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(d.f16748f, "enable siren success");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a(d.f16748f, "enable siren failed " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(d.f16748f, "enable siren failed " + iOTResponse.getErrorCode());
        }
    }

    public d(AppManager appManager, DeviceContext deviceContext, UserContext userContext) {
        this.f16752e = appManager;
        this.f16749b = new IOTContextImpl(userContext, deviceContext);
        this.f16751d = deviceContext;
        try {
            this.f16750c = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.b(f16748f, r.d(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H8(Integer num) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f16751d, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            cameraDeviceState.setSirenDuration(Integer.valueOf(Utils.J(num, SirenDuration.SHORT.getValue())));
        }
        this.f16752e.i0(this.f16751d);
    }

    public void G8(int i11) {
        SetSirenStateWithDurationRequest setSirenStateWithDurationRequest = new SetSirenStateWithDurationRequest();
        setSirenStateWithDurationRequest.setState(1);
        setSirenStateWithDurationRequest.setDuration(Integer.valueOf(i11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(setSirenStateWithDurationRequest).iotContext(this.f16749b).build();
        SmartDevice smartDevice = this.f16750c;
        if (smartDevice == null) {
            return;
        }
        smartDevice.invoke(iOTRequestBuild, new c());
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sirensettings.b
    public void J4(CameraSirenConfig cameraSirenConfig, boolean z11) {
        SetSirenConfigRequest setSirenConfigRequest = new SetSirenConfigRequest();
        setSirenConfigRequest.setEnable(Boolean.valueOf(cameraSirenConfig.isEnabled()));
        setSirenConfigRequest.setVolume(Integer.valueOf(AlertSoundVolume.i(this.f16751d, cameraSirenConfig.getSirenVolume())));
        setSirenConfigRequest.setDuration(Integer.valueOf(SirenDuration.resolveSirenDurationTime(cameraSirenConfig.getSirenDuration())));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(this.f16749b).withRequest(setSirenConfigRequest).build();
        if (this.f16750c != null) {
            this.f16750c.invoke(iOTRequestBuild, new b(new b.C0358b().g(this.f16751d).j(this.f16749b.getUserContext()).i(Boolean.TRUE).f(), cameraSirenConfig, z11));
        } else if (C8()) {
            B8().e9();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sirensettings.b
    public void O6() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(this.f16749b).withRequest(new GetSirenConfigRequest()).build();
        if (this.f16750c != null) {
            this.f16750c.invoke(iOTRequestBuild, new a(new b.C0358b().g(this.f16751d).j(this.f16749b.getUserContext()).i(Boolean.FALSE).f()));
        } else if (C8()) {
            B8().e9();
        }
    }
}
