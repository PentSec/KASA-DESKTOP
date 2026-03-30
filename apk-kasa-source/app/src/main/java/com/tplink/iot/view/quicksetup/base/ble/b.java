package com.tplink.iot.view.quicksetup.base.ble;

import android.app.Activity;
import androidx.core.app.ActivityCompat;

/* JADX INFO: compiled from: BlePermissionHandler.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f55532a = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f55533b = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    public static void a(int i11, String[] strArr, int[] iArr, a aVar) {
        if (i11 == 25) {
            if (b(iArr, f55533b)) {
                aVar.b(i11);
                return;
            } else {
                aVar.a(i11);
                return;
            }
        }
        if (i11 != 32) {
            return;
        }
        if (b(iArr, f55532a)) {
            aVar.b(i11);
        } else {
            aVar.a(i11);
        }
    }

    private static boolean b(int[] iArr, String[] strArr) {
        if (iArr.length < strArr.length) {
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
        ActivityCompat.requestPermissions(activity, f55532a, 32);
    }

    public static void d(Activity activity) {
        ActivityCompat.requestPermissions(activity, f55533b, 25);
    }
}
