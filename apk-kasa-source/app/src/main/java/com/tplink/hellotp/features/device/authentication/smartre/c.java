package com.tplink.hellotp.features.device.authentication.smartre;

import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetTimeZoneRequest;

/* JADX INFO: compiled from: SmartREAuthenticationDialogPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.authentication.smartre.b> implements com.tplink.hellotp.features.device.authentication.smartre.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12591d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f12592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f12593c;

    /* JADX INFO: compiled from: SmartREAuthenticationDialogPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f12594c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f12595d;

        a(DeviceContext deviceContext, String str) {
            this.f12594c = deviceContext;
            this.f12595d = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            c.this.I8(this.f12594c, "admin", this.f12595d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f12591d, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                if (c.this.H8(iOTResponse)) {
                    c.this.I8(this.f12594c, "admin", this.f12595d);
                } else {
                    c.this.B8().Z6(wa.a.a(iOTResponse));
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f12591d, "Failed authentication- " + iOTResponse.getMsg());
            if (c.this.C8()) {
                if (c.this.H8(iOTResponse)) {
                    c.this.I8(this.f12594c, "admin", this.f12595d);
                } else {
                    c.this.B8().Z6(wa.a.a(iOTResponse));
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().onFinish();
            }
        }
    }

    /* JADX INFO: compiled from: SmartREAuthenticationDialogPresenter.java */
    class b extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f12597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f12598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f12599c;

        b(DeviceContext deviceContext, String str, String str2) {
            this.f12597a = deviceContext;
            this.f12598b = str;
            this.f12599c = str2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f12597a;
            deviceContextImpl.setUsername(this.f12598b);
            deviceContextImpl.setPassword(this.f12599c);
            c.this.f12593c.i0(this.f12597a);
            c.this.f12593c.g0();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r22) {
            super.onPostExecute(r22);
            if (c.this.C8()) {
                c.this.B8().T5(this.f12599c);
            }
        }
    }

    public c(zd0.a aVar, AppManager appManager) {
        this.f12592b = aVar;
        this.f12593c = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H8(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getErrorCode() == null || iOTResponse.getErrorCode().intValue() != -99002) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8(DeviceContext deviceContext, String str, String str2) {
        new b(deviceContext, str, str2).execute(null);
    }

    @Nullable
    private AbstractSmartDevice J8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve("IOT.SMARTPLUGSWITCH", td0.c.t(deviceContext.getModel()));
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f12591d, Log.getStackTraceString(e11));
            return null;
        }
    }

    @Override // com.tplink.hellotp.features.device.authentication.smartre.a
    public void c1(DeviceContext deviceContext, String str) {
        GetTimeZoneRequest getTimeZoneRequest = new GetTimeZoneRequest();
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        deviceContextImpl.setUsername("admin");
        deviceContextImpl.setPassword(str);
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f12592b, deviceContextImpl), getTimeZoneRequest);
        AbstractSmartDevice abstractSmartDeviceJ8 = J8(deviceContext);
        if (abstractSmartDeviceJ8 != null) {
            abstractSmartDeviceJ8.invoke(iOTRequest, new a(deviceContext, str));
        } else if (C8()) {
            r.b(f12591d, "Failed authentication could not resolve device");
            if (C8()) {
                B8().Z6(false);
            }
        }
    }
}
