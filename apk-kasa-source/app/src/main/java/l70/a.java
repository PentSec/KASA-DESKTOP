package l70;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Stack;

/* JADX INFO: compiled from: ActivityLifecycleMonitor.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f81735c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Stack<Activity> f81736a = new Stack<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application.ActivityLifecycleCallbacks f81737b = new C0594a();

    private a() {
    }

    public static a b() {
        if (f81735c == null) {
            synchronized (a.class) {
                if (f81735c == null) {
                    f81735c = new a();
                }
            }
        }
        return f81735c;
    }

    public WeakReference<Activity> c() {
        return this.f81736a.size() != 0 ? new WeakReference<>(this.f81736a.peek()) : new WeakReference<>(null);
    }

    public void d(Application application) {
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.f81737b);
        }
    }

    /* JADX INFO: renamed from: l70.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityLifecycleMonitor.java */
    class C0594a implements Application.ActivityLifecycleCallbacks {
        C0594a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            a.this.f81736a.push(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            a.this.f81736a.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
