package com.tplink.iot.view.quicksetup.base.wifi;

import android.app.Activity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: WiFiPermissionHandler.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f55593a = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    public static void a(int i11, String[] strArr, int[] iArr, a aVar) {
        if (i11 != 25) {
            return;
        }
        if (b(iArr)) {
            aVar.b();
        } else {
            aVar.a();
        }
    }

    private static boolean b(int[] iArr) {
        if (iArr.length < f55593a.length) {
            return false;
        }
        for (int i11 : iArr) {
            if (Integer.valueOf(i11).intValue() != 0) {
                return false;
            }
        }
        return true;
    }

    public static void c(Activity activity) {
        ActivityCompat.requestPermissions(activity, f55593a, 25);
    }

    public static void d(Fragment fragment) {
        fragment.requestPermissions(f55593a, 25);
    }
}
