package com.tplink.hellotp.features.device.detail.light.picker.components.rgblight;

import ae.f;
import android.util.Log;
import androidx.databinding.library.baseAdapters.BR;
import cn.n;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import zc.b;

/* JADX INFO: compiled from: RgbLightPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends com.tplink.hellotp.ui.mvp.a<b> implements zc.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14044f = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f14045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f14046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f14047d = new n(1.0d, 30.0d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f14048e = new n(1.0d, 3000.0d);

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.picker.components.rgblight.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RgbLightPresenter.java */
    class C0259a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f14049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14050e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f14051f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ LightState f14052g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0259a(com.tplink.hellotp.util.b bVar, boolean z11, DeviceContext deviceContext, DeviceContextImpl deviceContextImpl, LightState lightState) {
            super(bVar);
            this.f14049d = z11;
            this.f14050e = deviceContext;
            this.f14051f = deviceContextImpl;
            this.f14052g = lightState;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            LightState lightState = ((TransitionLightStateResponse) iOTResponse.getData()).getLightState();
            if (this.f14049d) {
                a.this.G8(this.f14050e, lightState);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f14044f, Log.getStackTraceString(iOTResponse.getException()));
            a.this.f14048e.a();
            if (a.this.C8() && this.f14049d) {
                a.this.B8().T(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f14044f, "Could not transition color");
            if (!f.a(this.f14051f, iOTResponse)) {
                a.this.f14048e.a();
                if (a.this.C8() && this.f14049d) {
                    a.this.B8().T(iOTResponse);
                    return;
                }
                return;
            }
            r.g(a.f14044f, "Ignoring false positive onFailed for transition color");
            LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.f14050e, LightDeviceState.class);
            if (lightDeviceState == null || lightDeviceState.getLightState() == null) {
                return;
            }
            LightState lightState = lightDeviceState.getLightState();
            lightState.setHue(this.f14052g.getHue());
            lightState.setSaturation(this.f14052g.getSaturation());
            lightState.setMode(LightMode.NORMAL);
            lightState.setRelayState(1);
            if (this.f14049d) {
                a.this.G8(this.f14050e, lightState);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            LightDeviceState lightDeviceState;
            if (td0.c.q(iOTResponse) || f.a(this.f14051f, iOTResponse)) {
                return;
            }
            a.this.f14048e.a();
            if (!a.this.C8() || !this.f14049d || (lightDeviceState = (LightDeviceState) td0.b.e(this.f14050e, LightDeviceState.class)) == null || lightDeviceState.getLightState() == null) {
                return;
            }
            a.this.B8().I(lightDeviceState.getLightState(), false);
        }
    }

    a(zd0.a aVar, AppManager appManager) {
        this.f14045b = aVar;
        this.f14046c = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(DeviceContext deviceContext, LightState lightState) {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState != null && lightState != null) {
            lightDeviceState.setLightState(lightState);
        }
        this.f14046c.i0(deviceContext);
    }

    @Override // zc.a
    public void f(DeviceContext deviceContext, LightState lightState, boolean z11) {
        if (z11 || (!this.f14047d.c() && this.f14048e.b())) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
            deviceContextImpl.setProtocol(Protocol.UDP);
            IOTContext iOTContextI = td0.c.i(this.f14045b, deviceContextImpl);
            TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
            transitionLightStateRequest.setMode(LightMode.NORMAL);
            transitionLightStateRequest.setTransitionPeriod(Integer.valueOf(BR.onBoardingViewModel));
            transitionLightStateRequest.setIgnoreDefault(1);
            transitionLightStateRequest.setRelayState(1);
            if (lightState.getHue() != null || lightState.getSaturation() != null) {
                transitionLightStateRequest.setColorTemperature(0);
                transitionLightStateRequest.setHue(lightState.getHue());
                transitionLightStateRequest.setSaturation(lightState.getSaturation());
            }
            try {
                DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel())).invoke(new IOTRequest(iOTContextI, transitionLightStateRequest), new C0259a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), z11, deviceContext, deviceContextImpl, lightState));
            } catch (Exception e11) {
                r.b(f14044f, Log.getStackTraceString(e11));
            }
        }
    }
}
