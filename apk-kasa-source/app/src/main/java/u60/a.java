package u60;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpgoogleassistant.config.AppType;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Formatter;

/* JADX INFO: compiled from: AppFlipVerifyUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    private static String a(byte[] bArr) {
        Formatter formatter = new Formatter();
        for (int i11 = 0; i11 < bArr.length - 1; i11++) {
            formatter.format("%02x:", Byte.valueOf(bArr[i11]));
        }
        formatter.format("%02x", Byte.valueOf(bArr[bArr.length - 1]));
        return formatter.toString().toUpperCase();
    }

    @Nullable
    private static String b(Context context, String str) throws PackageManager.NameNotFoundException {
        try {
            return a(MessageDigest.getInstance("SHA-256").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(context.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray()))).getEncoded()));
        } catch (NoSuchAlgorithmException | CertificateException unused) {
            qb0.a.d("AppFlip", "Failed to process the certificate");
            return null;
        }
    }

    public static boolean c(Context context, ComponentName componentName, Intent intent) {
        if (!f(context, componentName) || intent == null) {
            return false;
        }
        if (intent.hasExtra("CLIENT_ID")) {
            String stringExtra = intent.getStringExtra("CLIENT_ID");
            String stringExtra2 = intent.hasExtra("SCOPE") ? intent.getStringExtra("SCOPE") : null;
            stringExtra = intent.hasExtra("REDIRECT_URI") ? intent.getStringExtra("REDIRECT_URI") : null;
            Log.d("AppFlip", "clientId=" + stringExtra);
            Log.d("AppFlip", "scopes=" + stringExtra2);
            qb0.a.d("AppFlip", "redirectUri=" + stringExtra);
            stringExtra = stringExtra;
        }
        AppType appTypeF = q60.a.f(stringExtra);
        if (appTypeF == null) {
            return false;
        }
        return q60.a.g(appTypeF).equals(stringExtra);
    }

    @Nullable
    public static AppType d(Intent intent) {
        String queryParameter;
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        if (data != null) {
            queryParameter = data.getQueryParameter("CLIENT_ID".toLowerCase());
            String queryParameter2 = data.getQueryParameter("SCOPE".toLowerCase());
            String queryParameter3 = data.getQueryParameter("REDIRECT_URI".toLowerCase());
            String queryParameter4 = data.getQueryParameter(DefaultStatesBean.KEY_STATE);
            Log.d("AppFlip", "clientId=" + queryParameter);
            Log.d("AppFlip", "scopes=" + queryParameter2);
            qb0.a.d("AppFlip", "redirectUri=" + queryParameter3);
            qb0.a.d("AppFlip", "state=" + queryParameter4);
        } else {
            queryParameter = null;
        }
        AppType appTypeD = q60.a.d(queryParameter);
        if (q60.a.e(appTypeD).equals(queryParameter)) {
            return appTypeD;
        }
        return null;
    }

    @Nullable
    public static AppType e(Context context, ComponentName componentName, Intent intent) {
        String stringExtra;
        if (!f(context, componentName) || intent == null) {
            return null;
        }
        if (intent.hasExtra("CLIENT_ID")) {
            stringExtra = intent.getStringExtra("CLIENT_ID");
            String stringExtra2 = intent.hasExtra("SCOPE") ? intent.getStringExtra("SCOPE") : null;
            String stringExtra3 = intent.hasExtra("REDIRECT_URI") ? intent.getStringExtra("REDIRECT_URI") : null;
            Log.d("AppFlip", "clientId=" + stringExtra);
            Log.d("AppFlip", "scopes=" + stringExtra2);
            qb0.a.d("AppFlip", "redirectUri=" + stringExtra3);
        } else {
            stringExtra = null;
        }
        AppType appTypeF = q60.a.f(stringExtra);
        if (q60.a.g(appTypeF).equals(stringExtra)) {
            return appTypeF;
        }
        return null;
    }

    private static boolean f(Context context, ComponentName componentName) {
        if (componentName == null) {
            return false;
        }
        String packageName = componentName.getPackageName();
        if (!"com.google.android.googlequicksearchbox".equalsIgnoreCase(packageName)) {
            return false;
        }
        try {
            String strB = b(context, packageName);
            qb0.a.d("AppFlip", "fingerPrint=" + strB);
            return "F0:FD:6C:5B:41:0F:25:CB:25:C3:B5:33:46:C8:97:2F:AE:30:F8:EE:74:11:DF:91:04:80:AD:6B:2D:60:DB:83".equalsIgnoreCase(strB);
        } catch (PackageManager.NameNotFoundException unused) {
            qb0.a.d("AppFlip", "No such app is installed");
            return false;
        }
    }
}
