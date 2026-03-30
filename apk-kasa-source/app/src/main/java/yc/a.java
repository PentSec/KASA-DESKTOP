package yc;

import androidx.annotation.Nullable;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;

/* JADX INFO: compiled from: AutoWhitePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<c> implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f93201c = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f93202b;

    /* JADX INFO: renamed from: yc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoWhitePresenter.java */
    class C0811a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f93203d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f93204e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f93205f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0811a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, boolean z11, AndroidResponseHandler androidResponseHandler) {
            super(bVar);
            this.f93203d = deviceContext;
            this.f93204e = z11;
            this.f93205f = androidResponseHandler;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            LightDeviceState lightDeviceState;
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, TransitionLightStateResponse.class) && (lightDeviceState = (LightDeviceState) td0.b.e(this.f93203d, LightDeviceState.class)) != null && lightDeviceState.getLightState() != null) {
                lightDeviceState.getLightState().setMode(this.f93204e ? LightMode.CIRCADIAN : LightMode.NORMAL);
            }
            AndroidResponseHandler androidResponseHandler = this.f93205f;
            if (androidResponseHandler != null) {
                androidResponseHandler.d(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (iOTResponse != null && iOTResponse.getException() != null && a.this.C8()) {
                a.this.B8().b(iOTResponse.getException().getMessage());
            }
            AndroidResponseHandler androidResponseHandler = this.f93205f;
            if (androidResponseHandler != null) {
                androidResponseHandler.f(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getMsg() != null && a.this.C8()) {
                a.this.B8().b(iOTResponse.getMsg());
            }
            AndroidResponseHandler androidResponseHandler = this.f93205f;
            if (androidResponseHandler != null) {
                androidResponseHandler.g(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            AndroidResponseHandler androidResponseHandler = this.f93205f;
            if (androidResponseHandler != null) {
                androidResponseHandler.h(iOTResponse);
            }
        }
    }

    public a(zd0.a aVar) {
        this.f93202b = aVar;
    }

    @Nullable
    private AbstractSmartDevice D8(DeviceContext deviceContext) {
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException unused) {
            r.b(f93201c, String.format("Unknown device type %s model %s", deviceContext.getDeviceType(), deviceContext.getDeviceModel()));
            return null;
        }
    }

    @Override // yc.b
    public void l6(DeviceContext deviceContext, boolean z11, AndroidResponseHandler androidResponseHandler) {
        if (deviceContext == null) {
            return;
        }
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setProtocol(Protocol.TCP);
        IOTContext iOTContextI = td0.c.i(this.f93202b, deviceContextImpl);
        AbstractSmartDevice abstractSmartDeviceD8 = D8(deviceContext);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        if (z11) {
            transitionLightStateRequest.setMode(LightMode.CIRCADIAN);
        } else {
            transitionLightStateRequest.setMode(LightMode.NORMAL);
        }
        transitionLightStateRequest.setTransitionPeriod(0);
        abstractSmartDeviceD8.invoke(IOTRequest.builder().withIotContext(iOTContextI).withRequest(transitionLightStateRequest).build(), new C0811a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext, z11, androidResponseHandler));
    }
}
