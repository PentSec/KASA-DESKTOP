package com.tplink.hellotp.features.device.detail.hubdevice.camera;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.hubdevice.camera.alertsound.AlertSoundState;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.SirenDuration;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.hub.AbstractHub;
import com.tplinkra.iot.devices.hub.impl.AudioFile;
import com.tplinkra.iot.devices.hub.impl.GetAudioConfigRequest;
import com.tplinkra.iot.devices.hub.impl.GetAudioConfigResponse;
import com.tplinkra.iot.devices.hub.impl.GetAudioFilesRequest;
import com.tplinkra.iot.devices.hub.impl.GetAudioFilesResponse;
import com.tplinkra.iot.devices.hub.impl.GetAudioStateRequest;
import com.tplinkra.iot.devices.hub.impl.GetAudioStateResponse;
import com.tplinkra.iot.devices.hub.impl.HubDeviceState;
import com.tplinkra.iot.devices.hub.impl.SetAudioStateRequest;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateResponse;
import com.tplinkra.iot.exceptions.MandatoryParameterMissingException;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraHubDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends rb.a<com.tplink.hellotp.features.device.detail.hubdevice.camera.b> implements com.tplink.hellotp.features.device.detail.hubdevice.camera.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zd0.a f13856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f13857g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppManager f13858i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.alertsound.a f13859k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final i8.a f13860o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f13861p;

    /* JADX INFO: compiled from: CameraHubDetailPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, GetAudioFilesResponse.class)) {
                r.a(c.this.f13861p, "onFailed");
            } else if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).mo87if(((GetAudioFilesResponse) iOTResponse.getData()).getFiles());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a(c.this.f13861p, r.d(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(c.this.f13861p, "onFailed");
        }
    }

    /* JADX INFO: compiled from: CameraHubDetailPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13863d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f13863d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.q(iOTResponse)) {
                vd0.c cVar = (vd0.c) iOTResponse.getData();
                GetAudioStateResponse getAudioStateResponse = (GetAudioStateResponse) vd0.d.b(cVar, AbstractHub.getAudioState);
                GetSirenStateResponse getSirenStateResponse = (GetSirenStateResponse) vd0.d.b(cVar, AbstractSiren.getSirenState);
                if (c.this.C8()) {
                    AlertSoundState.b bVarA = AlertSoundState.a();
                    bVarA.h(false);
                    if (getAudioStateResponse != null && Utils.J(getAudioStateResponse.getValue(), 0) == 1) {
                        bVarA.h(true);
                        bVarA.g(getAudioStateResponse.getAudioFile());
                        bVarA.j(AlertSoundState.Source.AUDIO_FILE);
                        bVarA.k(getAudioStateResponse.getTimeLeft());
                        bVarA.i(getAudioStateResponse.getAudioFile().getLength());
                    }
                    if (getSirenStateResponse != null && Utils.J(getSirenStateResponse.getState(), 0) == 1) {
                        SirenDuration sirenDuration = SirenDuration.SHORT;
                        int value = sirenDuration.getValue();
                        HubDeviceState hubDeviceState = (HubDeviceState) td0.b.e(this.f13863d, HubDeviceState.class);
                        if (hubDeviceState != null) {
                            value = Utils.J(hubDeviceState.getAlertSoundDuration(), sirenDuration.getValue());
                        }
                        bVarA.h(true);
                        bVarA.j(AlertSoundState.Source.SIREN);
                        bVarA.k(getSirenStateResponse.getTimeLeft());
                        bVarA.i(Integer.valueOf(value));
                    }
                    ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).Cc(bVarA.f());
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a(c.this.f13861p, r.d(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(c.this.f13861p, "onFailed");
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.hubdevice.camera.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraHubDetailPresenter.java */
    class C0257c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13865d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0257c(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f13865d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.q(iOTResponse)) {
                vd0.c cVar = (vd0.c) iOTResponse.getData();
                GetAudioConfigResponse getAudioConfigResponse = (GetAudioConfigResponse) vd0.d.b(cVar, AbstractHub.getAudioConfig);
                GetSirenConfigResponse getSirenConfigResponse = (GetSirenConfigResponse) vd0.d.b(cVar, AbstractSiren.getSirenConfig);
                if (getSirenConfigResponse != null && getSirenConfigResponse.getDuration() != null) {
                    c.this.L8(this.f13865d, getSirenConfigResponse.getDuration().intValue());
                }
                if (c.this.C8()) {
                    ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).k6(Utils.O(Boolean.valueOf(getAudioConfigResponse != null && getAudioConfigResponse.getEnable().booleanValue()), false) && Utils.O(Boolean.valueOf(getSirenConfigResponse != null && getSirenConfigResponse.getEnable().booleanValue()), false));
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a(c.this.f13861p, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).k6(false);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(c.this.f13861p, "onFailed");
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).k6(false);
            }
        }
    }

    /* JADX INFO: compiled from: CameraHubDetailPresenter.java */
    class d extends mo.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AlertSoundState f13867d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.tplink.hellotp.util.b bVar, AlertSoundState alertSoundState) {
            super(bVar);
            this.f13867d = alertSoundState;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).Cc(this.f13867d);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                boolean z11 = !this.f13867d.g();
                if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == -145008) {
                    ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).k6(false);
                    z11 = false;
                }
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).Cc(AlertSoundState.b(this.f13867d).h(z11).f());
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).T(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).B0(false);
            }
        }
    }

    /* JADX INFO: compiled from: CameraHubDetailPresenter.java */
    class e extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AlertSoundState f13869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13870e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.tplink.hellotp.util.b bVar, AlertSoundState alertSoundState, DeviceContext deviceContext) {
            super(bVar);
            this.f13869d = alertSoundState;
            this.f13870e = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).Cc(this.f13869d);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a(c.this.f13861p, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).Cc(AlertSoundState.b(this.f13869d).h(!this.f13869d.g()).f());
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).T(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(c.this.f13861p, "onFailed");
            if (c.this.C8()) {
                boolean z11 = !this.f13869d.g();
                if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == -145008) {
                    ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).k6(false);
                    z11 = false;
                }
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).Cc(AlertSoundState.b(this.f13869d).h(z11).f());
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).T(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c.this.K8(this.f13870e, Integer.valueOf(this.f13869d.g() ? 1 : 0), iOTResponse, this.f13869d.c());
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) c.this.B8()).B0(false);
            }
        }
    }

    c(zd0.a aVar, AppManager appManager, Executor executor, com.tplink.hellotp.domain.device.alertsound.a aVar2, i8.a aVar3, com.tplink.hellotp.domain.device.common.c cVar) {
        super(aVar, cVar);
        this.f13861p = c.class.getSimpleName();
        this.f13856f = aVar;
        this.f13858i = appManager;
        this.f13857g = executor;
        this.f13859k = aVar2;
        aVar2.c(this);
        this.f13860o = aVar3;
        aVar3.c(this);
    }

    private void H8(DeviceContext deviceContext, AlertSoundState alertSoundState) {
        SetAudioStateRequest setAudioStateRequest = new SetAudioStateRequest();
        if (alertSoundState.c() != null) {
            setAudioStateRequest.setId(alertSoundState.c().getId());
            setAudioStateRequest.setValue(Integer.valueOf(alertSoundState.g() ? 1 : 0));
            J8(setAudioStateRequest, deviceContext, alertSoundState);
        } else if (C8()) {
            ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) B8()).Cc(AlertSoundState.b(alertSoundState).h(!alertSoundState.g()).f());
            ((com.tplink.hellotp.features.device.detail.hubdevice.camera.b) B8()).T(IOTResponse.builder().exception(new MandatoryParameterMissingException("Missing specifying audio file")).build());
        }
    }

    private void I8(DeviceContext deviceContext, AlertSoundState alertSoundState) {
        this.f13859k.u0(deviceContext, alertSoundState.g()).c(new d(new b.C0358b().g(deviceContext).j(td0.c.o(this.f13856f)).i(Boolean.TRUE).f(), alertSoundState));
    }

    private void J8(Request request, DeviceContext deviceContext, AlertSoundState alertSoundState) {
        IOTContext iOTContextI = td0.c.i(this.f13856f, deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(request).withIotContext(iOTContextI).build();
        try {
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
            if (smartDeviceResolve == null) {
                return;
            }
            smartDeviceResolve.invoke(iOTRequestBuild, new e(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), alertSoundState, deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(this.f13861p, r.d(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(DeviceContext deviceContext, Integer num, IOTResponse iOTResponse, AudioFile audioFile) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractHub.setAudioState).d("value", num).e("value_2", audioFile != null ? audioFile.getId() : null).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", "device_detail").g(AnalyticsUtil.a(deviceContext)).h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L8(DeviceContext deviceContext, int i11) {
        HubDeviceState hubDeviceState = (HubDeviceState) td0.b.e(deviceContext, HubDeviceState.class);
        if (hubDeviceState == null) {
            return;
        }
        hubDeviceState.setAlertSoundDuration(Integer.valueOf(i11));
        this.f13858i.i0(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.hubdevice.camera.a
    public void M1(DeviceContext deviceContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GetAudioStateRequest());
        arrayList.add(new GetSirenStateRequest());
        vd0.b bVar = new vd0.b();
        bVar.b(arrayList);
        IOTContext iOTContextI = td0.c.i(this.f13856f, deviceContext);
        new vd0.a(this.f13857g).d(IOTRequest.builder().withRequest(bVar).withIotContext(iOTContextI).build(), new b(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext));
    }

    @Override // com.tplink.hellotp.features.device.detail.hubdevice.camera.a
    public void S0(DeviceContext deviceContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GetSirenConfigRequest());
        arrayList.add(new GetAudioConfigRequest());
        vd0.b bVar = new vd0.b();
        bVar.b(arrayList);
        IOTContext iOTContextI = td0.c.i(this.f13856f, deviceContext);
        new vd0.a(this.f13857g).d(IOTRequest.builder().withRequest(bVar).withIotContext(iOTContextI).build(), new C0257c(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext));
        this.f13860o.N0();
    }

    @Override // com.tplink.hellotp.features.device.detail.hubdevice.camera.a
    public void X0(DeviceContext deviceContext, AlertSoundState alertSoundState) {
        if (alertSoundState.e() == AlertSoundState.Source.SIREN) {
            I8(deviceContext, alertSoundState);
        } else {
            H8(deviceContext, alertSoundState);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.hubdevice.camera.a
    public void h8(DeviceContext deviceContext) {
        GetAudioFilesRequest getAudioFilesRequest = new GetAudioFilesRequest();
        IOTContext iOTContextI = td0.c.i(this.f13856f, deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(getAudioFilesRequest).withIotContext(iOTContextI).build();
        try {
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
            if (smartDeviceResolve == null) {
                return;
            }
            smartDeviceResolve.invoke(iOTRequestBuild, new a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f()));
        } catch (UnknownDeviceException e11) {
            r.b(this.f13861p, r.d(e11));
        }
    }
}
