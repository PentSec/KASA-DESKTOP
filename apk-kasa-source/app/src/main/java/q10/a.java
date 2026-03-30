package q10;

import android.text.TextUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpmediastatistics.SSLClient;
import r10.d;

/* JADX INFO: compiled from: TrialIoTEnvironment.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f86880a;

    static {
        z();
        f86880a = "iot.kasa.api";
    }

    public static boolean A() {
        return !y() || z();
    }

    public static boolean B() {
        return true;
    }

    public static void C(n7.a aVar) {
        if (y()) {
            aVar.B(k(), null);
            aVar.B(l(), null);
            aVar.B(m(), null);
            aVar.B(u(), null);
            aVar.B(o(), null);
            aVar.B(a(), null);
            aVar.B(g(), null);
            aVar.B(f86880a, null);
            return;
        }
        aVar.B("nbu.iot-app-server.app", null);
        aVar.B("nbu.iot-cloud-gateway.app", null);
        aVar.B("nbu.iot-security.appdevice", null);
        aVar.B("tapocare.app.nbu", null);
        aVar.B("basic.oauth-server.app.prd", null);
        aVar.B("iot.alexa.tapo.prd", null);
        aVar.B("iot.google.prd", null);
        aVar.B(f86880a, null);
    }

    public static void D(String str) {
        d.H0().k("sp_iot_test_environment", str);
    }

    public static void E(String str) {
        d.H0().k("sp_relay_cipc_environment", str);
    }

    public static void F(String str) {
        d.H0().k("sp_tapo_care_environment", str);
    }

    private static String a() {
        return A() ? "iot.alexa.tapo.prd" : "nbu.alexa.api.beta";
    }

    public static String b() {
        String strQ = q();
        return "dist".equals(strQ) ? "prod" : TextUtils.isEmpty(strQ) ? AppEnvironment.BETA : strQ;
    }

    public static String c() {
        return A() ? "4d11b6b9d5ea4d19a829adbb9714b057" : "c5346f1ee6b54cd4b91908f430be0dd8";
    }

    public static String d() {
        return A() ? "6ed7d97f3e73467f8a5bab90b577ba4c" : "7d8b75223d674cdab23651d918434d81";
    }

    public static String e() {
        return A() ? B() ? "https://n-wap.tplinkcloud.com" : "https://n-wap-gw.tplinkcloud.com" : "https://n-wap-beta.tplinkcloud.com";
    }

    public static String f() {
        return A() ? "https://account-delete.tplinkcloud.com/" : "https://account-delete-beta.tplinkcloud.com/";
    }

    private static String g() {
        return A() ? "iot.google.prd" : "iot.google.beta";
    }

    public static String h() {
        if (!y()) {
            return "https://iot.alexa.tapo.prd";
        }
        return SSLClient.HTTPS_PREFIX + a();
    }

    public static String i() {
        if (!y()) {
            return "https://nbu.iot-app-server.app";
        }
        return SSLClient.HTTPS_PREFIX + k();
    }

    public static String j() {
        if (!y()) {
            return "https://iot.google.prd";
        }
        return SSLClient.HTTPS_PREFIX + g();
    }

    public static String k() {
        return "nbu.iot-app-server.app" + w();
    }

    public static String l() {
        return "nbu.iot-cloud-gateway.app" + w();
    }

    public static String m() {
        return "nbu.iot-security.appdevice" + w();
    }

    public static String n() {
        if (!y()) {
            return "https://basic.oauth-server.app.prd";
        }
        return SSLClient.HTTPS_PREFIX + o();
    }

    private static String o() {
        return A() ? "basic.oauth-server.app.prd" : "basic.oauth-server.app.beta";
    }

    public static String p() {
        String str;
        if (!y()) {
            return "cipc.api";
        }
        String strR = r();
        if (TextUtils.isEmpty(strR) || "dist".equals(strR) || AppEnvironment.BETA.equals(strR)) {
            str = "";
        } else if ("beta2".equals(strR)) {
            str = ".uat2";
        } else {
            str = "." + strR;
        }
        return "cipc.api" + str;
    }

    public static String q() {
        return d.H0().f("sp_iot_test_environment", "");
    }

    public static String r() {
        return d.H0().f("sp_relay_cipc_environment", "");
    }

    public static String s() {
        return d.H0().f("sp_tapo_care_environment", "");
    }

    public static String t() {
        if (!y()) {
            return "https://tapocare.app.nbu";
        }
        return SSLClient.HTTPS_PREFIX + u();
    }

    public static String u() {
        String str;
        if (!y()) {
            return "tapocare.app.nbu";
        }
        String strS = s();
        if ("dev".equals(strS)) {
            str = ".alpha";
        } else if (TextUtils.isEmpty(strS) || "dist".equals(strS) || AppEnvironment.BETA.equals(strS)) {
            str = "";
        } else {
            str = "." + strS;
        }
        return "tapocare.app.nbu" + str;
    }

    public static String v() {
        if (!y()) {
            return "https://tapo.tplinkcloud.com";
        }
        String strS = s();
        return "dev".equals(strS) ? "https://tapo-alpha.tplinkcloud.com" : "beta2".equals(strS) ? "https://tapo-beta2.tplinkcloud.com" : "beta3".equals(strS) ? "https://tapo-beta3.tplinkcloud.com" : "beta4".equals(strS) ? "https://tapo-beta4.tplinkcloud.com" : "beta5".equals(strS) ? "https://tapo-beta5.tplinkcloud.com" : "beta6".equals(strS) ? "https://tapo-beta6.tplinkcloud.com" : AppEnvironment.STAGING.equals(strS) ? "https://tapo-staging.tplinkcloud.com" : "dist".equals(strS) ? "https://tapo.tplinkcloud.com" : "https://tapo-care-beta.tplinknbu.com";
    }

    private static String w() {
        String strQ = q();
        qb0.a.f("test111", "getTestEnvi=" + strQ);
        if ("dist".equals(strQ)) {
            return "";
        }
        if (TextUtils.isEmpty(strQ)) {
            strQ = AppEnvironment.BETA;
        }
        return "." + strQ;
    }

    public static Boolean x() {
        return Boolean.FALSE;
    }

    public static boolean y() {
        return false;
    }

    public static boolean z() {
        return "dist".equals(q());
    }
}
