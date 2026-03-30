package com.tplink.libbaseui.base.core;

import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libcloud.repository.TCProtocolRepository;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: ApplicationStateReceiver.java */
/* JADX INFO: loaded from: classes6.dex */
public class l implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f64153i = "l";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final c f64154k = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static List<Activity> f64155o = Collections.synchronizedList(new LinkedList());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static d f64156p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<c> f64157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f64158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f64160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference<Activity> f64161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f64162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f64163g;

    /* JADX INFO: compiled from: ApplicationStateReceiver.java */
    public interface b extends c {
        void b();

        void d(BaseActivity baseActivity);

        void e();

        void f(BaseActivity baseActivity);

        void g(BaseActivity baseActivity, Bundle bundle);

        void h(BaseActivity baseActivity);
    }

    /* JADX INFO: compiled from: ApplicationStateReceiver.java */
    public interface c {
        void a();

        void c();
    }

    /* JADX INFO: compiled from: ApplicationStateReceiver.java */
    public interface d {
        void b();

        boolean c(Activity activity);

        void d();

        void onActivityResumed(Activity activity);
    }

    /* JADX INFO: compiled from: ApplicationStateReceiver.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final l f64164a = new l(null);
    }

    /* synthetic */ l(a aVar) {
        this();
    }

    private void a() {
        StatusBarNotification[] activeNotifications;
        AppContext appContext = AppContext.f64084c;
        if (appContext == null) {
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) appContext.getSystemService(StreamControlType.NOTIFICATION);
            if (notificationManager == null || (activeNotifications = notificationManager.getActiveNotifications()) == null) {
                return;
            }
            if ((Build.VERSION.SDK_INT < 29 || activeNotifications.length < 25) && activeNotifications.length < 50) {
                return;
            }
            qb0.a.f(StreamControlType.NOTIFICATION, "up to limit number, do clear all");
            notificationManager.cancelAll();
        } catch (Exception unused) {
            qb0.a.f(StreamControlType.NOTIFICATION, "checkNotificationsOutOfLimit--error");
        }
    }

    public static void b(Class<?> cls) {
        List<Activity> list = f64155o;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Activity> it = f64155o.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if (next.getClass().equals(cls)) {
                it.remove();
                next.finish();
            }
        }
    }

    public static Activity c() {
        if (e.f64164a.f64161e != null) {
            return e.f64164a.f64161e.get();
        }
        return null;
    }

    public static boolean d() {
        return e.f64164a.f64160d;
    }

    public static boolean e() {
        d dVar;
        try {
            if (f64155o.size() > 0 && (dVar = f64156p) != null) {
                List<Activity> list = f64155o;
                if (dVar.c(list.get(list.size() - 1))) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private void f() {
        qb0.a.f(f64153i, "App goto background!");
        this.f64160d = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f64163g = jCurrentTimeMillis;
        f00.a.b(jCurrentTimeMillis, this.f64162f);
        for (c cVar : this.f64157a) {
            if (cVar != null) {
                cVar.c();
            }
        }
    }

    private void g() {
        qb0.a.q(f64153i, "App goto foreground!");
        this.f64162f = System.currentTimeMillis();
        for (c cVar : this.f64157a) {
            if (cVar != null) {
                cVar.a();
            }
        }
        this.f64160d = true;
        a();
    }

    private void h() {
        sz.b.f89486a.x();
    }

    private void i(Activity activity) {
        List<Activity> list = f64155o;
        if (list != null) {
            list.remove(activity);
        }
    }

    private void j(Activity activity) {
        List<Activity> list = f64155o;
        if (list != null) {
            list.add(activity);
        }
    }

    public static void k() {
        l(f64154k);
        d dVar = f64156p;
        if (dVar != null) {
            dVar.b();
        }
    }

    public static void l(c cVar) {
        if (cVar == null || e.f64164a.f64157a.contains(cVar)) {
            return;
        }
        e.f64164a.f64157a.add(cVar);
        if (cVar instanceof b) {
            ((b) cVar).e();
        }
    }

    public static void m(Application application) {
        application.registerActivityLifecycleCallbacks(e.f64164a);
        application.registerComponentCallbacks(e.f64164a);
    }

    public static void n(@NonNull d dVar) {
        f64156p = dVar;
    }

    public static void o() {
        p(f64154k);
        d dVar = f64156p;
        if (dVar != null) {
            dVar.d();
        }
    }

    public static void p(c cVar) {
        if (cVar != null) {
            e.f64164a.f64157a.remove(cVar);
            if (cVar instanceof b) {
                ((b) cVar).b();
            }
        }
    }

    public static void q(Application application) {
        application.unregisterActivityLifecycleCallbacks(e.f64164a);
        application.unregisterComponentCallbacks(e.f64164a);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof BaseActivity) {
            for (c cVar : this.f64157a) {
                if (cVar instanceof b) {
                    ((b) cVar).g((BaseActivity) activity, bundle);
                }
            }
        }
        FragmentStateReceiver.k(activity);
        j(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity instanceof BaseActivity) {
            for (c cVar : this.f64157a) {
                if (cVar instanceof b) {
                    ((b) cVar).h((BaseActivity) activity);
                }
            }
        }
        FragmentStateReceiver.q(activity);
        i(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (activity instanceof BaseActivity) {
            for (c cVar : this.f64157a) {
                if (cVar instanceof b) {
                    ((b) cVar).d((BaseActivity) activity);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity instanceof BaseActivity) {
            for (c cVar : this.f64157a) {
                if (cVar instanceof b) {
                    ((b) cVar).f((BaseActivity) activity);
                }
            }
        }
        d dVar = f64156p;
        if (dVar != null) {
            dVar.onActivityResumed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f64161e = new WeakReference<>(activity);
        if (this.f64158b <= 0) {
            g();
        }
        int i11 = this.f64159c;
        if (i11 < 0) {
            this.f64159c = i11 + 1;
        } else {
            this.f64158b++;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.f64159c--;
            return;
        }
        int i11 = this.f64158b - 1;
        this.f64158b = i11;
        if (i11 <= 0) {
            f();
            h();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        if (i11 == 20) {
            h();
        }
    }

    private l() {
        this.f64157a = new ArrayList();
        this.f64158b = 0;
        this.f64159c = 0;
        this.f64160d = false;
        this.f64162f = -1L;
        this.f64163g = -1L;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
    }

    /* JADX INFO: compiled from: ApplicationStateReceiver.java */
    class a implements c {
        a() {
        }

        @Override // com.tplink.libbaseui.base.core.l.c
        public void a() {
            ((TCProtocolRepository) s7.b.a(u10.a.g(), TCProtocolRepository.class)).f().R0(jf0.a.c()).L0();
        }

        @Override // com.tplink.libbaseui.base.core.l.c
        public void c() {
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
