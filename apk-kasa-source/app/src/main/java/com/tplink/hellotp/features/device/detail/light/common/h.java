package com.tplink.hellotp.features.device.detail.light.common;

import android.util.Log;
import com.tplink.hellotp.features.device.detail.light.common.f;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: compiled from: LightCommonDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class h<P extends f> extends rb.a<P> implements e<P> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f13927p = "h";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zd0.a f13928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AppManager f13929g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.light.b f13930i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.light.a f13931k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected com.tplink.hellotp.features.device.e f13932o;

    /* JADX INFO: compiled from: LightCommonDetailPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13933d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f13934e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, boolean z11) {
            super(bVar);
            this.f13933d = deviceContext;
            this.f13934e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            TransitionLightStateResponse transitionLightStateResponse = (TransitionLightStateResponse) iOTResponse.getData();
            LightState lightState = transitionLightStateResponse.getLightState();
            if ((DeviceRegistry.Light.KL430.equalsIgnoreCase(this.f13933d.getModel()) || DeviceRegistry.Light.KL400L5.equalsIgnoreCase(this.f13933d.getModel()) || DeviceRegistry.Light.KL400L10.equalsIgnoreCase(this.f13933d.getModel()) || DeviceRegistry.Light.KL420L5.equalsIgnoreCase(this.f13933d.getModel())) && (lightState = ae.f.t(this.f13933d, lightState)) != null) {
                lightState.setRelayState(Integer.valueOf(this.f13934e ? 1 : 0));
            }
            h.this.J8(this.f13933d, lightState);
            if (h.this.C8()) {
                ((f) h.this.B8()).Z2(this.f13934e, false, true, true);
                ((f) h.this.B8()).I(transitionLightStateResponse.getLightState(), true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(h.f13927p, Log.getStackTraceString(iOTResponse.getException()));
            if (h.this.C8()) {
                ((f) h.this.B8()).l(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(h.f13927p, "Could not transition relay state");
            if (h.this.C8()) {
                ((f) h.this.B8()).l(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (td0.c.q(iOTResponse)) {
                if (this.f13934e) {
                    h.this.H2(this.f13933d);
                }
            } else if (h.this.C8()) {
                ((f) h.this.B8()).K1(false, false, false);
                LightState lightStateS = ae.f.s(this.f13933d);
                if (lightStateS != null) {
                    ((f) h.this.B8()).I(lightStateS, false);
                }
            }
        }
    }

    /* JADX INFO: compiled from: LightCommonDetailPresenter.java */
    class b implements p000do.c<LightState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13936a;

        b(DeviceContext deviceContext) {
            this.f13936a = deviceContext;
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            r.b(h.f13927p, "Could not load light state");
            r.b(h.f13927p, r.d(th2));
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(LightState lightState) {
            if (lightState != null) {
                h.this.J8(this.f13936a, lightState);
                if (h.this.C8()) {
                    ((f) h.this.B8()).K1(h.this.F8(lightState), false, true);
                    ((f) h.this.B8()).I(lightState, true);
                }
            }
        }
    }

    protected h(zd0.a aVar, AppManager appManager, com.tplink.hellotp.features.device.e eVar, com.tplink.hellotp.domain.device.light.b bVar, com.tplink.hellotp.domain.device.light.a aVar2, com.tplink.hellotp.domain.device.common.c cVar) {
        super(aVar, cVar);
        this.f13928f = aVar;
        this.f13929g = appManager;
        this.f13932o = eVar;
        this.f13930i = bVar;
        bVar.c(this);
        this.f13931k = aVar2;
        aVar2.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G8(DeviceContextImpl deviceContextImpl, LightState lightState, DeviceContext deviceContext, boolean z11, IOTResponse iOTResponse) {
        try {
            if (!ae.f.a(deviceContextImpl, iOTResponse)) {
                IOTUtils.a(iOTResponse);
            }
            LightState lightStateT = (!IOTUtils.Q(iOTResponse) || ae.f.g(lightState)) ? null : ae.f.t(deviceContext, ((TransitionLightStateResponse) iOTResponse.getData()).getLightState());
            if (lightStateT == null) {
                lightStateT = ae.f.t(deviceContext, lightState);
            }
            if (lightStateT == null) {
                return;
            }
            r.f(f13927p, lightStateT.toString());
            J8(deviceContext, lightStateT);
            if (z11 && C8()) {
                ((f) B8()).I(lightStateT, true);
            }
        } catch (Exception e11) {
            r.b(f13927p, r.d(e11));
            this.f13932o.b();
            if (C8() && z11) {
                ((f) B8()).l(iOTResponse);
                LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
                if (lightDeviceState == null || lightDeviceState.getLightState() == null) {
                    return;
                }
                ((f) B8()).I(lightDeviceState.getLightState(), false);
            }
        }
    }

    private void H8(DeviceContext deviceContext) {
        LightDeviceState lightDeviceState;
        if (deviceContext == null || !C8() || (lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class)) == null) {
            return;
        }
        com.tplink.hellotp.features.device.d dVar = new com.tplink.hellotp.features.device.d(deviceContext);
        ((f) B8()).K1(F8(lightDeviceState.getLightState()), false, dVar.a());
        ((f) B8()).I(lightDeviceState.getLightState(), dVar.a());
    }

    protected boolean F8(LightState lightState) {
        return lightState != null && Integer.valueOf(Utils.J(lightState.getRelayState(), 0)).intValue() > 0;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.e
    public void H2(DeviceContext deviceContext) {
        H8(deviceContext);
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setProtocol(Protocol.TCP);
        this.f13930i.b(deviceContextImpl, false).c(new b(deviceContext));
    }

    public void I8(final DeviceContext deviceContext, final LightState lightState, String str, final boolean z11) {
        this.f13932o.e(deviceContext);
        if (z11 || !this.f13932o.d()) {
            final DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
            deviceContextImpl.setProtocol(Protocol.UDP);
            this.f13931k.O(deviceContextImpl, lightState, str).f(new p000do.f() { // from class: com.tplink.hellotp.features.device.detail.light.common.g
                @Override // p000do.f
                public final void onSuccess(Object obj) {
                    this.f13922a.G8(deviceContextImpl, lightState, deviceContext, z11, (IOTResponse) obj);
                }
            });
        }
    }

    protected void J8(DeviceContext deviceContext, LightState lightState) {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState != null && lightState != null) {
            lightDeviceState.setLightState(lightState);
        }
        this.f13929g.i0(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.e
    public void f(DeviceContext deviceContext, LightState lightState, boolean z11) {
        I8(deviceContext, lightState, "", z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.e
    public void p(DeviceContext deviceContext, boolean z11) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setProtocol(Protocol.TCP);
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setTransitionPeriod(0);
        transitionLightStateRequest.setRelayState(Integer.valueOf(z11 ? 1 : 0));
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        transitionLightStateRequest.setIgnoreDefault(0);
        IOTContext iOTContextI = td0.c.i(this.f13928f, deviceContextImpl);
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))).invoke(new IOTRequest(iOTContextI, transitionLightStateRequest), new a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext, z11));
        } catch (Exception e11) {
            r.b(f13927p, Log.getStackTraceString(e11));
        }
    }
}
