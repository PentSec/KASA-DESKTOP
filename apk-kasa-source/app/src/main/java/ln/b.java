package ln;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.libbaseui.base.utils.f0;

/* JADX INFO: compiled from: ContentLoadingProgressDialogFragment.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f82009a = "b";

    public static void a(AppCompatActivity appCompatActivity, String str, boolean z11) {
        new Bundle().putBoolean("EXTRA_KEY_USE_PROGRESS_INDICATOR", z11);
        e(appCompatActivity, str, "", true);
    }

    public static void b(AppCompatActivity appCompatActivity, String str) {
        d(appCompatActivity, str, false);
    }

    public static void c(AppCompatActivity appCompatActivity, String str, Bundle bundle) {
        if (appCompatActivity == null) {
            return;
        }
        f0.w(appCompatActivity);
    }

    public static void d(AppCompatActivity appCompatActivity, String str, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("EXTRA_KEY_USE_PROGRESS_INDICATOR", z11);
        c(appCompatActivity, str, bundle);
    }

    public static void e(AppCompatActivity appCompatActivity, String str, String str2, boolean z11) {
        if (appCompatActivity == null) {
            return;
        }
        f0.z(appCompatActivity, str2, z11);
    }

    public static void f(AppCompatActivity appCompatActivity, String str, String str2) {
        if (appCompatActivity == null) {
            return;
        }
        f0.y(appCompatActivity, str2);
    }

    public static void g(AppCompatActivity appCompatActivity, String str) {
        if (appCompatActivity == null) {
            return;
        }
        f0.j();
    }
}
