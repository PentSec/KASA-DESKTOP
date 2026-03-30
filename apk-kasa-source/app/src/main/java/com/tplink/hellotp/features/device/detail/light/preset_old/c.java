package com.tplink.hellotp.features.device.detail.light.preset_old;

import ae.f;
import android.util.Log;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: LightPresetSelectionPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.device.detail.light.preset_old.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14381d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UserContext f14382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f14383c;

    /* JADX INFO: compiled from: LightPresetSelectionPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14384d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f14385e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ LightState f14386f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, DeviceContextImpl deviceContextImpl, LightState lightState) {
            super(bVar);
            this.f14384d = deviceContext;
            this.f14385e = deviceContextImpl;
            this.f14386f = lightState;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            c.this.F8(this.f14384d, ((TransitionLightStateResponse) iOTResponse.getData()).getLightState());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f14381d, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14381d, "Could not transition light state");
            if (f.a(this.f14385e, iOTResponse)) {
                r.g(c.f14381d, "Ignoring false positive onFailed for transition color");
                LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.f14384d, LightDeviceState.class);
                if (lightDeviceState == null || lightDeviceState.getLightState() == null) {
                    return;
                }
                LightState lightState = lightDeviceState.getLightState();
                lightState.setBrightness(this.f14386f.getBrightness());
                lightState.setHue(this.f14386f.getHue());
                lightState.setSaturation(this.f14386f.getSaturation());
                lightState.setMode(LightMode.NORMAL);
                lightState.setRelayState(1);
                c.this.F8(this.f14384d, lightState);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().u();
            }
        }
    }

    c(UserContext userContext, AppManager appManager) {
        this.f14382b = userContext;
        this.f14383c = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(DeviceContext deviceContext, LightState lightState) {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState != null && lightState != null) {
            lightDeviceState.setLightState(lightState);
        }
        this.f14383c.i0(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset_old.a
    public void K3(DeviceContext deviceContext, LightState lightState) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setProtocol(Protocol.UDP);
        IOTContext iOTContextB = ContextFactory.b(this.f14382b, deviceContextImpl);
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        transitionLightStateRequest.setTransitionPeriod(Integer.valueOf(BR.onBoardingViewModel));
        transitionLightStateRequest.setIgnoreDefault(1);
        transitionLightStateRequest.setRelayState(1);
        if (lightState != null) {
            if (lightState.getMode() != null) {
                transitionLightStateRequest.setMode(lightState.getMode());
            }
            if (lightState.getBrightness() != null) {
                transitionLightStateRequest.setBrightness(lightState.getBrightness());
            }
            if (lightState.getColorTemperature() != null && lightState.getColorTemperature().intValue() > 0) {
                transitionLightStateRequest.setColorTemperature(lightState.getColorTemperature());
                transitionLightStateRequest.setHue(0);
                transitionLightStateRequest.setSaturation(0);
            } else if (lightState.getHue() != null && lightState.getSaturation() != null) {
                transitionLightStateRequest.setColorTemperature(0);
                transitionLightStateRequest.setHue(lightState.getHue());
                transitionLightStateRequest.setSaturation(lightState.getSaturation());
            }
        }
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))).invoke(new IOTRequest(iOTContextB, transitionLightStateRequest), new a(new b.C0358b().g(deviceContext).j(iOTContextB.getUserContext()).i(Boolean.FALSE).f(), deviceContext, deviceContextImpl, lightState));
        } catch (Exception e11) {
            r.b(f14381d, Log.getStackTraceString(e11));
        }
    }
}
