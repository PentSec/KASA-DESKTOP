package im;

import android.os.Handler;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.router.impl.NotifyOnboardingStatusRequest;
import com.tplinkra.iot.devices.router.impl.OnboardingStatus;
import com.tplinkra.iot.devices.router.impl.SetTimeRequest;
import com.tplinkra.iot.devices.router.impl.StartInternetSpeedTestRequest;
import com.tplinkra.router.iotrouter.IOTRouter;
import x7.i;

/* JADX INFO: compiled from: SRQuickSetupPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends com.tplink.hellotp.ui.mvp.a<Object> implements im.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f78633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AppSettingsManager f78634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zd0.a f78635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f78636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TimeZoneInfo f78637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AccountManager f78638g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private vm.a f78639i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private vm.h f78640k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f78642p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f78643q = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Handler f78641o = new Handler();

    /* JADX INFO: compiled from: SRQuickSetupPresenter.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f78644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnboardingStatus f78645b;

        /* JADX INFO: renamed from: im.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SRQuickSetupPresenter.java */
        class C0534a extends AndroidResponseHandler {
            C0534a() {
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                r.a("SRQuickSetupPresenter", "SR20 notify Onboarding status: onComplete " + a.this.f78645b.toString());
                e.this.f78641o.removeCallbacks(e.this.f78642p);
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                r.a("SRQuickSetupPresenter", "SR20 notify Onboarding status: onException " + a.this.f78645b.toString());
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                r.a("SRQuickSetupPresenter", "SR20 notify Onboarding status: onFailed " + a.this.f78645b.toString());
            }
        }

        a(DeviceContext deviceContext, OnboardingStatus onboardingStatus) {
            this.f78644a = deviceContext;
            this.f78645b = onboardingStatus;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                IOTContextImpl iOTContextImpl = new IOTContextImpl(td0.c.o(zd0.a.r()), this.f78644a);
                IOTRouter iOTRouter = (IOTRouter) DeviceFactory.resolve(this.f78644a.getDeviceType(), this.f78644a.getModel());
                NotifyOnboardingStatusRequest notifyOnboardingStatusRequest = new NotifyOnboardingStatusRequest();
                notifyOnboardingStatusRequest.setStatus(this.f78645b.name());
                iOTRouter.invoke(new IOTRequest(iOTContextImpl, notifyOnboardingStatusRequest), new C0534a());
            } catch (UnknownDeviceException e11) {
                e11.printStackTrace();
            }
            if (e.this.f78643q >= 5) {
                e.this.f78641o.removeCallbacks(e.this.f78642p);
            }
            if (this.f78645b != OnboardingStatus.FINISHED || e.this.f78643q >= 5) {
                return;
            }
            e.this.f78641o.postDelayed(e.this.f78642p, 5000L);
            e.G8(e.this);
        }
    }

    /* JADX INFO: compiled from: SRQuickSetupPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 start speed test: onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 start speed test: onException");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 start speed test: onFailed");
        }
    }

    /* JADX INFO: compiled from: SRQuickSetupPresenter.java */
    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 set time: onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 set time: onException");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 set time: onFailed");
        }
    }

    /* JADX INFO: compiled from: SRQuickSetupPresenter.java */
    class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 set timezone: onComplete");
            e.this.f78640k.q();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 set timezone: onException");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 set timezone: onFailed");
        }
    }

    /* JADX INFO: renamed from: im.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SRQuickSetupPresenter.java */
    class C0535e extends AndroidResponseHandler {
        C0535e() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 set location: onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 set location: onException");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRQuickSetupPresenter", "SR20 set location: onFailed");
        }
    }

    public e(i iVar, AppSettingsManager appSettingsManager, zd0.a aVar, AccountManager accountManager, String str, TimeZoneInfo timeZoneInfo, vm.a aVar2, vm.h hVar) {
        this.f78633b = iVar;
        this.f78634c = appSettingsManager;
        this.f78635d = aVar;
        this.f78638g = accountManager;
        this.f78636e = str;
        this.f78637f = timeZoneInfo;
        this.f78639i = aVar2;
        this.f78640k = hVar;
    }

    static /* synthetic */ int G8(e eVar) {
        int i11 = eVar.f78643q;
        eVar.f78643q = i11 + 1;
        return i11;
    }

    private void I8(DeviceContext deviceContext, Double d11, Double d12) {
        try {
            IOTContextImpl iOTContextImpl = new IOTContextImpl(td0.c.o(zd0.a.r()), deviceContext);
            IOTRouter iOTRouter = (IOTRouter) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
            SetDeviceLocationRequest setDeviceLocationRequest = new SetDeviceLocationRequest();
            setDeviceLocationRequest.setLatitude(d11);
            setDeviceLocationRequest.setLongitude(d12);
            iOTRouter.invoke(new IOTRequest(iOTContextImpl, setDeviceLocationRequest), new C0535e());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // im.d
    public String N3() {
        return zd0.a.r().x();
    }

    @Override // im.d
    public void S5(DeviceContext deviceContext) {
        try {
            IOTContextImpl iOTContextImpl = new IOTContextImpl(td0.c.o(zd0.a.r()), deviceContext);
            IOTRouter iOTRouter = (IOTRouter) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
            SetTimeRequest setTimeRequest = new SetTimeRequest();
            setTimeRequest.setHour(Integer.valueOf(this.f78637f.getHour()));
            setTimeRequest.setMinute(Integer.valueOf(this.f78637f.getMin()));
            setTimeRequest.setSecond(Integer.valueOf(this.f78637f.getSec()));
            iOTRouter.invoke(new IOTRequest(iOTContextImpl, setTimeRequest), new c());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // im.d
    public void b5(DeviceContext deviceContext) {
        try {
            ((IOTRouter) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel())).invoke(new IOTRequest(new IOTContextImpl(td0.c.o(zd0.a.r()), deviceContext), new StartInternetSpeedTestRequest()), new b());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // im.d
    public void d4(DeviceContext deviceContext, OnboardingStatus onboardingStatus) {
        if (this.f78641o == null) {
            this.f78641o = new Handler();
        }
        a aVar = new a(deviceContext, onboardingStatus);
        this.f78642p = aVar;
        this.f78641o.post(aVar);
    }

    @Override // im.d
    public void h6(DeviceContext deviceContext) {
        try {
            IOTContextImpl iOTContextImpl = new IOTContextImpl(td0.c.o(zd0.a.r()), deviceContext);
            IOTRouter iOTRouter = (IOTRouter) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
            SetTimeZoneRequest setTimeZoneRequest = new SetTimeZoneRequest();
            setTimeZoneRequest.setTimezoneId(this.f78636e);
            iOTRouter.invoke(new IOTRequest(iOTContextImpl, setTimeZoneRequest), new d());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // im.d
    public String u7() {
        return zd0.a.r().R();
    }

    @Override // im.d
    public void z5(DeviceContext deviceContext) {
        Location locationG = this.f78633b.i().a().g();
        if (vm.i.c(locationG)) {
            I8(deviceContext, locationG.getLatitude(), locationG.getLongitude());
        } else {
            this.f78639i.b(deviceContext, td0.c.o(this.f78635d));
        }
    }
}
