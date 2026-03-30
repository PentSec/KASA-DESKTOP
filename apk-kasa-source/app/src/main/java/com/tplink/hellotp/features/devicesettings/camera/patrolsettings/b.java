package com.tplink.hellotp.features.devicesettings.camera.patrolsettings;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;
import com.tplinkra.iot.devices.camera.impl.EditPresetRequest;
import com.tplinkra.iot.devices.camera.impl.EditPresetResponse;
import rf.c;
import rf.d;

/* JADX INFO: compiled from: SetPresetNameAndDurationPresentor.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.tplink.hellotp.ui.mvp.a<d> implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16516e = com.tplink.hellotp.features.devicesettings.camera.patrolsettings.a.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartDevice f16517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f16518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOTContext f16519d;

    /* JADX INFO: compiled from: SetPresetNameAndDurationPresentor.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ sf.a f16520d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, sf.a aVar) {
            super(bVar);
            this.f16520d = aVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(b.f16516e, "Get Siren Config Request: onComplete ");
            if (td0.c.c(iOTResponse, EditPresetResponse.class) && b.this.C8()) {
                b.this.B8().ob(this.f16520d);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (b.this.C8()) {
                b.this.B8().b(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(b.f16516e, "Get Siren Config Request: onFailed " + iOTResponse.getErrorCode());
            if (b.this.C8()) {
                b.this.B8().b(td0.c.j(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            b.this.F8(this.f16520d.a().intValue(), this.f16520d.c(), this.f16520d.e().intValue(), iOTResponse);
        }
    }

    b(DeviceContext deviceContext, UserContext userContext) {
        this.f16518c = deviceContext;
        this.f16519d = new IOTContextImpl(userContext, deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(int i11, String str, int i12, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractPanTiltZoomCamera.editPreset).c("value", i11).c("value_2", i12).e("value_3", str).c("error_code", AnalyticsUtil.e(iOTResponse)).g(AnalyticsUtil.a(this.f16518c)).h());
    }

    @Override // rf.c
    public void n4(sf.a aVar) {
        EditPresetRequest editPresetRequest = new EditPresetRequest();
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(this.f16519d).withRequest(editPresetRequest).build();
        editPresetRequest.setName(aVar.c());
        editPresetRequest.setIndex(aVar.a());
        editPresetRequest.setWaitTime(aVar.e());
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, this.f16518c);
        this.f16517b = smartDeviceResolve;
        if (smartDeviceResolve == null) {
            return;
        }
        this.f16517b.invoke(iOTRequestBuild, new a(new b.C0358b().g(this.f16518c).j(this.f16519d.getUserContext()).i(Boolean.FALSE).f(), aVar));
    }
}
