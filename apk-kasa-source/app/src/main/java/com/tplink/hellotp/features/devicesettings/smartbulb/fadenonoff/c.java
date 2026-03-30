package com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff;

import androidx.annotation.Nullable;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.FadeOnOffState;
import com.tplinkra.iot.devices.light.impl.GetFadeOnOffRequest;
import com.tplinkra.iot.devices.light.impl.GetFadeOnOffResponse;
import com.tplinkra.iot.devices.light.impl.SetFadeOnOffRequest;

/* JADX INFO: compiled from: BulbFadeOnOffPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.b> implements com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17087d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f17088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f17089c;

    /* JADX INFO: compiled from: BulbFadeOnOffPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8() && td0.c.c(iOTResponse, GetFadeOnOffResponse.class)) {
                GetFadeOnOffResponse getFadeOnOffResponse = (GetFadeOnOffResponse) iOTResponse.getData();
                c.this.B8().c8(getFadeOnOffResponse.getFadeOn(), getFadeOnOffResponse.getFadeOff());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: BulbFadeOnOffPresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f17088b = aVar;
        this.f17089c = deviceContext;
    }

    @Nullable
    private AbstractSmartDevice D8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext);
        } catch (Exception e11) {
            r.c(f17087d, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.a
    public void J() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetFadeOnOffRequest()).withIotContext(td0.c.i(this.f17088b, this.f17089c)).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f17089c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new a(new b.C0358b().j(td0.c.o(this.f17088b)).g(this.f17089c).f()));
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.fadenonoff.a
    public void d0(FadeOnOffState fadeOnOffState, FadeOnOffState fadeOnOffState2) {
        IOTContext iOTContextI = td0.c.i(this.f17088b, this.f17089c);
        SetFadeOnOffRequest setFadeOnOffRequest = new SetFadeOnOffRequest();
        setFadeOnOffRequest.setFadeOn(fadeOnOffState);
        setFadeOnOffRequest.setFadeOff(fadeOnOffState2);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(setFadeOnOffRequest).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f17089c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new b(new b.C0358b().j(td0.c.o(this.f17088b)).g(this.f17089c).f()));
    }
}
