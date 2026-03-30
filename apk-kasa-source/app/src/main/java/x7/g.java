package x7;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TPActivityManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f92530b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f92531a;

    public static g a() {
        if (f92530b == null) {
            synchronized (g.class) {
                if (f92530b == null) {
                    f92530b = new g();
                }
            }
        }
        return f92530b;
    }

    public void b(Activity activity) {
        this.f92531a = new WeakReference<>(activity);
    }
}
