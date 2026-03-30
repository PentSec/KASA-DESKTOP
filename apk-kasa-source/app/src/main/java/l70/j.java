package l70;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;

/* JADX INFO: compiled from: NetworkUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class j {
    private static void a(Context context, String str) {
        if (context == null || ac0.b.d(str)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
        intent.setPackage("com.android.vending");
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    private static boolean b(String str, WebView webView, String str2) {
        if (AppType.TETHER.equals(str2)) {
            if (!str.contains("tplinkTetherInfo")) {
                return false;
            }
        } else if (!str.contains("tplinkDecoDisocverInfo")) {
            return false;
        }
        try {
            f(webView.getContext(), str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean c(String str, WebView webView) {
        if (!str.startsWith("https://play.google.com/store/apps/")) {
            return false;
        }
        String strSubstring = "";
        for (String str2 : str.split("\\?|&|#")) {
            if (str2.startsWith("id=")) {
                strSubstring = str2.substring(3);
            }
        }
        if (strSubstring.isEmpty()) {
            return false;
        }
        try {
            try {
                webView.getContext().getPackageManager().getPackageInfo("com.android.vending", 0);
                try {
                    a(webView.getContext(), strSubstring);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            } catch (Exception unused2) {
                f(webView.getContext(), str);
                return true;
            }
        } catch (Exception unused3) {
            return false;
        }
    }

    public static void d(@Nullable String str, @Nullable WebView webView, String str2) {
        if (webView == null || str == null || c(str, webView) || b(str, webView, str2)) {
            return;
        }
        webView.loadUrl(str);
    }

    public static void e(@Nullable String str, @Nullable WebView webView, String str2) {
        if (webView == null || str == null) {
            return;
        }
        c(str, webView);
        b(str, webView, str2);
        webView.loadUrl(str);
    }

    public static void f(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        context.startActivity(intent);
    }
}
