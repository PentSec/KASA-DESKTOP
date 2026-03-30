package r10;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: GrayConfigUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¨\u0006\u0003"}, d2 = {"", "urlStr", "a", "libcloud_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class c {
    public static final String a(String urlStr) {
        j.h(urlStr, "urlStr");
        try {
            URLConnection uRLConnectionOpenConnection = new URL(urlStr).openConnection();
            j.f(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDoOutput(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestMethod(SSLClient.HTTP_GET);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() != 200) {
                return "";
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), Charset.forName("UTF-8")), 8);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                int i11 = bufferedReader.read();
                if (i11 == -1) {
                    String string = sb2.toString();
                    j.g(string, "stringBuilder.toString()");
                    qb0.a.d("grey config: ", string);
                    return string;
                }
                sb2.append((char) i11);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
