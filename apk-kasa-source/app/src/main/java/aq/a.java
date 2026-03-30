package aq;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import aq.r;
import com.tplink.iot.cloud.exception.IoTCloudException;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: HeadersParamsInterceptor.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r.a f814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o10.b f815b;

    public a(r.a aVar, o10.b bVar) {
        this.f814a = aVar;
        this.f815b = bVar;
    }

    private void a(Request request, String str, Request.Builder builder, String str2) {
        if (str2 == null || request.header(str) != null) {
            return;
        }
        builder.addHeader(str, str2);
    }

    private Response b(Request request, String str) {
        IoTCloudException ioTCloudException = new IoTCloudException(20000, "Cloud Data Partition Isolation Need Refresh");
        ioTCloudException.setServerUrl(str);
        return new Response.Builder().code(400).message("Response.error()").request(request).body(ResponseBody.create(MediaType.parse(HttpHeaders.Values.APPLICATION_JSON), pb0.a.a().u(ioTCloudException))).protocol(Protocol.HTTP_1_1).build();
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        String strHeader = request.header("Authorization-Required");
        if ((strHeader == null || !strHeader.equals("false")) && this.f814a.f() != null && request.header("Authorization") == null) {
            builderNewBuilder.addHeader("Authorization", this.f814a.f());
        }
        a(request, "app-cid", builderNewBuilder, this.f814a.e());
        a(request, "x-app-name", builderNewBuilder, this.f814a.getAppType());
        a(request, "x-app-version", builderNewBuilder, this.f814a.a());
        a(request, "x-term-id", builderNewBuilder, this.f814a.i());
        a(request, "x-ospf", builderNewBuilder, "Android " + Build.VERSION.RELEASE);
        a(request, "x-net-type", builderNewBuilder, this.f814a.b());
        a(request, "x-strict", builderNewBuilder, "0");
        if (this.f814a.k()) {
            a(request, "x-kasa-canary-user", builderNewBuilder, "true");
        } else {
            a(request, "x-kasa-canary-user", builderNewBuilder, "false");
        }
        if (!TextUtils.isEmpty(this.f814a.l())) {
            a(request, "x-kasa-last-app-event", builderNewBuilder, this.f814a.l());
        }
        if (!TextUtils.isEmpty(this.f814a.j())) {
            a(request, "x-kasa-last-cloud-event", builderNewBuilder, this.f814a.j());
        }
        String locale = this.f814a.getLocale();
        if (locale == null) {
            locale = Locale.getDefault().toString();
        }
        a(request, "x-locale", builderNewBuilder, locale);
        a(request, "User-Agent", builderNewBuilder, this.f814a.getUserAgent());
        if (request.body() != null && request.header("Content-Type") == null) {
            builderNewBuilder.addHeader("Content-Type", "application/json;charset=UTF-8");
        }
        o10.b bVar = this.f815b;
        if (bVar != null && bVar.a() != null) {
            String strHost = request.url().host();
            Map<String, Pair<String, Long>> mapA = this.f815b.a();
            if (mapA.containsKey(strHost)) {
                Pair<String, Long> pair = mapA.get(strHost);
                if (pair == null) {
                    return b(request, strHost);
                }
                String str = (String) pair.first;
                Object obj = pair.second;
                long jLongValue = obj == null ? 0L : ((Long) obj).longValue();
                if (str == null || str.isEmpty() || System.currentTimeMillis() >= jLongValue) {
                    return b(request, strHost);
                }
                builderNewBuilder.url(request.url().newBuilder().host(HttpUrl.get(str).host()).build());
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
