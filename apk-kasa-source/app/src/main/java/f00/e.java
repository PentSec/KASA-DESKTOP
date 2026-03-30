package f00;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.j;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import xb0.c;

/* JADX INFO: compiled from: FirebaseCoreUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static e f75618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f75619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f75620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f75621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f75622h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f75623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private xb0.c f75624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f75625c = 100;

    private e() {
    }

    public static e a() {
        if (f75618d == null) {
            f75618d = new e();
        }
        return f75618d;
    }

    private String b(String str) {
        xb0.c cVar = this.f75624b;
        if (cVar == null) {
            return "";
        }
        try {
            return new String(Base64.encode(cVar.d(str), 2), "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public void c(f fVar) {
        this.f75623a = fVar;
        this.f75624b = new c.b().b(PlainEncryptKeyDelegate.e()).a();
    }

    public void d(String str, String str2) {
        e(str, str2, "");
    }

    public void e(String str, String str2, String str3) {
        String strB;
        if (f75618d == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("event_action", str2);
        bundle.putString("event_label", str3);
        s30.e.p().g(str, bundle);
        if (TextUtils.isEmpty(str3)) {
            strB = "";
        } else {
            String strD = u10.a.d();
            if (!TextUtils.isEmpty(strD)) {
                try {
                    j jVar = (j) xc0.b.b(str3, j.class);
                    jVar.r("account_id", strD);
                    str3 = xc0.b.g(jVar);
                } catch (Exception unused) {
                    qb0.a.b("FirebaseAnalytics gson exception");
                }
            }
            strB = b(str3);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("event_action", str2);
        int length = strB.length();
        if (length > 100) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = length - i11;
                if (i13 <= 0) {
                    break;
                }
                if (i13 > 100) {
                    bundle2.putString("event_value" + i12, strB.substring(i11, i11 + 100));
                } else {
                    bundle2.putString("event_value" + i12, strB.substring(i11, length));
                }
                i12++;
                i11 += 100;
            }
        } else {
            bundle2.putString("event_value", strB);
        }
        f75620f = f75619e;
        f75619e = str;
        f75622h = f75621g;
        f75621g = str2;
    }
}
