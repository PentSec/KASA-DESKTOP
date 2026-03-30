package zp;

import android.os.Build;
import androidx.annotation.NonNull;
import aq.r;
import com.tplink.iot.cloud.bean.common.IoTWebServiceIdParams;
import okhttp3.logging.HttpLoggingInterceptor;
import r7.k;

/* JADX INFO: compiled from: IoTCloudContext.java */
/* JADX INFO: loaded from: classes4.dex */
public class b implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f93980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f93981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f93982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f93983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f93984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f93985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n7.a f93986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HttpLoggingInterceptor.Logger f93987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final r f93988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final o10.b f93989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f93990l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f93991m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f93992n;

    public b(String str, IoTWebServiceIdParams ioTWebServiceIdParams, String str2, @NonNull n7.a aVar, o10.b bVar) {
        n(str2);
        this.f93986h = aVar;
        String strB = aVar.b();
        this.f93979a = strB;
        String strT = aVar.t();
        this.f93980b = strT;
        this.f93982d = String.format("app:%1$s:%2$s", strB, strT);
        this.f93983e = String.format("%1$s:v%2$s:%3$s:%4$s", strB, aVar.d(), aVar.p(), aVar.m());
        this.f93984f = null;
        this.f93985g = String.format("%1$s/%2$s(%3$s/;%4$s)", aVar.b(), aVar.d(), Build.MODEL, aVar.p());
        aVar.j();
        this.f93987i = aVar.i();
        this.f93989k = bVar;
        this.f93988j = new r(str, this, bVar);
    }

    @Override // aq.r.a
    public String a() {
        return this.f93986h.d();
    }

    @Override // aq.r.a
    public String b() {
        return this.f93986h.o();
    }

    public String c() {
        return this.f93983e;
    }

    public r d() {
        return this.f93988j;
    }

    @Override // aq.r.a
    public String e() {
        return this.f93982d;
    }

    @Override // aq.r.a
    public String f() {
        return this.f93981c;
    }

    @Override // aq.r.a
    public k g() {
        return null;
    }

    @Override // aq.r.a
    public String getAppType() {
        return this.f93979a;
    }

    @Override // aq.r.a
    public String getLocale() {
        return this.f93986h.m();
    }

    @Override // aq.r.a
    public String getUserAgent() {
        return this.f93985g;
    }

    @Override // aq.r.a
    public HttpLoggingInterceptor.Logger h() {
        return this.f93987i;
    }

    @Override // aq.r.a
    public String i() {
        return this.f93980b;
    }

    @Override // aq.r.a
    public String j() {
        return this.f93992n;
    }

    @Override // aq.r.a
    public boolean k() {
        return this.f93990l;
    }

    @Override // aq.r.a
    public String l() {
        return this.f93991m;
    }

    public void m(String str) {
        this.f93984f = str;
    }

    public void n(String str) {
        if (str != null) {
            this.f93981c = String.format("ut|%s", str);
        } else {
            this.f93981c = null;
        }
    }

    public void o(boolean z11) {
        this.f93990l = z11;
    }

    public void p(String str) {
        this.f93991m = str;
    }

    public void q(String str) {
        this.f93992n = str;
    }
}
