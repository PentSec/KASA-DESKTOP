package x7;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.EnumAccountStatus;
import com.tplink.hellotp.android.WifiBroadcastReceiver;
import com.tplink.hellotp.dependencyinjection.m1;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplink.hellotp.model.OnboardingManager;
import com.tplink.hellotp.model.RangeExtenderManager;
import com.tplink.hellotp.model.TaskManager;
import com.tplink.hellotp.service.appstartuptaskexecutor.AppStartUpTaskExecutor;
import com.tplink.hellotp.util.r;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libtpappcommonmedia.utils.FdSanitizer;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.android.shared.SDKAccountManager;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iotclient.ClientFactory;
import hb.o;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: TPApplication.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f92532o = "i";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Application f92533p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppManager f92534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RangeExtenderManager f92535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TaskManager f92536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private OnboardingManager f92537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppSettingsManager f92538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m8.b f92539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.scene.b f92540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private vm.c f92541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.rules.b f92542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private da.a f92543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private aa.c f92544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private m1 f92545l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private li.b f92546m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ExecutorService f92547n;

    /* JADX INFO: compiled from: TPApplication.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(i.f92532o, "onComplete finished initializeDatabaseManager");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(i.f92532o, "onException to initializeDatabaseManager");
            if (iOTResponse.getException() != null) {
                r.b(i.f92532o, Log.getStackTraceString(iOTResponse.getException()));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(i.f92532o, "onFailed to initializeDatabaseManager");
        }
    }

    /* JADX INFO: compiled from: TPApplication.java */
    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.h(th2, "", new Object[0]);
        }
    }

    /* JADX INFO: compiled from: TPApplication.java */
    private static class c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f92549f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static boolean f92550g = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f92551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f92552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f92553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private WifiBroadcastReceiver f92554d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Runnable f92555e;

        /* JADX INFO: compiled from: TPApplication.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean unused = c.f92549f = false;
            }
        }

        /* synthetic */ c(Context context, a aVar) {
            this(context);
        }

        private void c() {
            this.f92553c.removeCallbacks(this.f92555e);
            this.f92553c.postDelayed(this.f92555e, 2000L);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            WifiBroadcastReceiver wifiBroadcastReceiver = new WifiBroadcastReceiver();
            this.f92554d = wifiBroadcastReceiver;
            WifiBroadcastReceiver.a(this.f92552b, wifiBroadcastReceiver);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            WifiBroadcastReceiver.b(this.f92552b, this.f92554d);
            this.f92554d = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            f92550g = true;
            if (f92549f) {
                c();
            }
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i11) {
            if (i11 == 20) {
                f92549f = true;
            }
        }

        private c(Context context) {
            this.f92551a = 2000L;
            this.f92553c = new Handler();
            this.f92555e = new a();
            this.f92552b = context;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }

    /* JADX INFO: compiled from: TPApplication.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static i f92557a = new i();
    }

    static {
        if0.a.B(new df0.g() { // from class: x7.h
            @Override // df0.g
            public final void accept(Object obj) {
                com.tplink.common.j.c("RxJavaThrowable", "", (Throwable) obj);
            }
        });
        t();
        if0.a.B(new b());
    }

    public static Application e() {
        return f92533p;
    }

    private static void t() {
        System.setProperty("rx2.purge-enabled", "true");
        System.setProperty("rx2.purge-period-seconds", "6000");
    }

    public static i u() {
        return d.f92557a;
    }

    private void w() {
        String str = f92532o;
        qb0.a.d(str, "wwww: migrateAccountInfoToNewVersion start...");
        if (zd0.a.r().M() == null || zd0.a.r().N() == null || zd0.a.r().O() == null) {
            qb0.a.d(str, "wwww: migrateAccountInfoToNewVersion end for cache account info is null...");
            return;
        }
        TCAccountBean tCAccountBean = new TCAccountBean();
        tCAccountBean.setAccountId(zd0.a.r().L());
        tCAccountBean.setEmail(zd0.a.r().M());
        tCAccountBean.setToken(zd0.a.r().O());
        tCAccountBean.setAppServerUrl(zd0.a.r().J());
        tCAccountBean.setCloudUserName(zd0.a.r().M());
        tCAccountBean.setPassword(zd0.a.r().N());
        tCAccountBean.setAccountStatus(EnumAccountStatus.ACCOUNT_STATUS_NORMAL);
        qb0.a.d(str, "wwww: name = " + tCAccountBean.getCloudUserName());
        zp.a aVarG = u10.a.g();
        if (aVarG != null) {
            qb0.a.d(str, "wwww: accountContext != null...");
            aVarG.l(tCAccountBean);
            ((TCAccountRepository) s7.b.a(aVarG, TCAccountRepository.class)).f1(tCAccountBean);
            r10.d.H0().i1(tCAccountBean);
            r10.d.H0().k1(zd0.a.r().j0());
            zd0.a.r().k();
            qb0.a.d(str, "wwww: migrateAccountInfoToNewVersion end...");
        }
    }

    public AppManager c() {
        return this.f92534a;
    }

    public AppSettingsManager d() {
        return this.f92538e;
    }

    public m8.b f() {
        return this.f92539f;
    }

    public Executor g() {
        return this.f92547n;
    }

    public m1 h() {
        return this.f92545l;
    }

    public vm.c i() {
        return this.f92541h;
    }

    public da.a j() {
        return this.f92543j;
    }

    public OnboardingManager k() {
        return this.f92537d;
    }

    public RangeExtenderManager l() {
        return this.f92535b;
    }

    public com.tplink.hellotp.features.rules.b m() {
        return this.f92542i;
    }

    public com.tplink.hellotp.features.scene.b n() {
        return this.f92540g;
    }

    public aa.c o() {
        return this.f92544k;
    }

    public li.b p() {
        return this.f92546m;
    }

    public TaskManager q() {
        return this.f92536c;
    }

    public void r(Application application) {
        f92533p = application;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.f92547n = executorServiceNewCachedThreadPool;
        p000do.a.b(executorServiceNewCachedThreadPool);
        s();
        this.f92541h = new vm.d(application);
        this.f92534a = new AppManager(this, application);
        this.f92535b = new RangeExtenderManager(this, application);
        this.f92536c = new TaskManager(this, application);
        this.f92537d = new OnboardingManager(this, application);
        this.f92538e = new AppSettingsManager(this, application);
        r.e(f92532o, "startNetworkRequest");
        l.x().X(application, false);
        zd0.a aVarS = zd0.a.s(application);
        aVarS.l0(application);
        aVarS.P0(false);
        c cVar = new c(application, null);
        application.registerActivityLifecycleCallbacks(cVar);
        application.registerComponentCallbacks(cVar);
        application.registerActivityLifecycleCallbacks(new x7.a(this));
        this.f92540g = new com.tplink.hellotp.features.scene.c(application);
        this.f92542i = new com.tplink.hellotp.features.rules.c(application);
        this.f92543j = new da.a(ClientFactory.getActivityCenterClient(), this.f92547n);
        this.f92544k = new aa.d(application);
        this.f92545l = new com.tplink.hellotp.dependencyinjection.a(application);
        this.f92546m = new li.b(application);
        AppStartUpTaskExecutor.k(application);
        wc0.i.k().o(application);
        FdSanitizer.b(0);
        o.r().E(aVarS);
        bb.j.d().e(aVarS);
        if (!zd0.a.r().e0() && zd0.a.r().d0() && zd0.a.r().k0()) {
            w();
        }
        a80.e.n(application);
        SDKAccountManager.getInstance().setPassword(zd0.a.r().P());
    }

    protected void s() {
        this.f92539f = new m8.b(this, m8.a.a(f92533p), new a());
    }

    public boolean x() {
        return c.f92549f;
    }
}
