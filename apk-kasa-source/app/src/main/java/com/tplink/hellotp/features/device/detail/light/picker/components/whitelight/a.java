package com.tplink.hellotp.features.device.detail.light.picker.components.whitelight;

import ad.b;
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

/* JADX INFO: compiled from: WhiteLightPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends com.tplink.hellotp.ui.mvp.a<b> implements ad.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14071f = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f14072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f14073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f14074d = new n(1.0d, 30.0d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f14075e = new n(1.0d, 3000.0d);

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.picker.components.whitelight.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WhiteLightPresenter.java */
    class C0260a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f14076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f14078f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ LightState f14079g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0260a(com.tplink.hellotp.util.b bVar, boolean z11, DeviceContext deviceContext, DeviceContextImpl deviceContextImpl, LightState lightState) {
            super(bVar);
            this.f14076d = z11;
            this.f14077e = deviceContext;
            this.f14078f = deviceContextImpl;
            this.f14079g = lightState;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            LightState lightState = ((TransitionLightStateResponse) iOTResponse.getData()).getLightState();
            if (this.f14076d) {
                a.this.G8(this.f14077e, lightState);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f14071f, Log.getStackTraceString(iOTResponse.getException()));
            if (a.this.C8() && this.f14076d) {
                a.this.B8().T(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f14071f, "Could not transition temperature");
            if (!f.a(this.f14078f, iOTResponse)) {
                if (a.this.C8() && this.f14076d) {
                    a.this.B8().T(iOTResponse);
                    return;
                }
                return;
            }
            r.g(a.f14071f, "Ignoring false positive onFailed for transition color");
            LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.f14077e, LightDeviceState.class);
            if (lightDeviceState == null || lightDeviceState.getLightState() == null) {
                return;
            }
            LightState lightState = lightDeviceState.getLightState();
            lightState.setColorTemperature(this.f14079g.getColorTemperature());
            lightState.setMode(LightMode.NORMAL);
            lightState.setRelayState(1);
            if (this.f14076d) {
                a.this.G8(this.f14077e, lightState);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            LightDeviceState lightDeviceState;
            if (td0.c.q(iOTResponse) || f.a(this.f14078f, iOTResponse)) {
                return;
            }
            a.this.f14075e.a();
            if (!a.this.C8() || !this.f14076d || (lightDeviceState = (LightDeviceState) td0.b.e(this.f14077e, LightDeviceState.class)) == null || lightDeviceState.getLightState() == null) {
                return;
            }
            a.this.B8().I(lightDeviceState.getLightState(), false);
        }
    }

    a(zd0.a aVar, AppManager appManager) {
        this.f14072b = aVar;
        this.f14073c = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(DeviceContext deviceContext, LightState lightState) {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState != null && lightState != null) {
            lightDeviceState.setLightState(lightState);
        }
        this.f14073c.i0(deviceContext);
    }

    @Override // ad.a
    public void f(DeviceContext deviceContext, LightState lightState, boolean z11) {
        if (z11 || (!this.f14074d.c() && this.f14075e.b())) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
            deviceContextImpl.setProtocol(Protocol.UDP);
            IOTContext iOTContextI = td0.c.i(this.f14072b, deviceContextImpl);
            TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
            transitionLightStateRequest.setMode(LightMode.NORMAL);
            transitionLightStateRequest.setTransitionPeriod(Integer.valueOf(BR.onBoardingViewModel));
            transitionLightStateRequest.setIgnoreDefault(1);
            transitionLightStateRequest.setRelayState(1);
            if (lightState.getColorTemperature() != null) {
                transitionLightStateRequest.setColorTemperature(lightState.getColorTemperature());
                transitionLightStateRequest.setHue(0);
                transitionLightStateRequest.setSaturation(0);
            }
            try {
                DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel())).invoke(new IOTRequest(iOTContextI, transitionLightStateRequest), new C0260a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), z11, deviceContext, deviceContextImpl, lightState));
            } catch (Exception e11) {
                r.b(f14071f, Log.getStackTraceString(e11));
            }
        }
    }
}
