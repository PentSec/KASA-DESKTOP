package com.tplink.hellotp.features.device.detail.smartre;

import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.WirelessBand;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import com.tplinkra.iot.devices.rangeextender.impl.SetDownlinkWiFiInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;

/* JADX INFO: compiled from: SmartREDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.detail.smartre.b> implements com.tplink.hellotp.features.device.detail.smartre.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f14559e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f14560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f14561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f14562d;

    /* JADX INFO: compiled from: SmartREDetailPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            DeviceContext deviceContext;
            if (!td0.c.c(iOTResponse, GetSystemInfoResponse.class) || (deviceContext = ((GetSystemInfoResponse) iOTResponse.getData()).getDeviceContext()) == null) {
                return;
            }
            SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.k(c.this.f14562d, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH");
            SmartPlugDeviceState smartPlugDeviceState2 = (SmartPlugDeviceState) td0.b.k(deviceContext, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH");
            if (smartPlugDeviceState != null && smartPlugDeviceState2 != null) {
                smartPlugDeviceState.merge(smartPlugDeviceState2);
            }
            c.this.e();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f14559e, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14559e, "Failed to get relay state- " + iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: SmartREDetailPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14564c;

        b(boolean z11) {
            this.f14564c = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().Ag(this.f14564c);
                c.this.B8().tc();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f14559e, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().Ag(false);
                c.this.I8(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14559e, "Failed to set relay state- " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().Ag(false);
                c.this.I8(iOTResponse);
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.smartre.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartREDetailPresenter.java */
    class C0265c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14566c;

        C0265c(boolean z11) {
            this.f14566c = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().xc(this.f14566c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f14559e, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().xc(false);
                c.this.I8(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14559e, "Failed to set relay state- " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().xc(false);
                c.this.I8(iOTResponse);
            }
        }
    }

    c(DeviceContext deviceContext, zd0.a aVar, AppManager appManager) {
        this.f14562d = deviceContext;
        this.f14560b = aVar;
        this.f14561c = appManager;
    }

    @Nullable
    private AbstractSmartDevice G8() {
        try {
            DeviceContext deviceContext = this.f14562d;
            if (deviceContext != null) {
                return (AbstractSmartDevice) DeviceFactory.resolve("IOT.RANGEEXTENDER.SMARTPLUG", td0.c.t(deviceContext.getModel()));
            }
            return null;
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f14559e, Log.getStackTraceString(e11));
            return null;
        }
    }

    @Nullable
    private AbstractSmartDevice H8() {
        try {
            DeviceContext deviceContext = this.f14562d;
            if (deviceContext != null) {
                return (AbstractSmartDevice) DeviceFactory.resolve("IOT.SMARTPLUGSWITCH", td0.c.t(deviceContext.getModel()));
            }
            return null;
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f14559e, Log.getStackTraceString(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8(IOTResponse iOTResponse) {
        if (C8()) {
            B8().R(iOTResponse);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.a
    public void B3(boolean z11) {
        SetDownlinkWiFiInfoRequest setDownlinkWiFiInfoRequest = new SetDownlinkWiFiInfoRequest();
        AccessPoint accessPoint = new AccessPoint();
        accessPoint.setEnabled(Boolean.valueOf(z11));
        setDownlinkWiFiInfoRequest.setAccessPoint(accessPoint);
        setDownlinkWiFiInfoRequest.setBand(WirelessBand.BAND_BOTH);
        setDownlinkWiFiInfoRequest.setApply(Boolean.TRUE);
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f14560b, this.f14562d), setDownlinkWiFiInfoRequest);
        AbstractSmartDevice abstractSmartDeviceG8 = G8();
        if (abstractSmartDeviceG8 != null) {
            abstractSmartDeviceG8.invoke(iOTRequest, new C0265c(z11));
            return;
        }
        r.b(f14559e, "Failed to resolve device - " + this.f14562d.getDeviceAlias());
        if (C8()) {
            B8().xc(false);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.a
    public void G1(boolean z11) {
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z11 ? 1 : 0));
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f14560b, this.f14562d), setRelayStateRequest);
        AbstractSmartDevice abstractSmartDeviceH8 = H8();
        if (abstractSmartDeviceH8 != null) {
            abstractSmartDeviceH8.invoke(iOTRequest, new b(z11));
            return;
        }
        r.b(f14559e, "Failed to resolve device - " + this.f14562d.getDeviceAlias());
        if (C8()) {
            B8().Ag(false);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.a
    public void H(DeviceContext deviceContext) {
        this.f14562d = deviceContext;
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.a
    public void e() {
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.k(this.f14562d, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH");
        boolean z11 = true;
        boolean z12 = smartPlugDeviceState != null && Utils.J(smartPlugDeviceState.getRelayState(), 0) > 0;
        if (C8()) {
            B8().Ag(z12);
        }
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(this.f14562d, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        if (C8()) {
            if ((rangeExtenderDeviceState == null || !org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledDownlink2G())) && (rangeExtenderDeviceState == null || !org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledDownlink5G()))) {
                z11 = false;
            }
            B8().xc(z11);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.a
    public void k5() {
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f14560b, this.f14562d), new GetSystemInfoRequest());
        AbstractSmartDevice abstractSmartDeviceG8 = G8();
        if (abstractSmartDeviceG8 != null) {
            abstractSmartDeviceG8.invoke(iOTRequest, new a());
            return;
        }
        r.b(f14559e, "Failed to resolve device - " + this.f14562d.getDeviceAlias());
    }
}
