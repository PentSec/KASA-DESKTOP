package jo;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponseType;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: StringDownloader.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f80249b = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f80250a;

    public b(a aVar) {
        this.f80250a = aVar;
    }

    @Nullable
    private static InputStream b(String str) throws IOException {
        ByteArrayInputStream byteArrayInputStream;
        try {
            HttpClient httpClient = new HttpClient(Utils.G(), str);
            httpClient.setResponseType(HttpResponseType.BYTES);
            httpClient.setRequestMethod(SSLClient.HTTP_GET);
            byteArrayInputStream = new ByteArrayInputStream(httpClient.k().getBytes());
            byteArrayInputStream.close();
        } catch (Exception e11) {
            r.c(f80249b, "Failed to download file", e11);
            byteArrayInputStream = null;
        }
        return byteArrayInputStream;
    }

    private String c(String str) {
        try {
            InputStream inputStreamB = b(str);
            return inputStreamB != null ? g(new BufferedReader(new InputStreamReader(inputStreamB, Charset.forName("UTF-8")), 8)) : "";
        } catch (IOException e11) {
            r.c(f80249b, "Failed to download file", e11);
            return "";
        }
    }

    private String g(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i11 = bufferedReader.read();
            if (i11 == -1) {
                String string = sb2.toString();
                r.a(f80249b, "Downloaded String: " + string);
                return string;
            }
            sb2.append((char) i11);
        }
    }

    @WorkerThread
    public void a() {
        String strE = e();
        String strD = d();
        if (TextUtils.a(strD) || TextUtils.a(strE)) {
            return;
        }
        String strReplaceAll = c(strE).replaceAll("\n", "");
        if (TextUtils.a(strReplaceAll)) {
            return;
        }
        String strA = this.f80250a.a(strReplaceAll);
        if (!TextUtils.a(strA)) {
            f(strA, strReplaceAll);
            return;
        }
        String strC = c(strD);
        if (!TextUtils.a(strC) && strReplaceAll.equalsIgnoreCase(Utils.Y(strC))) {
            this.f80250a.b(strReplaceAll, strC);
            f(strC, strReplaceAll);
        }
    }

    public abstract String d();

    public abstract String e();

    public abstract void f(String str, String str2);
}
