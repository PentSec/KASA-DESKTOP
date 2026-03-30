package com.tplink.hellotp.features.devicesettings.smartdimmer;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetSupHoldOnRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetSupHoldOnResponse;

/* JADX INFO: compiled from: SmartDimmerSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class e extends com.tplink.hellotp.ui.mvp.a<d> implements com.tplink.hellotp.features.devicesettings.smartdimmer.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f17261c = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f17262b;

    /* JADX INFO: compiled from: SmartDimmerSettingPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (!td0.c.c(iOTResponse, GetDimmerParameterResponse.class)) {
                if (e.this.C8()) {
                    e.this.B8().W0(false);
                }
            } else if (e.this.C8()) {
                e.this.B8().f0(com.tplink.hellotp.features.devicesettings.smartdimmer.b.a((GetDimmerParameterResponse) iOTResponse.getData()));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(e.f17261c, Log.getStackTraceString(iOTResponse.getException()));
            if (e.this.C8()) {
                e.this.B8().W0(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(e.f17261c, "Could not get dimmer parameters");
            if (e.this.C8()) {
                e.this.B8().W0(false);
            }
        }
    }

    /* JADX INFO: compiled from: SmartDimmerSettingPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (!td0.c.c(iOTResponse, GetDefaultBehaviorResponse.class)) {
                if (e.this.C8()) {
                    e.this.B8().W0(false);
                }
            } else if (e.this.C8()) {
                e.this.B8().u1(com.tplink.hellotp.features.devicesettings.smartdimmer.a.a((GetDefaultBehaviorResponse) iOTResponse.getData()));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(e.f17261c, Log.getStackTraceString(iOTResponse.getException()));
            if (e.this.C8()) {
                e.this.B8().W0(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(e.f17261c, "Could not get dimmer parameters");
            if (e.this.C8()) {
                e.this.B8().W0(false);
            }
        }
    }

    /* JADX INFO: compiled from: SmartDimmerSettingPresenter.java */
    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetSupHoldOnResponse getSupHoldOnResponse;
            if (td0.c.c(iOTResponse, GetSupHoldOnResponse.class) && (getSupHoldOnResponse = (GetSupHoldOnResponse) iOTResponse.getData()) != null && e.this.C8()) {
                Integer supHoldOn = getSupHoldOnResponse.getSupHoldOn();
                if (e.this.B8() != null) {
                    e.this.B8().P7(supHoldOn);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e(e.f17261c, "onFailed: " + iOTResponse.getException().getMessage());
            if (e.this.B8() != null) {
                e.this.B8().P7(-1);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e(e.f17261c, "onFailed: " + iOTResponse.getMsg());
            if (e.this.B8() != null) {
                e.this.B8().P7(-1);
            }
        }
    }

    e(zd0.a aVar) {
        this.f17262b = aVar;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.c
    public void F(DeviceContext deviceContext) {
        IOTContext iOTContextI = td0.c.i(this.f17262b, deviceContext);
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(new IOTRequest.RequestBuilder().withIotContext(iOTContextI).withRequest(new GetDimmerParameterRequest()).build(), new a());
        } catch (Exception e11) {
            r.b(f17261c, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.c
    public void H7(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f17262b, deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(new GetSupHoldOnRequest()).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e(f17261c, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e(f17261c, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new c());
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.c
    public void u(DeviceContext deviceContext) {
        IOTContext iOTContextI = td0.c.i(this.f17262b, deviceContext);
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(new IOTRequest.RequestBuilder().withIotContext(iOTContextI).withRequest(new GetDefaultBehaviorRequest()).build(), new b());
        } catch (Exception e11) {
            r.b(f17261c, Log.getStackTraceString(e11));
        }
    }
}
