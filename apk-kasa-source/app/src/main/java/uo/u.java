package uo;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;

/* JADX INFO: compiled from: QuickSetupFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class u {
    private static long a() {
        return (System.currentTimeMillis() - AppContext.f64084c.f64085a) / 1000;
    }

    private static String b(int i11, String str, String str2, String str3) {
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.q("error_code", Integer.valueOf(i11));
        jVar.r("account_id", str);
        jVar.r("saved_password", ac0.a.h(str3));
        jVar.r("email", ac0.a.h(str2));
        jVar.q("since_launch_time", Long.valueOf(a()));
        return xc0.b.g(jVar);
    }

    public static void c(String str, String str2, String str3, String str4, String str5) {
        String strM = u10.a.m();
        com.google.gson.j jVar = new com.google.gson.j();
        com.google.gson.j jVar2 = new com.google.gson.j();
        jVar.r("type", str3);
        jVar.r("model", str4);
        jVar.r("WIFI", str2);
        jVar.r("device_id", str);
        com.google.gson.e eVar = new com.google.gson.e();
        eVar.o(jVar);
        jVar2.o("device_list", eVar);
        jVar2.r("user_email", strM);
        String strG = xc0.b.g(jVar2);
        com.google.gson.j jVar3 = new com.google.gson.j();
        com.google.gson.j jVar4 = new com.google.gson.j();
        jVar3.r("type", str3);
        jVar3.r("model", str4);
        jVar3.r(FirebaseAnalytics.Param.LOCATION, str5);
        jVar3.r("device_id", str);
        jVar4.o("device_info", jVar3);
        jVar4.r("user_email", strM);
        String strG2 = xc0.b.g(jVar4);
        f00.e.a().e("user_assets", "add_device", strG);
        f00.e.a().e(ResetParams.ON_BOARDING, "onboarding_succeed", strG2);
    }

    private static void d(String str, String str2, String str3) {
        f00.e.a().e(str, str2, str3);
    }

    public static void e(int i11, String str, String str2, String str3) {
        d(ResetParams.ON_BOARDING, "check_password_fail", b(i11, str, str2, str3));
    }

    public static void f(int i11, String str, String str2, String str3) {
        d(ResetParams.ON_BOARDING, "check_password_fail_other", b(i11, str, str2, str3));
    }

    public static void g(int i11) {
        String strM = u10.a.m();
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.q("error_code", Integer.valueOf(i11));
        jVar.r("user_email", strM);
        f00.e.a().e(ResetParams.ON_BOARDING, "onboarding_failed", xc0.b.g(jVar));
    }

    public static void h(int i11, String str, String str2, String str3) {
        d(ResetParams.ON_BOARDING, "offline_account_info_empty", b(i11, str, str2, str3));
    }

    public static void i(int i11, String str, String str2, String str3) {
        d(ResetParams.ON_BOARDING, "online_account_info_empty", b(i11, str, str2, str3));
    }

    public static void j(int i11, String str, String str2, String str3) {
        d(ResetParams.ON_BOARDING, "check_password_success", b(i11, str, str2, str3));
    }
}
