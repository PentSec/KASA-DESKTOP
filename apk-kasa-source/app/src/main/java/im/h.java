package im;

import android.os.Handler;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.GetInternetSpeedRequest;
import com.tplinkra.iot.devices.router.impl.GetInternetSpeedResponse;
import com.tplinkra.iot.devices.router.impl.StartInternetSpeedTestRequest;
import com.tplinkra.router.iotrouter.IOTRouter;

/* JADX INFO: compiled from: SRSpeedTestPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends com.tplink.hellotp.ui.mvp.a<g> implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f78652b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f78654d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f78653c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f78655e = new Handler();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f78656f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f78657g = new b();

    /* JADX INFO: compiled from: SRSpeedTestPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("SRSpeedTestPresenter", "SR20 start speed test: onComplete");
            h.this.q8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("SRSpeedTestPresenter", "SR20 start speed test: onException");
            h.this.L8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRSpeedTestPresenter", "SR20 start speed test: onFailed");
            h.this.L8();
        }
    }

    /* JADX INFO: compiled from: SRSpeedTestPresenter.java */
    class b implements Runnable {

        /* JADX INFO: compiled from: SRSpeedTestPresenter.java */
        class a extends AndroidResponseHandler {
            a() {
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                r.a("SRSpeedTestPresenter", "SR20 get speed test: onComplete");
                if (iOTResponse == null || iOTResponse.getData() == null) {
                    if (h.this.f78655e != null) {
                        h.this.f78655e.postDelayed(h.this.f78657g, 5000L);
                        return;
                    }
                    return;
                }
                GetInternetSpeedResponse getInternetSpeedResponse = (GetInternetSpeedResponse) iOTResponse.getData();
                if (getInternetSpeedResponse.getStatus().intValue() != 0) {
                    if (getInternetSpeedResponse.getStatus().intValue() != -1) {
                        h.this.L8();
                        return;
                    } else {
                        if (h.this.f78655e != null) {
                            h.this.f78655e.postDelayed(h.this.f78657g, 5000L);
                            return;
                        }
                        return;
                    }
                }
                int iIntValue = getInternetSpeedResponse.getLatency().intValue();
                int iIntValue2 = getInternetSpeedResponse.getUploadSpeed().intValue();
                int iIntValue3 = getInternetSpeedResponse.getDownloadSpeed().intValue();
                if (h.this.C8()) {
                    h.this.f78656f = true;
                    h.this.B8().O7();
                    h.this.B8().K3(iIntValue, iIntValue3, iIntValue2);
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                r.a("SRSpeedTestPresenter", "SR20 get speed test: onException");
                h.this.L8();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                r.a("SRSpeedTestPresenter", "SR20 get speed test: onFailed");
                h.this.L8();
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.F8(h.this);
            if (h.this.f78653c > 5) {
                h.this.L8();
                return;
            }
            try {
                ((IOTRouter) DeviceFactory.resolve(h.this.f78654d.getDeviceType(), h.this.f78654d.getModel())).invoke(new IOTRequest(new IOTContextImpl(td0.c.o(h.this.f78652b), h.this.f78654d), new GetInternetSpeedRequest()), new a());
            } catch (UnknownDeviceException e11) {
                e11.printStackTrace();
            }
        }
    }

    public h(zd0.a aVar, DeviceContext deviceContext) {
        this.f78652b = aVar;
        this.f78654d = deviceContext;
    }

    static /* synthetic */ int F8(h hVar) {
        int i11 = hVar.f78653c;
        hVar.f78653c = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L8() {
        this.f78656f = true;
        if (C8()) {
            B8().Y9();
            B8().K3(-1, -1, -1);
        }
    }

    @Override // im.f
    public void V5() {
        if (C8()) {
            B8().i3();
            this.f78653c = 0;
            this.f78656f = false;
            try {
                ((IOTRouter) DeviceFactory.resolve(this.f78654d.getDeviceType(), td0.c.t(this.f78654d.getModel()))).invoke(new IOTRequest(new IOTContextImpl(td0.c.o(this.f78652b), this.f78654d), new StartInternetSpeedTestRequest()), new a());
            } catch (UnknownDeviceException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // im.f
    public void a() {
        if (this.f78655e == null) {
            this.f78655e = new Handler();
            if (this.f78656f) {
                return;
            }
            q8();
        }
    }

    @Override // im.f
    public void b() {
        this.f78655e.removeCallbacksAndMessages(null);
        this.f78655e = null;
    }

    @Override // im.f
    public void q8() {
        Handler handler = this.f78655e;
        if (handler != null) {
            handler.postDelayed(this.f78657g, 5000L);
        }
    }
}
