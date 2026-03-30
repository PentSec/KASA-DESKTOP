package y7;

import android.app.ActivityManager;
import android.content.Context;
import com.tplink.hellotp.util.r;

/* JADX INFO: compiled from: AppReset.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f93132a = "a";

    public static void a(Context context) {
        r.a(f93132a, "Perform application data reset");
        b(context);
    }

    private static void b(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return;
        }
        boolean zClearApplicationUserData = activityManager.clearApplicationUserData();
        r.a(f93132a, "Application data reset successfully? " + zClearApplicationUserData);
    }
}
