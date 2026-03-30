package com.tplink.libbaseui.base.core;

import android.os.Build;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: AppEnvironment.java */
/* JADX INFO: loaded from: classes6.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f64140b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f64142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f64143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f64144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f64145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f64146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f64147i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f64139a = c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f64141c = "Android " + Build.VERSION.RELEASE;

    static {
        String str = Build.MODEL;
        f64145g = str;
        f64146h = Build.MANUFACTURER + SSLClient.WHITE_SPACE + str;
        f64147i = "1";
    }

    public static m10.a b() {
        return new m10.a(f64139a, f64140b, f64146h, f64147i, f64141c, f64142d, f64143e, f64144f, d());
    }

    public static String c() {
        return m.j() ? "Kasa_Android_Mix" : m.i() ? "Kasa_Android_Mix_dev" : "TP-Link_Tapo_Android";
    }

    private static String d() {
        final String strJ0 = r10.d.H0().j0();
        if (org.apache.commons.lang.e.d(strJ0)) {
            FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.tplink.libbaseui.base.core.g
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    h.f(strJ0, task);
                }
            });
        }
        qb0.a.d("deviceToken", "localDeviceToken=" + strJ0);
        return strJ0;
    }

    public static String e() {
        return q10.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(String str, Task task) {
        String str2;
        if (task.isSuccessful()) {
            str2 = (String) task.getResult();
            qb0.a.d("deviceToken", "deviceToken=" + str2);
        } else {
            qb0.a.d("deviceToken", "unable to get deviceToken");
            str2 = "";
        }
        if (org.apache.commons.lang.e.d(str2) || str2.equals(str)) {
            return;
        }
        r10.d.H0().N1(str2);
        qb0.a.d("deviceToken", "deviceToken refresh=" + str2);
    }
}
