package com.tplink.libtapoiotnetwork.transport.klap;

import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import retrofit2.w;

/* JADX INFO: compiled from: KLAPRetrofitFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtapoiotnetwork/transport/klap/m;", "Lj30/d;", "", "url", "Ll30/c;", "cookieStore", "", "isAsync", "Lretrofit2/w;", "b", "Lo30/a;", "c", "Lo30/a;", "getCookieStore", "()Lo30/a;", "Ljava/io/InputStream;", "certFileStream", "<init>", "(Ljava/io/InputStream;Lo30/a;)V", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class m extends j30.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o30.a cookieStore;

    public m(InputStream inputStream, o30.a aVar) {
        super(inputStream);
        this.cookieStore = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(String str, SSLSession sSLSession) {
        return true;
    }

    @Override // j30.d
    public w b(String url, l30.c cookieStore, boolean isAsync) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.hostnameVerifier(new HostnameVerifier() { // from class: com.tplink.libtapoiotnetwork.transport.klap.l
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return m.f(str, sSLSession);
            }
        });
        builder.cookieJar(new l30.a(this.cookieStore));
        builder.addInterceptor(new m30.a(url));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.readTimeout(30L, timeUnit);
        builder.writeTimeout(30L, timeUnit);
        builder.connectTimeout(30L, timeUnit);
        builder.sslSocketFactory(this.f79841b, this.f79840a);
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequestsPerHost(4);
        builder.dispatcher(dispatcher);
        OkHttpClient okHttpClientBuild = builder.build();
        w.b bVar = new w.b();
        if (url == null) {
            url = "";
        }
        return bVar.c(url).g(okHttpClientBuild).b(bl0.k.f()).a(isAsync ? zk0.g.e() : zk0.g.d()).e();
    }
}
