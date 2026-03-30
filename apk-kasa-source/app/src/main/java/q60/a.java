package q60;

import com.tplink.libtpgoogleassistant.config.AppType;
import java.util.Arrays;

/* JADX INFO: compiled from: AppFlipConfigs.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f87018a = false;

    public static String a() {
        return f87018a ? "https://api-staging.tplinkra.com/oauth/authorize" : "https://api.tplinkra.com/oauth/authorize";
    }

    public static String b() {
        return f87018a ? "https://use1-oauth-beta.tplinkcloud.com/oauth2/authorize" : "https://oauth.tplinkcloud.com/oauth2/authorize";
    }

    public static String c() {
        return f87018a ? "alexa_tapo.plug.staging" : "alexa_tapo.plug.prd";
    }

    public static AppType d(String str) {
        if (Arrays.asList("828aa79a-cddb-47ea-8e38-c34f77462215", "78a08596-7e67-4218-a933-4e5f0bd427f2").contains(str)) {
            return AppType.KASA;
        }
        if (Arrays.asList("a5c01d1aa818c3be862f25846add6b8fba1dc488ca22ca15", "27b13ca6c27d58e2ec50d8f8d8c38129fed3926362fed253").contains(str)) {
            return AppType.TAPO;
        }
        return null;
    }

    public static String e(AppType appType) {
        return appType == null ? "" : f87018a ? appType == AppType.KASA ? "828aa79a-cddb-47ea-8e38-c34f77462215" : "a5c01d1aa818c3be862f25846add6b8fba1dc488ca22ca15" : appType == AppType.KASA ? "78a08596-7e67-4218-a933-4e5f0bd427f2" : "27b13ca6c27d58e2ec50d8f8d8c38129fed3926362fed253";
    }

    public static AppType f(String str) {
        if (Arrays.asList("bc5ff2f0-f696-461b-9bdc-2ef0ce893250", "be9b53b0-c777-4a2b-b16e-3c3b9a3d3bce").contains(str)) {
            return AppType.KASA;
        }
        if (Arrays.asList("b2627c5b5151a1dbf6c7a4358eec6a0622d20953b98fd7a6", "440140a223c5f15ae3958b351f47bf057c7771d231d21d60").contains(str)) {
            return AppType.TAPO;
        }
        return null;
    }

    public static String g(AppType appType) {
        return appType == null ? "" : f87018a ? appType == AppType.KASA ? "bc5ff2f0-f696-461b-9bdc-2ef0ce893250" : "b2627c5b5151a1dbf6c7a4358eec6a0622d20953b98fd7a6" : appType == AppType.KASA ? "be9b53b0-c777-4a2b-b16e-3c3b9a3d3bce" : "440140a223c5f15ae3958b351f47bf057c7771d231d21d60";
    }

    public static String h(AppType appType) {
        return f87018a ? appType == AppType.KASA ? "https://madeby.google.com/home-app/?deeplink=setup%2Fha_linking%3Fagent_id%3Dextreme-zephyr-158019" : "https://madeby.google.com/home-app/?deeplink=setup%2Fha_linking%3Fagent_id%3Dtp-tapo-beta" : appType == AppType.KASA ? "https://madeby.google.com/home-app/?deeplink=setup%2Fha_linking%3Fagent_id%3Dtriple-bonito-158019" : "https://madeby.google.com/home-app/?deeplink=setup%2Fha_linking%3Fagent_id%3Dtp-tapo-983f0";
    }

    public static String i() {
        return f87018a ? "google_assistant_tapo.plug.staging" : "google_assistant_tapo.plug.prd";
    }
}
