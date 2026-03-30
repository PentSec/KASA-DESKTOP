package i40;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tplink.libtpanalytics.utils.FragmentStateMonitor;
import java.util.Stack;

/* JADX INFO: compiled from: ActivityLifecycleMonitor.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f77796e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f77797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f77798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Stack<Activity> f77799c = new Stack<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Application.ActivityLifecycleCallbacks f77800d = new C0522a();

    /* JADX INFO: compiled from: ActivityLifecycleMonitor.java */
    public interface b {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: ActivityLifecycleMonitor.java */
    public interface c {
        void a(String str);
    }

    private a() {
    }

    public static a f() {
        if (f77796e == null) {
            synchronized (a.class) {
                if (f77796e == null) {
                    f77796e = new a();
                }
            }
        }
        return f77796e;
    }

    public void d() {
        this.f77797a = null;
        this.f77798b = null;
    }

    public void e(b bVar, c cVar) {
        this.f77797a = bVar;
        this.f77798b = cVar;
    }

    public String g() {
        return this.f77799c.size() != 0 ? this.f77799c.peek().getClass().getSimpleName() : "";
    }

    public void h(Application application) {
        application.registerActivityLifecycleCallbacks(this.f77800d);
    }

    /* JADX INFO: renamed from: i40.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityLifecycleMonitor.java */
    class C0522a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f77801a = 0;

        C0522a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            FragmentStateMonitor.i().m(activity);
            a.this.f77799c.push(activity);
            String simpleName = a.this.f77799c.size() > 1 ? ((Activity) a.this.f77799c.get(a.this.f77799c.size() - 2)).getClass().getSimpleName() : "";
            if (a.this.f77798b != null) {
                a.this.f77798b.a(simpleName);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            FragmentStateMonitor.i().o(activity);
            if (a.this.f77799c.isEmpty()) {
                return;
            }
            if (a.this.f77799c.indexOf(activity) != a.this.f77799c.size() - 1) {
                a.this.f77799c.remove(activity);
                return;
            }
            String simpleName = ((Activity) a.this.f77799c.peek()).getClass().getSimpleName();
            a.this.f77799c.remove(activity);
            if (a.this.f77798b != null) {
                a.this.f77798b.a(simpleName);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            int i11 = this.f77801a + 1;
            this.f77801a = i11;
            if (i11 != 1 || a.this.f77797a == null) {
                return;
            }
            a.this.f77797a.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i11 = this.f77801a;
            if (i11 > 0) {
                int i12 = i11 - 1;
                this.f77801a = i12;
                if (i12 != 0 || a.this.f77797a == null) {
                    return;
                }
                a.this.f77797a.b();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
