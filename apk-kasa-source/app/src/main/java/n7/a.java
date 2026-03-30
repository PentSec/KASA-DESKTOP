package n7;

import android.util.Pair;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.logging.HttpLoggingInterceptor;
import r7.k;
import r7.m;

/* JADX INFO: compiled from: CloudEnvironmentParams.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static volatile HttpLoggingInterceptor f83190t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile m f83191u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f83192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f83193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f83194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f83195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f83196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f83197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f83198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f83199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f83200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f83201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f83202k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f83203l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f83204m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f83205n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HttpLoggingInterceptor.Logger f83206o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<String> f83207p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map<String, Object> f83208q = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map<String, Pair<String, Long>> f83209r = new HashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map<String, List<Pair<String, String>>> f83210s;

    public static void I(boolean z11, HttpLoggingInterceptor.Logger logger) {
        if (!z11) {
            f83191u = null;
        } else if (logger == null) {
            f83191u = new m();
        } else {
            f83191u = new m(logger);
        }
    }

    public static HttpLoggingInterceptor l() {
        return f83190t;
    }

    public static m r() {
        return f83191u;
    }

    public void A(String str, Object obj) {
        this.f83208q.put(str, obj);
    }

    public void B(String str, Pair<String, Long> pair) {
        this.f83209r.put(str, pair);
    }

    public void C(String str) {
        this.f83192a = str;
    }

    public void D(String str) {
        this.f83198g = str;
    }

    public void E(String str) {
        this.f83200i = str;
    }

    public void F(String str) {
        this.f83197f = str;
    }

    public void G(String str) {
        this.f83195d = str;
    }

    public void H(Map<String, List<Pair<String, String>>> map) {
        this.f83210s = map;
    }

    public void J(String str) {
        this.f83204m = str;
    }

    public void K(String str) {
        this.f83194c = str;
    }

    public void L(String str) {
        this.f83202k = str;
    }

    public void M(String str) {
        this.f83201j = str;
    }

    public String a() {
        return this.f83203l;
    }

    public String b() {
        return this.f83193b;
    }

    public String c() {
        return this.f83205n;
    }

    public String d() {
        return this.f83196e;
    }

    public String e() {
        return this.f83199h;
    }

    public List<String> f() {
        return this.f83207p;
    }

    public Map<String, Object> g() {
        return this.f83208q;
    }

    public Map<String, Pair<String, Long>> h() {
        return this.f83209r;
    }

    public HttpLoggingInterceptor.Logger i() {
        return this.f83206o;
    }

    public k j() {
        return null;
    }

    public String k() {
        return this.f83192a;
    }

    public String m() {
        return this.f83198g;
    }

    public String n() {
        return this.f83200i;
    }

    public String o() {
        return this.f83197f;
    }

    public String p() {
        return this.f83195d;
    }

    public Map<String, List<Pair<String, String>>> q() {
        return this.f83210s;
    }

    public String s() {
        return this.f83204m;
    }

    public String t() {
        return this.f83194c;
    }

    public String u() {
        return this.f83202k;
    }

    public String v() {
        return this.f83201j;
    }

    public void w(String str) {
        this.f83203l = str;
    }

    public void x(String str) {
        this.f83193b = str;
    }

    public void y(String str) {
        this.f83205n = str;
    }

    public void z(String str) {
        this.f83196e = str;
    }
}
