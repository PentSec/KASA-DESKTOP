package z80;

import androidx.annotation.NonNull;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: RequestInterceptor.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final String f93686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f93687b;

    public b(@NonNull String str, @NonNull a aVar, @NonNull String str2) {
        this.f93686a = str;
        this.f93687b = str2;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().addHeader("Referer", this.f93686a).addHeader("Accept", HttpHeaders.Values.APPLICATION_JSON).addHeader("Accept-Encoding", "gzip, deflate").addHeader("User-Agent", "Tapo Android RobotClient").addHeader("Connection", "Keep-Alive").addHeader("requestByApp", "true").build());
    }
}
