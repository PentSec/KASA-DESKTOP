package com.tplink.hellotp.features.device.detail.dimmer.preset;

import ae.f;
import android.util.Log;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;

/* JADX INFO: compiled from: SmartDimmerPresetSelectionPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.device.detail.dimmer.preset.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f13556d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f13557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f13558c;

    /* JADX INFO: compiled from: SmartDimmerPresetSelectionPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LightState f13559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13560e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f13561f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, LightState lightState, DeviceContext deviceContext, DeviceContextImpl deviceContextImpl) {
            super(bVar);
            this.f13559d = lightState;
            this.f13560e = deviceContext;
            this.f13561f = deviceContextImpl;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.G8(this.f13559d)) {
                return;
            }
            c.this.H8(this.f13560e, this.f13559d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f13556d, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f13556d, "Could not transition dimmer state");
            if (f.a(this.f13561f, iOTResponse)) {
                r.g(c.f13556d, "Ignoring false positive onFailed for transition dimmer");
                LightState lightStateS = f.s(this.f13560e);
                if (lightStateS == null || c.this.G8(this.f13559d)) {
                    return;
                }
                lightStateS.setBrightness(this.f13559d.getBrightness());
                lightStateS.setHue(this.f13559d.getHue());
                lightStateS.setSaturation(this.f13559d.getSaturation());
                lightStateS.setMode(LightMode.NORMAL);
                lightStateS.setRelayState(1);
                c.this.H8(this.f13560e, lightStateS);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().u();
            }
        }
    }

    c(zd0.a aVar, AppManager appManager) {
        this.f13557b = aVar;
        this.f13558c = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G8(LightState lightState) {
        return (lightState == null || lightState.getMode() == null || lightState.getMode() != LightMode.GENTLE_ON_OFF) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H8(DeviceContext deviceContext, LightState lightState) {
        SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(deviceContext, SmartDimmerDeviceState.class);
        if (smartDimmerDeviceState == null) {
            return;
        }
        smartDimmerDeviceState.setBrightness(lightState.getBrightness());
        smartDimmerDeviceState.setRelayState(lightState.getRelayState());
        this.f13558c.i0(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.preset.a
    public void Y2(DeviceContext deviceContext, LightState lightState) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setProtocol(Protocol.UDP);
        IOTContext iOTContextI = td0.c.i(this.f13557b, deviceContextImpl);
        SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
        setBrightnessRequest.setBrightness(Integer.valueOf(Utils.J(lightState.getBrightness(), 1)));
        setBrightnessRequest.setTransitionPeriod(lightState.getTransitionPeriod());
        if (lightState.getMode() != null) {
            setBrightnessRequest.setMode(lightState.getMode().getValue());
        }
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(new IOTRequest.RequestBuilder().withIotContext(iOTContextI).withRequest(setBrightnessRequest).build(), new a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), lightState, deviceContext, deviceContextImpl));
        } catch (Exception e11) {
            r.b(f13556d, Log.getStackTraceString(e11));
        }
    }
}
