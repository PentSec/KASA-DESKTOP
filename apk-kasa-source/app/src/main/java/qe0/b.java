package qe0;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: ZXingLibrary.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static void a(Context context) {
        if (context == null) {
            return;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        pe0.a.f86503c = displayMetrics.density;
        pe0.a.f86504d = displayMetrics.densityDpi;
        pe0.a.f86501a = displayMetrics.widthPixels;
        pe0.a.f86502b = displayMetrics.heightPixels;
        pe0.a.f86505e = pe0.a.a(context, r1);
        pe0.a.f86506f = pe0.a.a(context, displayMetrics.heightPixels);
    }
}
