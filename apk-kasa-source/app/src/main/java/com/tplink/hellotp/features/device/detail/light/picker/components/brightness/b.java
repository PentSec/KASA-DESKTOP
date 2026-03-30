package com.tplink.hellotp.features.device.detail.light.picker.components.brightness;

import android.util.Log;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;

/* JADX INFO: compiled from: BrightnessBarPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class b extends com.tplink.hellotp.ui.mvp.a<Object> implements com.tplink.hellotp.features.device.detail.light.picker.components.brightness.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f14026c = "b";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Integer f14027d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Integer f14028e = Integer.valueOf(BR.onBoardingViewModel);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f14029b;

    /* JADX INFO: compiled from: BrightnessBarPresenter.java */
    class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f14030d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, AndroidResponseHandler androidResponseHandler) {
            super(bVar);
            this.f14030d = androidResponseHandler;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            AndroidResponseHandler androidResponseHandler = this.f14030d;
            if (androidResponseHandler != null) {
                androidResponseHandler.d(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(b.f14026c, Log.getStackTraceString(iOTResponse.getException()));
            AndroidResponseHandler androidResponseHandler = this.f14030d;
            if (androidResponseHandler != null) {
                androidResponseHandler.f(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(b.f14026c, "Could not transition brightness");
            AndroidResponseHandler androidResponseHandler = this.f14030d;
            if (androidResponseHandler != null) {
                androidResponseHandler.g(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            AndroidResponseHandler androidResponseHandler = this.f14030d;
            if (androidResponseHandler != null) {
                androidResponseHandler.h(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void i(IOTResponse iOTResponse) {
            r.a(b.f14026c, "Transition brightness in Progress");
            AndroidResponseHandler androidResponseHandler = this.f14030d;
            if (androidResponseHandler != null) {
                androidResponseHandler.i(iOTResponse);
            }
        }
    }

    b(zd0.a aVar) {
        this.f14029b = aVar;
    }

    private Integer E8(DeviceContext deviceContext) {
        return DeviceType.SMART_DIMMER == DeviceType.getDeviceTypeFrom(deviceContext) ? f14027d : f14028e;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.components.brightness.a
    public void t6(DeviceContext deviceContext, int i11, AndroidResponseHandler androidResponseHandler) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        if (td0.b.e0(deviceContext)) {
            deviceContextImpl.setProtocol(Protocol.TCP);
        } else {
            deviceContextImpl.setProtocol(Protocol.UDP);
        }
        IOTContext iOTContextI = td0.c.i(this.f14029b, deviceContextImpl);
        SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
        setBrightnessRequest.setBrightness(Integer.valueOf(i11));
        setBrightnessRequest.setTransitionPeriod(E8(deviceContext));
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContextImpl.getDeviceType(), td0.c.t(deviceContextImpl.getModel()))).invoke(new IOTRequest(iOTContextI, setBrightnessRequest), new a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), androidResponseHandler));
        } catch (Exception e11) {
            r.b(f14026c, Log.getStackTraceString(e11));
        }
    }
}
