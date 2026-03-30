package ai;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.features.locationassistant.model.LocationAssistantModel;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.helpers.AsyncHelper;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.RssiInfo;
import com.tplinkra.iot.devices.common.WirelessBand;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiInfoResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiRSSIRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiRSSIResponse;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: LocationAssistantPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<ai.b> implements ai.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f480g = "c";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private zd0.a f484e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f481b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f482c = 8000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LocationAssistantModel f485f = null;

    /* JADX INFO: compiled from: LocationAssistantPresenter.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f487b;

        /* JADX INFO: renamed from: ai.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocationAssistantPresenter.java */
        class RunnableC0010a implements Runnable {
            RunnableC0010a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.C8()) {
                    int errorCount = a.this.f487b.getErrorCount();
                    c cVar = c.this;
                    if (errorCount < cVar.f481b) {
                        cVar.B8().E8(c.this.f485f.a());
                    } else {
                        r.b(c.f480g, "can not connect to device");
                        c.this.B8().A3();
                    }
                }
            }
        }

        a(CountDownLatch countDownLatch, AsyncHelper asyncHelper) {
            this.f486a = countDownLatch;
            this.f487b = asyncHelper;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f486a.await();
                new Handler(Looper.getMainLooper()).post(new RunnableC0010a());
            } catch (InterruptedException e11) {
                r.c(c.f480g, "get Rssi failed", e11);
            }
        }
    }

    /* JADX INFO: compiled from: LocationAssistantPresenter.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f491b;

        b(AsyncHelper asyncHelper, CountDownLatch countDownLatch) {
            this.f490a = asyncHelper;
            this.f491b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            cVar.M8(cVar.getDeviceContext(), this.f490a, this.f491b);
        }
    }

    /* JADX INFO: renamed from: ai.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocationAssistantPresenter.java */
    class RunnableC0011c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f494b;

        RunnableC0011c(AsyncHelper asyncHelper, CountDownLatch countDownLatch) {
            this.f493a = asyncHelper;
            this.f494b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            cVar.L8(cVar.getDeviceContext(), this.f493a, this.f494b);
        }
    }

    /* JADX INFO: compiled from: LocationAssistantPresenter.java */
    private class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AsyncHelper f496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CountDownLatch f497d;

        public d(AsyncHelper asyncHelper, CountDownLatch countDownLatch) {
            this.f496c = asyncHelper;
            this.f497d = countDownLatch;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetUplinkWiFiRSSIResponse)) {
                return;
            }
            GetUplinkWiFiRSSIResponse getUplinkWiFiRSSIResponse = (GetUplinkWiFiRSSIResponse) iOTResponse.getData();
            if (getUplinkWiFiRSSIResponse.getRssiInfoList() != null) {
                for (RssiInfo rssiInfo : getUplinkWiFiRSSIResponse.getRssiInfoList()) {
                    if (WirelessBand.BAND_2G.equals(rssiInfo.getBand())) {
                        c.this.f485f.p(rssiInfo.getConnected().booleanValue());
                        c.this.f485f.m(rssiInfo.getRssi().intValue());
                    } else if (WirelessBand.BAND_5G.equals(rssiInfo.getBand())) {
                        c.this.f485f.s(rssiInfo.getConnected().booleanValue());
                        c.this.f485f.n(rssiInfo.getRssi().intValue());
                    }
                }
            }
            this.f497d.countDown();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            c.this.N8(this.f496c, this.f497d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            c.this.N8(this.f496c, this.f497d);
        }
    }

    /* JADX INFO: compiled from: LocationAssistantPresenter.java */
    private class e extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CountDownLatch f499c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AsyncHelper f500d;

        public e(AsyncHelper asyncHelper, CountDownLatch countDownLatch) {
            this.f500d = asyncHelper;
            this.f499c = countDownLatch;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetUplinkWiFiInfoResponse)) {
                return;
            }
            GetUplinkWiFiInfoResponse getUplinkWiFiInfoResponse = (GetUplinkWiFiInfoResponse) iOTResponse.getData();
            if (getUplinkWiFiInfoResponse.getUplinkWifiInfo() != null) {
                Iterator<AccessPoint> it = getUplinkWiFiInfoResponse.getUplinkWifiInfo().iterator();
                while (it.hasNext()) {
                    c.this.P8(it.next());
                }
                this.f499c.countDown();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            c.this.O8(this.f500d, this.f499c);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            c.this.O8(this.f500d, this.f499c);
        }
    }

    public c(DeviceContext deviceContext, zd0.a aVar) {
        this.f483d = deviceContext;
        this.f484e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L8(DeviceContext deviceContext, AsyncHelper asyncHelper, CountDownLatch countDownLatch) {
        GetUplinkWiFiRSSIRequest getUplinkWiFiRSSIRequest = new GetUplinkWiFiRSSIRequest();
        getUplinkWiFiRSSIRequest.setBand(WirelessBand.BAND_BOTH);
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel())).invoke(td0.c.l(td0.c.i(this.f484e, deviceContext), getUplinkWiFiRSSIRequest), new d(asyncHelper, countDownLatch));
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f480g, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M8(DeviceContext deviceContext, AsyncHelper asyncHelper, CountDownLatch countDownLatch) {
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel())).invoke(td0.c.l(td0.c.i(this.f484e, deviceContext), new GetUplinkWiFiInfoRequest()), new e(asyncHelper, countDownLatch));
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f480g, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N8(AsyncHelper asyncHelper, CountDownLatch countDownLatch) {
        if (asyncHelper.getErrorCount() >= this.f481b) {
            countDownLatch.countDown();
            r.a(f480g, "Location Assistant call failed, show unable view");
            return;
        }
        asyncHelper.incrementErrorCount();
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0011c(asyncHelper, countDownLatch), this.f482c);
        r.a(f480g, "Location Assistant call failed, retry cnt" + asyncHelper.getErrorCount());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O8(AsyncHelper asyncHelper, CountDownLatch countDownLatch) {
        if (asyncHelper.getErrorCount() >= this.f481b) {
            countDownLatch.countDown();
            r.a(f480g, "Location Assistant call failed, show unable view");
            return;
        }
        asyncHelper.incrementErrorCount();
        new Handler(Looper.getMainLooper()).postDelayed(new b(asyncHelper, countDownLatch), this.f482c);
        r.a(f480g, "Location Assistant call failed, retry cnt" + asyncHelper.getErrorCount());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P8(AccessPoint accessPoint) {
        boolean z11 = !TextUtils.isEmpty(accessPoint.getSsid());
        if (WirelessBand.BAND_2G.getValue().equals(accessPoint.getWirelessBand())) {
            this.f485f.o(z11);
            this.f485f.q(accessPoint.getEnabled().booleanValue());
        } else if (WirelessBand.BAND_5G.getValue().equals(accessPoint.getWirelessBand())) {
            this.f485f.r(z11);
            this.f485f.t(accessPoint.getEnabled().booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DeviceContext getDeviceContext() {
        return this.f483d;
    }

    @Override // ai.a
    public void z2() {
        this.f485f = new LocationAssistantModel();
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) getDeviceContext();
        CountDownLatch countDownLatch = new CountDownLatch(2);
        AsyncHelper asyncHelper = new AsyncHelper();
        M8(deviceContextImpl, asyncHelper, countDownLatch);
        L8(deviceContextImpl, asyncHelper, countDownLatch);
        new Thread(new a(countDownLatch, asyncHelper)).start();
    }
}
