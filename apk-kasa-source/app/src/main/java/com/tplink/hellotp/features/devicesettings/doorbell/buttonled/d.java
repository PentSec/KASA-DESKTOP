package com.tplink.hellotp.features.devicesettings.doorbell.buttonled;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.GetButtonLedRequest;
import com.tplinkra.iot.devices.common.GetButtonLedResponse;
import com.tplinkra.iot.devices.common.SetButtonLedRequest;
import com.tplinkra.iot.devices.common.SetButtonLedResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ButtonLEDPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0001\u0014B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/d;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/c;", "Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/SmartDevice;", "E8", "Lpf0/j;", "a1", "", "turnOn", "s", "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "c", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.doorbell.buttonled.c> implements com.tplink.hellotp.features.devicesettings.doorbell.buttonled.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f16967d = d.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: compiled from: ButtonLEDPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/doorbell/buttonled/d$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, GetButtonLedResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.common.GetButtonLedResponse");
                GetButtonLedResponse getButtonLedResponse = (GetButtonLedResponse) data;
                if (d.this.C8()) {
                    boolean z11 = Utils.J(getButtonLedResponse.getEnable(), 0) == 1;
                    com.tplink.hellotp.features.devicesettings.doorbell.buttonled.c cVarB8 = d.this.B8();
                    if (cVarB8 != null) {
                        cVarB8.E3(z11);
                    }
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.doorbell.buttonled.c cVarB8;
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.c(d.f16967d, "Failed to get Button LED status", iOTResponse.getException());
            }
            if (!d.this.C8() || (cVarB8 = d.this.B8()) == null) {
                return;
            }
            cVarB8.E3(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.doorbell.buttonled.c cVarB8;
            r.b(d.f16967d, "Failed to get Button LED status");
            if (!d.this.C8() || (cVarB8 = d.this.B8()) == null) {
                return;
            }
            cVarB8.E3(false);
        }
    }

    /* JADX INFO: compiled from: ButtonLEDPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/doorbell/buttonled/d$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f16971d;

        c(boolean z11) {
            this.f16971d = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.doorbell.buttonled.c cVarB8;
            if (td0.c.c(iOTResponse, SetButtonLedResponse.class) && d.this.C8() && (cVarB8 = d.this.B8()) != null) {
                cVarB8.E3(this.f16971d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.doorbell.buttonled.c cVarB8;
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.c(d.f16967d, "Failed to set power status", iOTResponse.getException());
            }
            if (!d.this.C8() || (cVarB8 = d.this.B8()) == null) {
                return;
            }
            cVarB8.E3(!this.f16971d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.devicesettings.doorbell.buttonled.c cVarB8;
            if (!d.this.C8() || (cVarB8 = d.this.B8()) == null) {
                return;
            }
            cVarB8.E3(!this.f16971d);
        }
    }

    public d(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    private final SmartDevice E8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f16967d, "Resolve device failed", e11);
            return null;
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.doorbell.buttonled.b
    public void a1(DeviceContext deviceContext) {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.appConfig, deviceContext)).withRequest(new GetButtonLedRequest()).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        SmartDevice smartDeviceE8 = E8(deviceContext);
        if (smartDeviceE8 != null) {
            smartDeviceE8.invoke(iOTRequestBuild, new b());
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.doorbell.buttonled.b
    public void s(DeviceContext deviceContext, boolean z11) {
        SetButtonLedRequest setButtonLedRequest = new SetButtonLedRequest();
        setButtonLedRequest.setEnable(Integer.valueOf(z11 ? 1 : 0));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.appConfig, deviceContext)).withRequest(setButtonLedRequest).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        SmartDevice smartDeviceE8 = E8(deviceContext);
        if (smartDeviceE8 != null) {
            smartDeviceE8.invoke(iOTRequestBuild, new c(z11));
        }
    }
}
