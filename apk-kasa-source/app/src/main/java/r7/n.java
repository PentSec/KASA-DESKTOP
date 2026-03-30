package r7;

import android.os.Build;
import androidx.annotation.NonNull;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.io.IOException;
import java.util.Locale;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import r7.r;

/* JADX INFO: compiled from: QueryParamsInterceptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class n implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r.a f87755a;

    public n(r.a aVar) {
        this.f87755a = aVar;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        HttpUrl httpUrlUrl = request.url();
        String strHeader = request.header("query-params-required");
        HttpUrl.Builder builder = null;
        if (strHeader == null || !strHeader.equals("false")) {
            String strHeader2 = request.header("token-required");
            String token = (strHeader2 == null || !strHeader2.equals("false")) ? this.f87755a.getToken() : null;
            HttpUrl.Builder builderAddQueryParameter = httpUrlUrl.newBuilder().addQueryParameter("appName", this.f87755a.e()).addQueryParameter("appVer", this.f87755a.a()).addQueryParameter("netType", this.f87755a.b()).addQueryParameter("termID", this.f87755a.c()).addQueryParameter("ospf", "Android " + Build.VERSION.RELEASE).addQueryParameter("brand", this.f87755a.d() == null ? "TPLINK" : this.f87755a.d());
            String locale = this.f87755a.getLocale();
            if (locale == null) {
                locale = Locale.getDefault().toString();
            }
            builderAddQueryParameter.addQueryParameter(AuthenticationConstants.FACET_LOCALE, locale);
            if (this.f87755a.getModel() != null) {
                builderAddQueryParameter.addQueryParameter("model", this.f87755a.getModel());
            }
            if (this.f87755a.l() != null) {
                builderAddQueryParameter.addQueryParameter("termName", this.f87755a.l());
            }
            if (this.f87755a.f() != null) {
                builderAddQueryParameter.addQueryParameter("termMeta", this.f87755a.f());
            }
            if (token != null) {
                builderAddQueryParameter.addQueryParameter("token", token);
            }
            builder = builderAddQueryParameter;
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        if (builder != null) {
            builderNewBuilder.url(builder.build());
        }
        builderNewBuilder.removeHeader("token-required");
        builderNewBuilder.removeHeader("query-params-required");
        if (request.header("Content-Type") == null) {
            builderNewBuilder.addHeader("Content-Type", "application/json;charset=UTF-8");
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
