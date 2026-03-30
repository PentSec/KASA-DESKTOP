package l00;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.e;
import com.google.gson.j;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;

/* JADX INFO: compiled from: KasaOnboardingAnalyticsUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static void a(String str, String str2, String str3, String str4, String str5) {
        String strM = u10.a.m();
        j jVar = new j();
        j jVar2 = new j();
        jVar.r("type", str3);
        jVar.r("model", str4);
        jVar.r("WIFI", str2);
        jVar.r("device_id", str);
        e eVar = new e();
        eVar.o(jVar);
        jVar2.o("device_list", eVar);
        jVar2.r("user_email", strM);
        String strG = xc0.b.g(jVar2);
        j jVar3 = new j();
        j jVar4 = new j();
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
}
