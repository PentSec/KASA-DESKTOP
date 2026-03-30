package v20;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: RequestInterceptor.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f91132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f91133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f91134c;

    public b(@NonNull String str, @NonNull a aVar, @NonNull String str2) {
        this.f91132a = str;
        this.f91133b = aVar;
        this.f91134c = str2;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builderAddHeader = request.newBuilder().addHeader("Referer", this.f91132a).addHeader("Accept", HttpHeaders.Values.APPLICATION_JSON).addHeader("Accept-Encoding", "gzip, deflate").addHeader("User-Agent", "Tapo CameraClient Android").addHeader("Connection", "Keep-Alive").addHeader("requestByApp", "true");
        a aVar = this.f91133b;
        if (aVar != null) {
            Map<String, String> mapB = aVar.b(this.f91134c);
            Map<String, String> mapA = this.f91133b.a(this.f91134c);
            StringBuilder sb2 = new StringBuilder();
            HttpUrl httpUrlUrl = request.url();
            char c11 = httpUrlUrl.querySize() > 0 ? '&' : '?';
            if (mapB != null) {
                for (Map.Entry<String, String> entry : mapB.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                        sb2.append(c11);
                        sb2.append(key);
                        sb2.append("=");
                        sb2.append(value);
                        c11 = '&';
                    }
                }
            }
            if (mapA != null) {
                for (Map.Entry<String, String> entry2 : mapA.entrySet()) {
                    String key2 = entry2.getKey();
                    String value2 = entry2.getValue();
                    if (!TextUtils.isEmpty(key2) && !TextUtils.isEmpty(value2)) {
                        sb2.append(c11);
                        sb2.append(key2);
                        sb2.append("=");
                        sb2.append(value2);
                        c11 = '&';
                    }
                }
            }
            builderAddHeader.url(httpUrlUrl + sb2.toString());
        }
        return chain.proceed(builderAddHeader.build());
    }
}
