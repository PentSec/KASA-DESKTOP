package com.tplink.hellotp.features.devicesettings.smartre.led;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetLedRequest;
import com.tplinkra.iot.devices.common.GetLedResponse;
import com.tplinkra.iot.devices.common.SetLedRequest;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;

/* JADX INFO: compiled from: LedControlComponentPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.smartre.led.b> implements com.tplink.hellotp.features.devicesettings.smartre.led.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f17624c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f17625b;

    /* JADX INFO: compiled from: LedControlComponentPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f17626c;

        a(DeviceContext deviceContext) {
            this.f17626c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, GetLedResponse.class)) {
                GetLedResponse getLedResponse = (GetLedResponse) iOTResponse.getData();
                if (c.this.C8()) {
                    int iJ = Utils.J(getLedResponse.getEnable(), 0);
                    c.this.I8(this.f17626c, iJ > 0);
                    c.this.B8().m3(iJ > 0);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f17624c, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f17624c, "failed to set status");
        }
    }

    /* JADX INFO: compiled from: LedControlComponentPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f17628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f17629d;

        b(DeviceContext deviceContext, boolean z11) {
            this.f17628c = deviceContext;
            this.f17629d = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            c.this.I8(this.f17628c, this.f17629d);
            if (c.this.C8()) {
                c.this.B8().m3(this.f17629d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f17624c, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().m3(c.this.H8(this.f17628c));
                c.this.B8().h(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f17624c, "failed to set status");
            if (c.this.C8()) {
                c.this.B8().m3(c.this.H8(this.f17628c));
                c.this.B8().h(iOTResponse);
            }
        }
    }

    public c(zd0.a aVar) {
        this.f17625b = aVar;
    }

    private void G8(DeviceContext deviceContext) {
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve("IOT.RANGEEXTENDER.SMARTPLUG", td0.c.t(deviceContext.getModel()))).invoke(td0.c.l(td0.c.i(this.f17625b, deviceContext), new GetLedRequest()), new a(deviceContext));
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f17624c, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H8(DeviceContext deviceContext) {
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(deviceContext, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        return rangeExtenderDeviceState != null && Integer.valueOf(Utils.J(rangeExtenderDeviceState.getLedStatus(), 0)).intValue() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8(DeviceContext deviceContext, boolean z11) {
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(deviceContext, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        if (rangeExtenderDeviceState != null) {
            rangeExtenderDeviceState.setLedStatus(Integer.valueOf(z11 ? 1 : 0));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartre.led.a
    public void R1(DeviceContext deviceContext) {
        if (C8()) {
            B8().m3(H8(deviceContext));
        }
        G8(deviceContext);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartre.led.a
    public void Z1(DeviceContext deviceContext, boolean z11) {
        try {
            IOTContext iOTContextI = td0.c.i(this.f17625b, deviceContext);
            SetLedRequest setLedRequest = new SetLedRequest();
            setLedRequest.setEnable(Integer.valueOf(z11 ? 1 : 0));
            ((AbstractSmartDevice) DeviceFactory.resolve("IOT.RANGEEXTENDER.SMARTPLUG", td0.c.t(deviceContext.getModel()))).invoke(td0.c.l(iOTContextI, setLedRequest), new b(deviceContext, z11));
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f17624c, Log.getStackTraceString(e11));
        }
    }
}
