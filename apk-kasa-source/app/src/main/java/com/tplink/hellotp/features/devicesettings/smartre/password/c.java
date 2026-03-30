package com.tplink.hellotp.features.devicesettings.smartre.password;

import android.os.AsyncTask;
import android.util.Log;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.rangeextender.impl.SetLoginCredentialsRequest;

/* JADX INFO: compiled from: SmartREChangePasswordPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.devicesettings.smartre.password.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17650d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f17651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f17652c;

    /* JADX INFO: compiled from: SmartREChangePasswordPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f17653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f17654d;

        /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartre.password.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmartREChangePasswordPresenter.java */
        class AsyncTaskC0298a extends AsyncTask<Void, Void, Void> {
            AsyncTaskC0298a() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                a aVar = a.this;
                c.this.G8(aVar.f17653c, aVar.f17654d);
                c.this.f17652c.i0(a.this.f17653c);
                c.this.f17652c.g0();
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r22) {
                super.onPostExecute(r22);
                if (c.this.C8()) {
                    c.this.B8().H1(false);
                    c.this.B8().Sg();
                }
            }
        }

        a(DeviceContext deviceContext, String str) {
            this.f17653c = deviceContext;
            this.f17654d = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            new AsyncTaskC0298a().execute(null);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f17650d, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().H1(false);
                c.this.B8().h(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f17650d, "failed to set new password");
            if (c.this.C8()) {
                c.this.B8().H1(false);
                c.this.B8().h(iOTResponse);
            }
        }
    }

    public c(zd0.a aVar, AppManager appManager) {
        this.f17651b = aVar;
        this.f17652c = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(DeviceContext deviceContext, String str) {
        ((DeviceContextImpl) deviceContext).setPassword(str);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartre.password.a
    public void L3(DeviceContext deviceContext, String str) {
        try {
            AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()));
            IOTContext iOTContextI = td0.c.i(this.f17651b, deviceContext);
            SetLoginCredentialsRequest setLoginCredentialsRequest = new SetLoginCredentialsRequest();
            setLoginCredentialsRequest.setUsername("admin");
            setLoginCredentialsRequest.setPassword(str);
            abstractSmartDevice.invoke(td0.c.l(iOTContextI, setLoginCredentialsRequest), new a(deviceContext, str));
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f17650d, Log.getStackTraceString(e11));
        }
    }
}
