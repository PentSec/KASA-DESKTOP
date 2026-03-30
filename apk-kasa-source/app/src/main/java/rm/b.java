package rm;

import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.PublicKey;
import org.json.JSONException;
import sm.a;
import x7.i;

/* JADX INFO: compiled from: WebViewHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static String a(String str) {
        org.json.b bVar = new org.json.b();
        try {
            bVar.put("params", c(b(str), "UTF-8"));
            return bVar.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static String b(String str) throws Throwable {
        PublicKey publicKeyA = sm.b.a(i.e(), "rsa/app_public_key.pem");
        if (publicKeyA == null) {
            return null;
        }
        try {
            return new String(Base64.encode(new a.b().h(publicKeyA).a().m(str), 2), "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    private static String c(String str, String str2) {
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
