package kg;

import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetTimeRequest;
import com.tplinkra.iot.devices.common.GetTimeResponse;
import java.util.Calendar;

/* JADX INFO: compiled from: DeviceTimePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<c> implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f80825c = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    zd0.a f80826b;

    /* JADX INFO: renamed from: kg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceTimePresenter.java */
    class C0579a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f80827c;

        C0579a(DeviceContext deviceContext) {
            this.f80827c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !a.this.C8()) {
                return;
            }
            GetTimeResponse getTimeResponse = (GetTimeResponse) iOTResponse.getData();
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, getTimeResponse.getYear().intValue());
            calendar.set(2, getTimeResponse.getMonth().intValue() - 1);
            calendar.set(5, getTimeResponse.getDay().intValue());
            calendar.set(11, getTimeResponse.getHour().intValue());
            calendar.set(12, getTimeResponse.getMinutes().intValue());
            calendar.set(13, 0);
            a.this.B8().n2(calendar.getTime());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f80825c, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || !TextUtils.isEmpty(iOTResponse.getMsg())) {
                r.b(a.f80825c, "onFailed to get deviceTime device - " + this.f80827c.getDeviceAlias());
                return;
            }
            r.b(a.f80825c, "onFailed to get deviceTime - " + iOTResponse.getMsg() + " device - " + this.f80827c.getDeviceAlias());
        }
    }

    public a(zd0.a aVar) {
        this.f80826b = aVar;
    }

    @Override // kg.b
    public void D3(DeviceContext deviceContext) {
        AbstractSmartDevice abstractSmartDevice;
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f80826b, deviceContext), new GetTimeRequest());
        try {
            abstractSmartDevice = (AbstractSmartDevice) td0.c.n(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (IOTRuntimeException e11) {
            r.c(f80825c, "Resolve device failed", e11);
            abstractSmartDevice = null;
        }
        if (abstractSmartDevice == null) {
            return;
        }
        abstractSmartDevice.invoke(iOTRequestL, new C0579a(deviceContext));
    }
}
