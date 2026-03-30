package com.tplink.hellotp.features.device.detail.light.picker;

import ae.f;
import android.util.Log;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.SetPreferredStateRequest;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: LightPickerPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.device.detail.light.picker.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f13959d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UserContext f13960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f13961c;

    /* JADX INFO: compiled from: LightPickerPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13962d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ LightState f13963e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, LightState lightState) {
            super(bVar);
            this.f13962d = deviceContext;
            this.f13963e = lightState;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            f.y(this.f13962d, this.f13963e);
            c.this.f13961c.i0(this.f13962d);
            if (c.this.C8()) {
                c.this.B8().Mf(false);
                c.this.B8().Hd();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f13959d, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().Mf(false);
                c.this.B8().l(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f13959d, "onFailed change presetStates");
            if (c.this.C8()) {
                c.this.B8().Mf(false);
                c.this.B8().l(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().Mf(false);
            }
        }
    }

    c(UserContext userContext, AppManager appManager) {
        this.f13960b = userContext;
        this.f13961c = appManager;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.a
    public void B(DeviceContext deviceContext, LightState lightState) {
        IOTContext iOTContextB = ContextFactory.b(this.f13960b, deviceContext);
        SetPreferredStateRequest setPreferredStateRequest = new SetPreferredStateRequest();
        setPreferredStateRequest.setLightState(lightState);
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))).invoke(IOTRequest.builder().withRequest(setPreferredStateRequest).withIotContext(iOTContextB).build(), new a(new b.C0358b().g(deviceContext).j(iOTContextB.getUserContext()).i(Boolean.TRUE).f(), deviceContext, lightState));
        } catch (Exception e11) {
            r.b(f13959d, Log.getStackTraceString(e11));
        }
    }
}
