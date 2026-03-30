package k40;

import android.text.TextUtils;
import io.netty.handler.codec.rtsp.RtspHeaders;
import m40.c;
import t40.b;

/* JADX INFO: compiled from: AccountMediaUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a() {
        String accessKey = b.f89911b.getAccessKey();
        return accessKey == null ? "" : accessKey;
    }

    public static String b() {
        String strD = d();
        return !TextUtils.isEmpty(strD) ? strD : RtspHeaders.Names.PUBLIC;
    }

    public static String c() {
        String environment = b.f89911b.getEnvironment();
        return environment == null ? "" : environment;
    }

    public static String d() {
        String loginCloudUserName = b.f89911b.getLoginCloudUserName();
        return loginCloudUserName == null ? "" : loginCloudUserName;
    }

    public static String e() {
        String loginToken = b.f89911b.getLoginToken();
        return loginToken == null ? "" : loginToken;
    }

    public static String f() {
        String mediaLoginPassword = b.f89911b.getMediaLoginPassword();
        return mediaLoginPassword == null ? "" : mediaLoginPassword;
    }

    public static String g() {
        return b.f89911b.getCipcServerUrl();
    }

    public static String h() {
        String secret = b.f89911b.getSecret();
        return secret == null ? "" : secret;
    }

    public static String i() {
        String serverUrl = b.f89911b.getServerUrl();
        return serverUrl == null ? "" : serverUrl;
    }

    public static boolean j() {
        return b.f89911b.isCipcEnable();
    }

    public static boolean k() {
        return !c.a();
    }

    public static boolean l() {
        return !c.b();
    }

    public static boolean m() {
        return !c.a();
    }

    public static boolean n() {
        return !c.b();
    }

    public static boolean o() {
        return !c.a();
    }

    public static boolean p() {
        return !c.b();
    }

    public static boolean q() {
        return b.f89911b.isMqttEnable();
    }

    public static boolean r() {
        return b.f89911b.isOldProcessEnable();
    }

    public static boolean s() {
        return !c.a();
    }

    public static boolean t() {
        return b.f89911b.isRelayRefactorCanaryUser();
    }

    public static boolean u() {
        return !c.b();
    }

    public static boolean v() {
        return !c.a();
    }

    public static boolean w() {
        return !c.b();
    }
}
