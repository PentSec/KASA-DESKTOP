package mg;

import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.w;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetTimeZoneRequest;
import com.tplinkra.iot.devices.common.GetTimeZoneResponse;
import vm.f;
import vm.i;

/* JADX INFO: compiled from: DeviceTimeZonePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements mg.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f82871d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    zd0.a f82872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    f f82873c;

    /* JADX INFO: compiled from: DeviceTimeZonePresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f82874c;

        a(DeviceContext deviceContext) {
            this.f82874c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetTimeZoneResponse) || !c.this.C8()) {
                return;
            }
            String strB = i.b(((GetTimeZoneResponse) iOTResponse.getData()).getTimezoneId(), c.this.f82873c.j());
            c.this.B8().b7(strB == null ? "" : w.a(strB));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f82871d, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || !TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(c.f82871d, "onFailed to get deviceTimeZone device - " + this.f82874c.getDeviceAlias());
                return;
            }
            r.b(c.f82871d, "onFailed to get deviceTimeZone - " + iOTResponse.getMsg() + " device - " + this.f82874c.getDeviceAlias());
        }
    }

    public c(zd0.a aVar, f fVar) {
        this.f82872b = aVar;
        this.f82873c = fVar;
    }

    @Override // mg.a
    public void p3(DeviceContext deviceContext) {
        AbstractSmartDevice abstractSmartDevice;
        if (deviceContext == null) {
            return;
        }
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f82872b, deviceContext), new GetTimeZoneRequest());
        try {
            abstractSmartDevice = (AbstractSmartDevice) td0.c.n(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (IOTRuntimeException e11) {
            r.c(f82871d, "Resolve device failed", e11);
            abstractSmartDevice = null;
        }
        if (abstractSmartDevice == null) {
            return;
        }
        abstractSmartDevice.invoke(iOTRequestL, new a(deviceContext));
    }
}
