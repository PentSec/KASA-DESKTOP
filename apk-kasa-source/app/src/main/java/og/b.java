package og;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.CameraSirenConfig;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.SirenDuration;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.hub.AbstractHub;
import com.tplinkra.iot.devices.hub.impl.GetAudioConfigRequest;
import com.tplinkra.iot.devices.hub.impl.GetAudioConfigResponse;
import com.tplinkra.iot.devices.hub.impl.HubDeviceState;
import com.tplinkra.iot.devices.hub.impl.SetAudioConfigRequest;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import vd0.a;
import vd0.d;

/* JADX INFO: compiled from: CameraHubAlertSettingsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.camera.sirensettings.c> implements com.tplink.hellotp.features.devicesettings.camera.sirensettings.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f84160f = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f84161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f84162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppManager f84163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Executor f84164e;

    /* JADX INFO: compiled from: CameraHubAlertSettingsPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(b.f84160f, "siren + audio get config multi request onComplete");
            if (!td0.c.c(iOTResponse, vd0.c.class)) {
                if (b.this.C8()) {
                    b.this.B8().e9();
                    return;
                }
                return;
            }
            vd0.c cVar = (vd0.c) iOTResponse.getData();
            GetSirenConfigResponse getSirenConfigResponse = (GetSirenConfigResponse) d.b(cVar, AbstractSiren.getSirenConfig);
            GetAudioConfigResponse getAudioConfigResponse = (GetAudioConfigResponse) d.b(cVar, AbstractHub.getAudioConfig);
            if (getSirenConfigResponse == null || getAudioConfigResponse == null || !b.this.C8()) {
                return;
            }
            boolean z11 = false;
            if (Utils.O(getSirenConfigResponse.getEnable(), false) && Utils.O(getAudioConfigResponse.getEnable(), false)) {
                z11 = true;
            }
            CameraSirenConfig cameraSirenConfig = new CameraSirenConfig(Utils.O(Boolean.valueOf(z11), true), AlertSoundVolume.h(b.this.f84162c, AlertSoundVolume.Source.SIREN, Utils.J(getSirenConfigResponse.getVolume(), 80)), Utils.J(getSirenConfigResponse.getDuration(), SirenDuration.SHORT.getValue()));
            b bVar = b.this;
            bVar.M8(bVar.f84162c, cameraSirenConfig.getSirenDuration().getValue());
            b.this.B8().p8(cameraSirenConfig);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.c(b.f84160f, "siren + audio get config multi request onException", iOTResponse.getException());
            if (b.this.C8()) {
                b.this.B8().e9();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(b.f84160f, "siren + audio get config multi request onFailed");
            if (b.this.C8()) {
                b.this.B8().e9();
            }
        }
    }

    /* JADX INFO: renamed from: og.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraHubAlertSettingsPresenter.java */
    class C0638b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CameraSirenConfig f84166d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0638b(com.tplink.hellotp.util.b bVar, CameraSirenConfig cameraSirenConfig) {
            super(bVar);
            this.f84166d = cameraSirenConfig;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(b.f84160f, "siren + audio set config multi request onComplete");
            if (!td0.c.c(iOTResponse, vd0.c.class)) {
                if (b.this.C8()) {
                    b.this.B8().e9();
                }
            } else if (b.this.C8()) {
                b.this.B8().p8(this.f84166d);
                b.this.B8().Bg();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.c(b.f84160f, "siren + audio set config multi request onException", iOTResponse.getException());
            if (b.this.C8()) {
                b.this.B8().e9();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(b.f84160f, "siren + audio set config multi request onFailed");
            vd0.c cVar = (vd0.c) iOTResponse.getData();
            if (cVar.a().size() == 1 && cVar.b().size() == 1) {
                b.this.J8(cVar.b().get(0).getRequest(), this.f84166d);
            } else if (b.this.C8()) {
                b.this.B8().e9();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            vd0.c cVar = (vd0.c) iOTResponse.getData();
            IOTResponse iOTResponseA = d.a(cVar, AbstractSiren.setSirenConfig);
            IOTResponse iOTResponseA2 = d.a(cVar, AbstractHub.setAudioConfig);
            b bVar = b.this;
            bVar.L8(bVar.f84162c, Integer.valueOf(this.f84166d.isEnabled() ? 1 : 0), iOTResponseA);
            b bVar2 = b.this;
            bVar2.K8(bVar2.f84162c, Integer.valueOf(this.f84166d.isEnabled() ? 1 : 0), iOTResponseA2);
        }
    }

    /* JADX INFO: compiled from: CameraHubAlertSettingsPresenter.java */
    class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CameraSirenConfig f84168d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, CameraSirenConfig cameraSirenConfig) {
            super(bVar);
            this.f84168d = cameraSirenConfig;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(b.f84160f, "retry failed request onComplete");
            if (!td0.c.q(iOTResponse)) {
                if (b.this.C8()) {
                    b.this.B8().e9();
                }
            } else if (b.this.C8()) {
                b.this.B8().p8(this.f84168d);
                b.this.B8().Bg();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(b.f84160f, "retry failed request onException " + iOTResponse.getException().getMessage());
            if (b.this.C8()) {
                b.this.B8().e9();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(b.f84160f, "retry failed request onFailed " + iOTResponse.getErrorCode());
            if (b.this.C8()) {
                b.this.B8().e9();
            }
        }
    }

    public b(AppManager appManager, Executor executor, DeviceContext deviceContext, UserContext userContext) {
        this.f84163d = appManager;
        this.f84164e = executor;
        this.f84161b = new IOTContextImpl(userContext, deviceContext);
        this.f84162c = deviceContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8(IOTRequest iOTRequest, CameraSirenConfig cameraSirenConfig) {
        DeviceFactory.resolve(iOTRequest, this.f84162c).invoke(iOTRequest, new c(new b.C0358b().g(this.f84162c).j(this.f84161b.getUserContext()).i(Boolean.FALSE).f(), cameraSirenConfig));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(DeviceContext deviceContext, Integer num, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractHub.setAudioConfig).d("value", num).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", "device_settings").g(AnalyticsUtil.a(deviceContext)).h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L8(DeviceContext deviceContext, Integer num, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractSiren.setSirenConfig).d("value", num).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", "device_settings").g(AnalyticsUtil.a(deviceContext)).h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M8(DeviceContext deviceContext, int i11) {
        HubDeviceState hubDeviceState = (HubDeviceState) td0.b.e(deviceContext, HubDeviceState.class);
        if (hubDeviceState == null) {
            return;
        }
        hubDeviceState.setAlertSoundDuration(Integer.valueOf(i11));
        this.f84163d.i0(deviceContext);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sirensettings.b
    public void J4(CameraSirenConfig cameraSirenConfig, boolean z11) {
        r.a(f84160f, "update Settings");
        ArrayList arrayList = new ArrayList();
        SetSirenConfigRequest setSirenConfigRequest = new SetSirenConfigRequest();
        setSirenConfigRequest.setEnable(Boolean.valueOf(cameraSirenConfig.isEnabled()));
        setSirenConfigRequest.setVolume(Integer.valueOf(AlertSoundVolume.j(this.f84162c, AlertSoundVolume.Source.SIREN, cameraSirenConfig.getSirenVolume())));
        setSirenConfigRequest.setDuration(Integer.valueOf(SirenDuration.resolveSirenDurationTime(cameraSirenConfig.getSirenDuration())));
        SetAudioConfigRequest setAudioConfigRequest = new SetAudioConfigRequest();
        setAudioConfigRequest.setEnable(Boolean.valueOf(cameraSirenConfig.isEnabled()));
        setAudioConfigRequest.setVolume(Integer.valueOf(AlertSoundVolume.j(this.f84162c, AlertSoundVolume.Source.AUDIO_FILE, cameraSirenConfig.getSirenVolume())));
        arrayList.add(setSirenConfigRequest);
        arrayList.add(setAudioConfigRequest);
        vd0.b bVar = new vd0.b();
        bVar.b(arrayList);
        IOTRequest<vd0.b> iOTRequestBuild = IOTRequest.builder().withIotContext(this.f84161b).withRequest(bVar).build();
        com.tplink.hellotp.util.b bVarF = new b.C0358b().g(this.f84162c).j(this.f84161b.getUserContext()).i(Boolean.FALSE).f();
        new vd0.a(this.f84164e).e(iOTRequestBuild, a.b.a().c(true).b(), new C0638b(bVarF, cameraSirenConfig));
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sirensettings.b
    public void O6() {
        r.a(f84160f, "load Siren Config");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GetSirenConfigRequest());
        arrayList.add(new GetAudioConfigRequest());
        vd0.b bVar = new vd0.b();
        bVar.b(arrayList);
        new vd0.a(this.f84164e).d(IOTRequest.builder().withIotContext(this.f84161b).withRequest(bVar).build(), new a(new b.C0358b().g(this.f84162c).j(this.f84161b.getUserContext()).i(Boolean.FALSE).f()));
    }
}
