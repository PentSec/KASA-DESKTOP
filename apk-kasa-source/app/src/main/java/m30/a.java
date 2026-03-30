package m30;

import androidx.annotation.NonNull;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: RequestInterceptor.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82497a;

    public a(String str) {
        this.f82497a = str;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().addHeader("Referer", this.f82497a).addHeader("Accept", HttpHeaders.Values.APPLICATION_JSON).addHeader("requestByApp", "true").build());
    }
}
