package pd0;

import android.util.Pair;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import o7.a;
import okhttp3.CertificatePinner;
import okhttp3.OkHttpClient;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.logging.HttpLoggingInterceptor;
import pd0.t;
import retrofit2.w;

/* JADX INFO: compiled from: NbuCloudClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class q extends o7.b implements t.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n7.b f86485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f86486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f86487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f86488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f86489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<Pair<String, String>> f86490i;

    /* JADX INFO: compiled from: NbuCloudClient.java */
    public interface a {
        Map<String, Pair<String, Long>> a();

        ze0.q<Boolean> b(boolean z11, String str);
    }

    public q(n7.b bVar, a aVar) {
        super("https://api.i.tplinknbu.com");
        this.f86485d = bVar;
        Map<String, Object> mapG = bVar.j().g();
        this.f86487f = (String) mapG.get("nbu_access_key");
        this.f86488g = (String) mapG.get("nbu_secret");
        this.f86486e = String.format("app:%1$s:%2$s:%3$s", (String) mapG.get("nbu_app_cid_app_type"), bVar.j().d(), bVar.j().t());
        this.f86489h = aVar;
        if (bVar.j().q() != null) {
            this.f86490i = bVar.j().q().get("nbu_cloud_pin_type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean A1(String str, SSLSession sSLSession) {
        if ((str.equals(sSLSession.getPeerHost()) && str.endsWith("tplinknbu.com")) || HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession)) {
            return true;
        }
        return OkHostnameVerifier.INSTANCE.verify(str, sSLSession);
    }

    @Override // pd0.t.a
    public String a() {
        return this.f86485d.j().d();
    }

    @Override // pd0.t.a
    public String b() {
        return this.f86485d.j().o();
    }

    @Override // pd0.t.a
    public String c() {
        return this.f86485d.j().t();
    }

    @Override // o7.b, o7.c.a
    public w create() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderWriteTimeout = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit);
        a.b bVarA = u.a();
        if (bVarA != null) {
            builderWriteTimeout.sslSocketFactory(bVarA.c(), bVarA.d());
        }
        builderWriteTimeout.hostnameVerifier(new HostnameVerifier() { // from class: pd0.p
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return q.A1(str, sSLSession);
            }
        });
        builderWriteTimeout.addInterceptor(new t(this, this.f86489h));
        if (y1() != null && z1() != null) {
            builderWriteTimeout.addInterceptor(new v(y1(), z1()));
        }
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder();
        builder2.add("*.i.tplinknbu.com", "sha256/czChulbLa+RN7mJdSNLup0uD+Kjvx5zUk3kqYpJ9AIU=", "sha256/FWN0bUK+G5UtW1TnZEs2o7RvMbuwcVO5Dv69SGU/xwQ=", "sha256/esp3Rf3jZTN/NshwLAi/Yv76ZLtGJYHByPCPpCDc2Kg=");
        List<Pair<String, String>> list = this.f86490i;
        if (list != null && list.size() > 0) {
            for (Pair<String, String> pair : this.f86490i) {
                builder2.add((String) pair.first, (String) pair.second);
            }
        }
        builderWriteTimeout.certificatePinner(builder2.build());
        builderWriteTimeout.addNetworkInterceptor(new r());
        HttpLoggingInterceptor httpLoggingInterceptorL = n7.a.l();
        if (httpLoggingInterceptorL != null) {
            builderWriteTimeout.addNetworkInterceptor(httpLoggingInterceptorL);
        }
        return new w.b().c("https://api.i.tplinknbu.com").g(builderWriteTimeout.build()).b(al0.a.f()).a(new k(this.f86489h)).e();
    }

    @Override // pd0.t.a
    public String e() {
        return this.f86486e;
    }

    @Override // pd0.t.a
    public String f() {
        return this.f86485d.e().getToken();
    }

    @Override // pd0.t.a
    public String getAppType() {
        return this.f86485d.j().b();
    }

    @Override // pd0.t.a
    public String t() {
        return String.valueOf(this.f86485d.j().g().get("nbu_alexa_app_type_x"));
    }

    public String y1() {
        return this.f86487f;
    }

    public String z1() {
        return this.f86488g;
    }
}
