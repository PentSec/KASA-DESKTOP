package mc;

import ae.f;
import android.util.Log;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartModeState;
import com.tplink.hellotp.features.device.detail.light.common.h;
import com.tplink.hellotp.features.device.e;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;

/* JADX INFO: compiled from: SmartDimmerDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends h<mc.b> implements mc.a<mc.b> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f82699v = "c";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final zd0.a f82700q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AppManager f82701r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.a f82702s;

    /* JADX INFO: compiled from: SmartDimmerDetailPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f82703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f82704e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, boolean z11) {
            super(bVar);
            this.f82703d = deviceContext;
            this.f82704e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, SetRelayStateResponse.class)) {
                ((mc.b) c.this.B8()).K1(false, false, false);
            }
            SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(this.f82703d, SmartDimmerDeviceState.class);
            if (smartDimmerDeviceState == null) {
                r.b(c.f82699v, "DeviceState not found");
                return;
            }
            LightState lightStateD = ae.b.d(smartDimmerDeviceState);
            lightStateD.setRelayState(Integer.valueOf(this.f82704e ? 1 : 0));
            c.this.J8(this.f82703d, lightStateD);
            if (c.this.C8()) {
                ((mc.b) c.this.B8()).Z2(this.f82704e, false, true, true);
                ((mc.b) c.this.B8()).I(lightStateD, true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f82699v, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                ((mc.b) c.this.B8()).l(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f82699v, "Could not transition rel ay state");
            if (c.this.C8()) {
                ((mc.b) c.this.B8()).l(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (td0.c.q(iOTResponse) || !c.this.C8()) {
                return;
            }
            ((mc.b) c.this.B8()).K1(false, false, false);
            LightState lightStateS = f.s(this.f82703d);
            if (lightStateS != null) {
                ((mc.b) c.this.B8()).I(lightStateS, false);
            }
        }
    }

    /* JADX INFO: compiled from: SmartDimmerDetailPresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, GetDeviceContextResponse.class)) {
                r.g(c.f82699v, "Response incorrect");
            }
            DeviceContext deviceContext = ((GetDeviceContextResponse) iOTResponse.getData()).getDeviceContext();
            LightState lightStateS = f.s(deviceContext);
            c.this.J8(deviceContext, lightStateS);
            if (c.this.C8()) {
                ((mc.b) c.this.B8()).K1(c.this.F8(lightStateS), false, true);
                ((mc.b) c.this.B8()).I(lightStateS, true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f82699v, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f82699v, "Could not load dimmer state");
        }
    }

    /* JADX INFO: renamed from: mc.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartDimmerDetailPresenter.java */
    class C0606c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f82707d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f82708e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ LightState f82709f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ DeviceContextImpl f82710g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0606c(com.tplink.hellotp.util.b bVar, boolean z11, DeviceContext deviceContext, LightState lightState, DeviceContextImpl deviceContextImpl) {
            super(bVar);
            this.f82707d = z11;
            this.f82708e = deviceContext;
            this.f82709f = lightState;
            this.f82710g = deviceContextImpl;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (this.f82707d) {
                SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(this.f82708e, SmartDimmerDeviceState.class);
                if (smartDimmerDeviceState == null) {
                    r.b(c.f82699v, "SmartDimmerDeviceState not found");
                    return;
                }
                smartDimmerDeviceState.setBrightness(this.f82709f.getBrightness());
                LightState lightStateD = ae.b.d(smartDimmerDeviceState);
                c.this.J8(this.f82708e, lightStateD);
                if (c.this.C8()) {
                    ((mc.b) c.this.B8()).I(lightStateD, true);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f82699v, Log.getStackTraceString(iOTResponse.getException()));
            ((h) c.this).f13932o.b();
            if (c.this.C8() && this.f82707d) {
                ((mc.b) c.this.B8()).l(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f82699v, "Failed to set Smart Dimmer setBrightnes");
            if (!f.a(this.f82710g, iOTResponse)) {
                ((h) c.this).f13932o.b();
                if (c.this.C8() && this.f82707d) {
                    ((mc.b) c.this.B8()).l(iOTResponse);
                    return;
                }
                return;
            }
            SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(this.f82708e, SmartDimmerDeviceState.class);
            if (smartDimmerDeviceState != null) {
                smartDimmerDeviceState.setBrightness(this.f82709f.getBrightness());
                LightState lightStateD = ae.b.d(smartDimmerDeviceState);
                c.this.J8(this.f82708e, lightStateD);
                if (this.f82707d && c.this.C8()) {
                    ((mc.b) c.this.B8()).I(lightStateD, true);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            SmartDimmerDeviceState smartDimmerDeviceState;
            super.h(iOTResponse);
            if (td0.c.q(iOTResponse) || f.a(this.f82710g, iOTResponse)) {
                return;
            }
            ((h) c.this).f13932o.b();
            if (!c.this.C8() || !this.f82707d || (smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(this.f82708e, SmartDimmerDeviceState.class)) == null || smartDimmerDeviceState.getBrightness() == null) {
                return;
            }
            ((mc.b) c.this.B8()).I(ae.b.d(smartDimmerDeviceState), false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void i(IOTResponse iOTResponse) {
            r.a(c.f82699v, "Transition brightness in Progress");
        }
    }

    /* JADX INFO: compiled from: SmartDimmerDetailPresenter.java */
    class d implements p000do.f<SmartModeState> {
        d() {
        }

        @Override // p000do.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(SmartModeState smartModeState) {
            if (c.this.C8()) {
                ((mc.b) c.this.B8()).z1(smartModeState);
            }
        }
    }

    public c(zd0.a aVar, AppManager appManager, com.tplink.hellotp.domain.device.light.b bVar, com.tplink.hellotp.domain.device.light.a aVar2, com.tplink.hellotp.domain.device.common.c cVar, com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.a aVar3) {
        super(aVar, appManager, new e(), bVar, aVar2, cVar);
        this.f82700q = aVar;
        this.f82701r = appManager;
        this.f82702s = aVar3;
        aVar3.c(this);
    }

    private void H8(DeviceContext deviceContext) {
        LightState lightStateS;
        if (deviceContext == null || !C8() || (lightStateS = f.s(deviceContext)) == null) {
            return;
        }
        com.tplink.hellotp.features.device.d dVar = new com.tplink.hellotp.features.device.d(deviceContext);
        ((mc.b) B8()).K1(F8(lightStateS), false, dVar.a());
        ((mc.b) B8()).I(lightStateS, dVar.a());
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.h, com.tplink.hellotp.features.device.detail.light.common.e
    public void H2(DeviceContext deviceContext) {
        H8(deviceContext);
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setProtocol(Protocol.TCP);
        GetDeviceContextRequest getDeviceContextRequest = new GetDeviceContextRequest();
        IOTContext iOTContextI = td0.c.i(this.f82700q, deviceContextImpl);
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()))).invoke(new IOTRequest.RequestBuilder().withRequest(getDeviceContextRequest).withIotContext(iOTContextI).build(), new b(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f()));
        } catch (Exception e11) {
            r.b(f82699v, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.h
    public void I8(DeviceContext deviceContext, LightState lightState, String str, boolean z11) {
        this.f13932o.e(deviceContext);
        if (z11 || !this.f13932o.d()) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
            deviceContextImpl.setProtocol(Protocol.UDP);
            IOTContext iOTContextI = td0.c.i(this.f82700q, deviceContextImpl);
            SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
            setBrightnessRequest.setBrightness(lightState.getBrightness());
            setBrightnessRequest.setTransitionPeriod(null);
            try {
                ((AbstractSmartDevice) DeviceFactory.resolve(deviceContextImpl.getDeviceType(), td0.c.t(deviceContextImpl.getModel()))).invoke(new IOTRequest(iOTContextI, setBrightnessRequest), new C0606c(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.FALSE).f(), z11, deviceContext, lightState, deviceContextImpl));
            } catch (Exception e11) {
                r.b(f82699v, Log.getStackTraceString(e11));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.hellotp.features.device.detail.light.common.h
    public void J8(DeviceContext deviceContext, LightState lightState) {
        SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(deviceContext, SmartDimmerDeviceState.class);
        if (smartDimmerDeviceState == null) {
            return;
        }
        smartDimmerDeviceState.setRelayState(lightState.getRelayState());
        smartDimmerDeviceState.setBrightness(lightState.getBrightness());
        this.f82701r.i0(deviceContext);
    }

    @Override // mc.a
    public void M(DeviceContext deviceContext) {
        this.f82702s.i0(deviceContext).f(new d());
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.h, com.tplink.hellotp.features.device.detail.light.common.e
    public void f(DeviceContext deviceContext, LightState lightState, boolean z11) {
        I8(deviceContext, lightState, "", z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.h, com.tplink.hellotp.features.device.detail.light.common.e
    public void p(DeviceContext deviceContext, boolean z11) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setProtocol(Protocol.TCP);
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z11 ? 1 : 0));
        IOTContext iOTContextI = td0.c.i(this.f82700q, deviceContextImpl);
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(new IOTRequest.RequestBuilder().withRequest(setRelayStateRequest).withIotContext(iOTContextI).build(), new a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext, z11));
        } catch (Exception e11) {
            r.b(f82699v, Log.getStackTraceString(e11));
        }
    }
}
