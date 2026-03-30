package pd0;

import android.os.Build;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.iab.beans.Platform;
import com.tplink.nbu.exception.NbuCloudException;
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
import pd0.q;

/* JADX INFO: compiled from: NbuRequestInterceptor.java */
/* JADX INFO: loaded from: classes6.dex */
public class t implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f86491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q.a f86492b;

    /* JADX INFO: compiled from: NbuRequestInterceptor.java */
    public interface a {
        String a();

        String b();

        String c();

        String e();

        String f();

        String getAppType();

        String t();
    }

    t(a aVar, q.a aVar2) {
        this.f86491a = aVar;
        this.f86492b = aVar2;
    }

    private Response a(Request request, String str) {
        NbuCloudException nbuCloudException = new NbuCloudException(20000, "Cloud Data Partition Isolation Need Refresh");
        nbuCloudException.setServerUrl(new Pair<>(Boolean.TRUE, str));
        return new Response.Builder().code(400).message("Response.error()").request(request).body(ResponseBody.create(MediaType.parse(HttpHeaders.Values.APPLICATION_JSON), pb0.a.a().u(nbuCloudException))).protocol(Protocol.HTTP_1_1).build();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        if (request.header("Content-Type") == null) {
            builderNewBuilder.addHeader("Content-Type", "application/json;charset=UTF-8");
        }
        if (request.header("Platform") == null) {
            builderNewBuilder.addHeader("Platform", Platform.ANDROID);
        }
        if (request.header("X-App-Os") == null) {
            builderNewBuilder.addHeader("X-App-Os", AppPlatform.ANDROID);
        }
        if (request.header("App-Type") == null && this.f86491a.getAppType() != null) {
            builderNewBuilder.addHeader("App-Type", this.f86491a.getAppType());
        }
        if (request.header("X-App-Type") == null && this.f86491a.t() != null) {
            builderNewBuilder.addHeader("X-App-Type", this.f86491a.t());
        }
        if (request.header("x-app-name") == null && this.f86491a.getAppType() != null) {
            builderNewBuilder.addHeader("x-app-name", this.f86491a.getAppType());
        }
        if (request.header("AppVer") == null && this.f86491a.a() != null) {
            builderNewBuilder.addHeader("AppVer", this.f86491a.a());
        }
        if (request.header("X-App-Ver") == null && this.f86491a.a() != null) {
            builderNewBuilder.addHeader("X-App-Ver", this.f86491a.a());
        }
        if (request.header("x-app-version") == null && this.f86491a.a() != null) {
            builderNewBuilder.addHeader("x-app-version", this.f86491a.a());
        }
        if (request.header("OsVer") == null) {
            builderNewBuilder.addHeader("OsVer", Build.VERSION.RELEASE);
        }
        if (request.header("x-ospf") == null) {
            builderNewBuilder.addHeader("x-ospf", "Android " + Build.VERSION.RELEASE);
        }
        if (request.header("x-net-type") == null && this.f86491a.b() != null) {
            builderNewBuilder.addHeader("x-net-type", this.f86491a.b());
        }
        if (request.header("UUID") == null && this.f86491a.c() != null) {
            builderNewBuilder.addHeader("UUID", this.f86491a.c());
        }
        if (request.header("x-term-id") == null && this.f86491a.c() != null) {
            builderNewBuilder.addHeader("x-term-id", this.f86491a.c());
        }
        if (this.f86491a.e() != null && request.header("app-cid") == null) {
            builderNewBuilder.addHeader("app-cid", this.f86491a.e());
        }
        if (request.header("Locale") == null) {
            Locale locale = Locale.getDefault();
            builderNewBuilder.addHeader("Locale", locale.getLanguage() + "_" + locale.getCountry());
        }
        if (request.header("x-locale") == null) {
            Locale locale2 = Locale.getDefault();
            builderNewBuilder.addHeader("x-locale", locale2.getLanguage() + "_" + locale2.getCountry());
        }
        if (request.header("Accept-Language") == null) {
            Locale locale3 = Locale.getDefault();
            builderNewBuilder.addHeader("Accept-Language", locale3.getLanguage() + "_" + locale3.getCountry());
        }
        String strHeader = request.header("Authorization-Required");
        if (strHeader == null || !strHeader.equals("false")) {
            if (request.header("Authorization") == null) {
                String strHeader2 = request.header("Authorization-Format");
                String strF = strHeader2 == null ? this.f86491a.f() : String.format(strHeader2, this.f86491a.f());
                String strHeader3 = request.header("Authorization-Name");
                String str = strHeader3 != null ? strHeader3 : "Authorization";
                if (strF != null) {
                    builderNewBuilder.addHeader(str, strF);
                }
            }
        }
        builderNewBuilder.removeHeader("Authorization-Required");
        builderNewBuilder.removeHeader("Authorization-Name");
        builderNewBuilder.removeHeader("Authorization-Format");
        q.a aVar = this.f86492b;
        if (aVar != null && aVar.a() != null) {
            String strHost = request.url().host();
            Map<String, Pair<String, Long>> mapA = this.f86492b.a();
            if (mapA.containsKey(strHost)) {
                if (request.header("x-strict") == null) {
                    builderNewBuilder.addHeader("x-strict", "0");
                }
                Pair<String, Long> pair = mapA.get(strHost);
                if (pair == null) {
                    return a(request, strHost);
                }
                String str2 = (String) pair.first;
                Object obj = pair.second;
                long jLongValue = obj == null ? 0L : ((Long) obj).longValue();
                if (str2 == null || str2.isEmpty() || (jLongValue > 0 && System.currentTimeMillis() >= jLongValue)) {
                    return a(request, strHost);
                }
                builderNewBuilder.url(request.url().newBuilder().host(HttpUrl.get(str2).host()).build());
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
