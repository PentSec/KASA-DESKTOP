package com.tplink.hellotp.features.devicesettings.camera.patrolsettings;

import android.content.res.Resources;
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
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.GetAllPresetRequest;
import com.tplinkra.iot.devices.camera.impl.GetAllPresetResponse;
import com.tplinkra.iot.devices.camera.impl.GetPatrolIsEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetPatrolIsEnableResponse;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import com.tplinkra.iot.devices.camera.impl.SetPatrolIsEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetPatrolIsEnableResponse;
import java.util.ArrayList;
import java.util.List;
import sf.a;
import u7.p;

/* JADX INFO: compiled from: KCPatrolModeSettingPresentor.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<rf.b> implements rf.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Integer f16497f = -41211;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f16498g = a.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartDevice f16499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f16500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOTContext f16501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f16502e;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.patrolsettings.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KCPatrolModeSettingPresentor.java */
    class C0287a extends com.tplink.hellotp.util.c {
        C0287a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(a.f16498g, "Get Siren Config Request: onComplete ");
            if (td0.c.c(iOTResponse, GetPatrolIsEnableResponse.class)) {
                GetPatrolIsEnableResponse getPatrolIsEnableResponse = (GetPatrolIsEnableResponse) iOTResponse.getData();
                CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(a.this.f16500c, CameraDeviceState.class);
                if (cameraDeviceState != null) {
                    cameraDeviceState.setPatrolModeOn(getPatrolIsEnableResponse.getEnable());
                }
                if (a.this.C8()) {
                    a.this.B8().Ng(getPatrolIsEnableResponse.getEnable().booleanValue());
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a(a.f16498g, "Get Siren Config Request: onException " + iOTResponse.getErrorCode());
            if (a.this.C8()) {
                a.this.B8().b(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(a.f16498g, "Get Siren Config Request: onFailed " + iOTResponse.getErrorCode());
            if (a.this.C8()) {
                a.this.B8().b(td0.c.j(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: KCPatrolModeSettingPresentor.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f16504d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f16504d = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(a.f16498g, "Set Patrol Mode: onComplete ");
            if (td0.c.c(iOTResponse, SetPatrolIsEnableResponse.class)) {
                CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(a.this.f16500c, CameraDeviceState.class);
                if (cameraDeviceState != null) {
                    cameraDeviceState.setPatrolModeOn(Boolean.valueOf(this.f16504d));
                }
                if (a.this.C8()) {
                    a.this.B8().Ng(this.f16504d);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a(a.f16498g, "Set Patrol  Mode: onException " + iOTResponse.getErrorCode());
            if (a.this.C8()) {
                a.this.B8().b(td0.c.k(iOTResponse));
                a.this.B8().Ng(!this.f16504d);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(a.f16498g, "Set Patrol  Mode: onFailed " + iOTResponse.getErrorCode());
            if (a.this.C8()) {
                a.this.B8().Ng(!this.f16504d);
                if (Utils.J(iOTResponse.getErrorCode(), 0) == a.f16497f.intValue()) {
                    a.this.B8().nc();
                } else {
                    a.this.B8().b(td0.c.j(iOTResponse));
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            a aVar = a.this;
            aVar.J8(aVar.f16500c, this.f16504d, iOTResponse);
        }
    }

    /* JADX INFO: compiled from: KCPatrolModeSettingPresentor.java */
    class c extends com.tplink.hellotp.util.c {
        c(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(a.f16498g, "Get All Preset: onComplete ");
            if (td0.c.c(iOTResponse, GetAllPresetResponse.class)) {
                GetAllPresetResponse getAllPresetResponse = (GetAllPresetResponse) iOTResponse.getData();
                if (a.this.C8()) {
                    List<PresetAttribute> listing = getAllPresetResponse.getListing();
                    KCPatrolModeSettingFragment.f16472z = getAllPresetResponse.getMaximum().intValue();
                    a.this.B8().ee(a.this.I8(listing));
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a(a.f16498g, "Get All Preset: onException " + iOTResponse.getErrorCode());
            if (a.this.C8()) {
                a.this.B8().b(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(a.f16498g, "Get All Preset: onFailed " + iOTResponse.getErrorCode());
            if (a.this.C8()) {
                a.this.B8().b(td0.c.j(iOTResponse));
            }
        }
    }

    a(DeviceContext deviceContext, UserContext userContext, Resources resources) {
        this.f16500c = deviceContext;
        this.f16501d = new IOTContextImpl(userContext, deviceContext);
        this.f16502e = resources;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<sf.a> I8(List<PresetAttribute> list) {
        zd0.a aVarR = zd0.a.r();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 1; i11 <= KCPatrolModeSettingFragment.f16472z; i11++) {
            boolean z11 = false;
            for (PresetAttribute presetAttribute : list) {
                if (presetAttribute.getIndex().intValue() == i11) {
                    presetAttribute.setPresetSnapshotUrl(li.a.a(presetAttribute.getApiServerURL(), presetAttribute.getPath(), aVarR.Y(), aVarR.X(), aVarR.K()));
                    arrayList.add(new a.C0724a().i(true).k(presetAttribute.getIndex()).l(presetAttribute.getName()).m(presetAttribute.getPath()).o(presetAttribute.getWaitTime()).n(presetAttribute.getPresetSnapshotUrl()).j(presetAttribute.getApiServerURL()).h());
                    z11 = true;
                }
            }
            if (!z11) {
                arrayList.add(new a.C0724a().l(this.f16502e.getString(p.patrol_viewpoint_default_name, Integer.valueOf(i11))).i(false).h());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8(DeviceContext deviceContext, boolean z11, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(AnalyticsUtil.f(deviceContext, "device_settings", Boolean.valueOf(z11), iOTResponse));
    }

    @Override // rf.a
    public void O5(boolean z11) {
        SetPatrolIsEnableRequest setPatrolIsEnableRequest = new SetPatrolIsEnableRequest();
        setPatrolIsEnableRequest.setEnable(Boolean.valueOf(z11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(this.f16501d).withRequest(setPatrolIsEnableRequest).build();
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, this.f16500c);
        this.f16499b = smartDeviceResolve;
        if (smartDeviceResolve == null) {
            C8();
        } else {
            this.f16499b.invoke(iOTRequestBuild, new b(new b.C0358b().g(this.f16500c).j(this.f16501d.getUserContext()).i(Boolean.FALSE).f(), z11));
        }
    }

    @Override // rf.a
    public void Y7() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(this.f16501d).withRequest(new GetPatrolIsEnableRequest()).build();
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, this.f16500c);
        this.f16499b = smartDeviceResolve;
        if (smartDeviceResolve == null) {
            return;
        }
        this.f16499b.invoke(iOTRequestBuild, new C0287a(new b.C0358b().g(this.f16500c).j(this.f16501d.getUserContext()).i(Boolean.FALSE).f()));
    }

    @Override // rf.a
    public void t2() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(this.f16501d).withRequest(new GetAllPresetRequest()).build();
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, this.f16500c);
        this.f16499b = smartDeviceResolve;
        if (smartDeviceResolve == null) {
            return;
        }
        this.f16499b.invoke(iOTRequestBuild, new c(new b.C0358b().g(this.f16500c).j(this.f16501d.getUserContext()).i(Boolean.FALSE).f()));
    }
}
