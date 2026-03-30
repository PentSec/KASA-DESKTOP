package com.tplink.hellotp.features.device.detail.light.zdevice;

import android.util.Log;
import com.tplink.hellotp.features.device.detail.light.common.f;
import com.tplink.hellotp.features.device.detail.light.common.h;
import com.tplink.hellotp.features.device.e;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;

/* JADX INFO: compiled from: IOTRouterSmartBulbDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends h<f> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f14396s = "a";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AppManager f14397q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final zd0.a f14398r;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.zdevice.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IOTRouterSmartBulbDetailPresenter.java */
    class C0264a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14399d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f14400e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0264a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, boolean z11) {
            super(bVar);
            this.f14399d = deviceContext;
            this.f14400e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            TransitionLightStateResponse transitionLightStateResponse = (TransitionLightStateResponse) iOTResponse.getData();
            a.this.J8(this.f14399d, transitionLightStateResponse.getLightState());
            if (a.this.C8()) {
                ((f) a.this.B8()).K1(this.f14400e, false, true);
                ((f) a.this.B8()).I(transitionLightStateResponse.getLightState(), true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f14396s, Log.getStackTraceString(iOTResponse.getException()));
            if (IOTResponseStatus.TIMEOUT.equals(iOTResponse.getStatus()) && a.this.C8()) {
                ((f) a.this.B8()).l(iOTResponse);
                LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.f14399d, LightDeviceState.class);
                if (lightDeviceState != null) {
                    ((f) a.this.B8()).K1(a.this.F8(lightDeviceState.getLightState()), false, true);
                    ((f) a.this.B8()).I(lightDeviceState.getLightState(), false);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f14396s, "Could not transition relay state");
            if (a.this.C8()) {
                ((f) a.this.B8()).l(iOTResponse);
                LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.f14399d, LightDeviceState.class);
                if (lightDeviceState != null) {
                    ((f) a.this.B8()).K1(a.this.F8(lightDeviceState.getLightState()), false, true);
                    ((f) a.this.B8()).I(lightDeviceState.getLightState(), true);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void i(IOTResponse iOTResponse) {
            super.i(iOTResponse);
            TransitionLightStateResponse transitionLightStateResponse = (TransitionLightStateResponse) iOTResponse.getData();
            a.this.J8(this.f14399d, transitionLightStateResponse.getLightState());
            if (a.this.C8()) {
                ((f) a.this.B8()).K1(this.f14400e, true, true);
                ((f) a.this.B8()).I(transitionLightStateResponse.getLightState(), true);
            }
        }
    }

    /* JADX INFO: compiled from: IOTRouterSmartBulbDetailPresenter.java */
    class b extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14402d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f14402d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            LightState lightState;
            boolean zQ;
            super.d(iOTResponse);
            td0.c.c(iOTResponse, GetDeviceContextResponse.class);
            DeviceContext deviceContext = ((GetDeviceContextResponse) iOTResponse.getData()).getDeviceContext();
            LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
            if (lightDeviceState != null) {
                lightState = lightDeviceState.getLightState();
                if (lightState != null) {
                    a.this.J8(deviceContext, lightState);
                }
            } else {
                lightState = null;
            }
            if (a.this.C8()) {
                if (lightDeviceState != null) {
                    zQ = td0.b.q(deviceContext);
                    if (td0.b.r(deviceContext)) {
                        ((f) a.this.B8()).l(new IOTResponse(IOTResponseStatus.TIMEOUT));
                    }
                } else {
                    zQ = false;
                }
                ((f) a.this.B8()).K1(a.this.F8(lightState), zQ, true);
                ((f) a.this.B8()).I(lightState, true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            LightDeviceState lightDeviceState;
            super.f(iOTResponse);
            r.b(a.f14396s, Log.getStackTraceString(iOTResponse.getException()));
            if (IOTResponseStatus.TIMEOUT.equals(iOTResponse.getStatus()) && a.this.C8() && (lightDeviceState = (LightDeviceState) td0.b.e(this.f14402d, LightDeviceState.class)) != null) {
                ((f) a.this.B8()).K1(a.this.F8(lightDeviceState.getLightState()), false, true);
                ((f) a.this.B8()).I(lightDeviceState.getLightState(), false);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f14396s, "Could not load lightstate");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void i(IOTResponse iOTResponse) {
            LightState lightState;
            super.i(iOTResponse);
            DeviceContext deviceContext = ((GetDeviceContextResponse) iOTResponse.getData()).getDeviceContext();
            LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
            if (lightDeviceState != null) {
                lightState = lightDeviceState.getLightState();
                if (lightState != null) {
                    a.this.J8(deviceContext, lightState);
                }
            } else {
                lightState = null;
            }
            if (a.this.C8()) {
                ((f) a.this.B8()).K1(a.this.F8(lightState), true, true);
                ((f) a.this.B8()).I(lightState, true);
            }
        }
    }

    a(zd0.a aVar, AppManager appManager, com.tplink.hellotp.domain.device.light.b bVar, com.tplink.hellotp.domain.device.light.a aVar2, com.tplink.hellotp.domain.device.common.c cVar) {
        super(aVar, appManager, new e(), bVar, aVar2, cVar);
        this.f14398r = aVar;
        this.f14397q = appManager;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.h, com.tplink.hellotp.features.device.detail.light.common.e
    public void H2(DeviceContext deviceContext) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setProtocol(Protocol.TCP);
        IOTContext iOTContextI = td0.c.i(this.f14398r, deviceContextImpl);
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))).invoke(new IOTRequest(iOTContextI, new GetDeviceContextRequest()), new b(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext));
        } catch (Exception e11) {
            r.b(f14396s, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.h, com.tplink.hellotp.features.device.detail.light.common.e
    public void p(DeviceContext deviceContext, boolean z11) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setProtocol(Protocol.TCP);
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setTransitionPeriod(0);
        transitionLightStateRequest.setRelayState(Integer.valueOf(z11 ? 1 : 0));
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        transitionLightStateRequest.setIgnoreDefault(0);
        IOTContext iOTContextI = td0.c.i(this.f14398r, deviceContextImpl);
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))).invoke(new IOTRequest(iOTContextI, transitionLightStateRequest), new C0264a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext, z11));
        } catch (Exception e11) {
            r.b(f14396s, Log.getStackTraceString(e11));
        }
    }
}
