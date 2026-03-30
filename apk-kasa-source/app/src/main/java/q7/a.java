package q7;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Map;
import okhttp3.logging.HttpLoggingInterceptor;
import r7.k;
import r7.r;

/* JADX INFO: compiled from: CloudContext.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f87019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f87020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f87021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f87022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f87023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f87024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f87025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f87026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f87027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f87028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f87029k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f87030l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f87031m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private HttpLoggingInterceptor.Logger f87032n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<String> f87033o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Map<String, List<Pair<String, String>>> f87034p;

    public a(@NonNull n7.a aVar) {
        n(aVar.b());
        o(aVar.d());
        t(aVar.k());
        w(aVar.o());
        z(aVar.t());
        u(aVar.m());
        p(aVar.e());
        v(aVar.n());
        B(aVar.v());
        A(aVar.u());
        m(aVar.a());
        y(aVar.s());
        aVar.j();
        s(null);
        r(aVar.i());
        q(aVar.f());
        x(aVar.q());
    }

    public void A(String str) {
        this.f87029k = str;
    }

    public void B(String str) {
        this.f87028j = str;
    }

    public void C(String str) {
        this.f87020b = str;
    }

    @Override // r7.r.a
    public String a() {
        return this.f87023e;
    }

    @Override // r7.r.a
    public String b() {
        return this.f87024f;
    }

    @Override // r7.r.a
    public String c() {
        return this.f87022d;
    }

    @Override // r7.r.a
    public String d() {
        return this.f87026h;
    }

    @Override // r7.r.a
    public String e() {
        return this.f87021c;
    }

    @Override // r7.r.a
    public String f() {
        return this.f87029k;
    }

    @Override // r7.r.a
    public k g() {
        return null;
    }

    @Override // r7.r.a
    public String getAccessKey() {
        return this.f87030l;
    }

    @Override // r7.r.a
    public String getLocale() {
        return this.f87025g;
    }

    @Override // r7.r.a
    public String getModel() {
        return this.f87027i;
    }

    @Override // r7.r.a
    public String getSecret() {
        return this.f87031m;
    }

    @Override // r7.r.a
    public String getToken() {
        return this.f87020b;
    }

    @Override // r7.r.a
    public HttpLoggingInterceptor.Logger h() {
        return this.f87032n;
    }

    @Override // r7.r.a
    public Map<String, List<Pair<String, String>>> i() {
        return this.f87034p;
    }

    @Override // r7.r.a
    public String j() {
        return this.f87019a;
    }

    @Override // r7.r.a
    public List<String> k() {
        return this.f87033o;
    }

    @Override // r7.r.a
    public String l() {
        return this.f87028j;
    }

    public void m(String str) {
        this.f87030l = str;
    }

    public void n(String str) {
        this.f87021c = str;
    }

    public void o(String str) {
        this.f87023e = str;
    }

    public void p(String str) {
        this.f87026h = str;
    }

    public void q(List<String> list) {
        this.f87033o = list;
    }

    public void r(HttpLoggingInterceptor.Logger logger) {
        this.f87032n = logger;
    }

    public void t(String str) {
        this.f87019a = str;
    }

    public void u(String str) {
        this.f87025g = str;
    }

    public void v(String str) {
        this.f87027i = str;
    }

    public void w(String str) {
        this.f87024f = str;
    }

    public void x(Map<String, List<Pair<String, String>>> map) {
        this.f87034p = map;
    }

    public void y(String str) {
        this.f87031m = str;
    }

    public void z(String str) {
        this.f87022d = str;
    }

    public void s(k kVar) {
    }
}
