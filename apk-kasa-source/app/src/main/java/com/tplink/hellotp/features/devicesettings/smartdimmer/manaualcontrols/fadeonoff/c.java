package com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff;

import android.util.Log;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetDefaultManualActionRequest;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;

/* JADX INFO: compiled from: ManualControlSettingsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.b> implements com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17379d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f17380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f17381c;

    /* JADX INFO: compiled from: ManualControlSettingsPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetDefaultManualActionResponse getDefaultManualActionResponse;
            if (td0.c.c(iOTResponse, GetDefaultManualActionResponse.class) && (getDefaultManualActionResponse = (GetDefaultManualActionResponse) iOTResponse.getData()) != null && c.this.C8()) {
                ManualAction manualAction = getDefaultManualActionResponse.getManualAction();
                if (c.this.B8() != null) {
                    c.this.B8().Vd(manualAction);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e(c.f17379d, "onFailed: " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().a(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e(c.f17379d, "onFailed: " + iOTResponse.getMsg());
            if (c.this.B8() != null) {
                c.this.B8().a(iOTResponse.getMsg());
            }
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f17380b = aVar;
        this.f17381c = deviceContext;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.a
    public void q6(ManualAction manualAction) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f17380b, this.f17381c);
        SetDefaultManualActionRequest setDefaultManualActionRequest = new SetDefaultManualActionRequest();
        setDefaultManualActionRequest.setManualAction(manualAction);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(setDefaultManualActionRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, this.f17381c);
        } catch (UnknownDeviceException e11) {
            Log.e(f17379d, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e(f17379d, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new b());
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.a
    public void w() {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f17380b, this.f17381c);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(new GetDefaultManualActionRequest()).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, this.f17381c);
        } catch (UnknownDeviceException e11) {
            Log.e(f17379d, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e(f17379d, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new a());
        }
    }

    /* JADX INFO: compiled from: ManualControlSettingsPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e(c.f17379d, "onFailed: " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().a(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e(c.f17379d, "onFailed: " + iOTResponse.getMsg());
            if (c.this.B8() != null) {
                c.this.B8().a(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
        }
    }
}
