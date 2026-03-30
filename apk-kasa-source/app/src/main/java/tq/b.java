package tq;

import android.net.Uri;
import com.tplink.iot.view.quicksetup.base.f;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import g80.t;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import pf0.j;

/* JADX INFO: compiled from: UserManualUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\b\u0010\u0001\u001a\u00020\u0000H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u001a\u001c\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\n"}, d2 = {"", "e", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "d", "urlStr", "Lkotlin/Function0;", "Lpf0/j;", "onSuccess", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final void b(final String urlStr, final yf0.a<j> onSuccess) {
        kotlin.jvm.internal.j.h(urlStr, "urlStr");
        kotlin.jvm.internal.j.h(onSuccess, "onSuccess");
        new Thread(new Runnable() { // from class: tq.a
            @Override // java.lang.Runnable
            public final void run() {
                b.c(urlStr, onSuccess);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(String urlStr, yf0.a onSuccess) {
        kotlin.jvm.internal.j.h(urlStr, "$urlStr");
        kotlin.jvm.internal.j.h(onSuccess, "$onSuccess");
        try {
            URL url = new URL(urlStr);
            qb0.a.f("UserManual", "GET User Manual Url [" + urlStr + ']');
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            kotlin.jvm.internal.j.f(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod(SSLClient.HTTP_GET);
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                onSuccess.invoke();
            }
            qb0.a.f("UserManual", "User Manual Url [" + urlStr + "] responseCode: " + responseCode);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static final String d(BaseALIoTDevice baseALIoTDevice) {
        String strName;
        Uri.Builder builderBuildUpon = Uri.parse(e()).buildUpon();
        builderBuildUpon.appendQueryParameter("modelNo", baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
        builderBuildUpon.appendQueryParameter("productVersion", baseALIoTDevice != null ? baseALIoTDevice.getDeviceHwVer() : null);
        builderBuildUpon.appendQueryParameter("lang", t.d());
        if (baseALIoTDevice == null || (strName = baseALIoTDevice.getSpecs()) == null) {
            strName = f.a().name();
        }
        builderBuildUpon.appendQueryParameter("deviceSpec", strName);
        String string = builderBuildUpon.toString();
        kotlin.jvm.internal.j.g(string, "builder.toString()");
        return string;
    }

    private static final String e() {
        return q10.a.A() ? "https://www.tapo.com/app/quick-installation-guide/?app=TAPO" : "https://test.tapo.com/app/quick-installation-guide/?app=TAPO";
    }
}
