package bb0;

/* JADX INFO: compiled from: Authorization.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f1163h = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1170g;

    public String a() {
        return this.f1165b;
    }

    public String b() {
        return this.f1168e;
    }

    public String c() {
        return String.format("%08x", Integer.valueOf(f1163h));
    }

    public String d() {
        return this.f1167d;
    }

    public String e() {
        return this.f1170g;
    }

    public String f() {
        return this.f1166c;
    }

    public String g() {
        return this.f1169f;
    }

    public String h() {
        return this.f1164a;
    }

    public void j(String algorithm) {
        this.f1165b = algorithm;
    }

    public void k(String CNonce) {
        this.f1168e = CNonce;
    }

    public void l(String qop) {
        this.f1167d = qop;
    }

    public void m(String response) {
        this.f1170g = response;
    }

    public void n(String uri) {
        this.f1166c = uri;
    }

    public void o(String userHash) {
        this.f1169f = userHash;
    }

    public void p(String userName) {
        this.f1164a = userName;
    }

    public static void i() {
    }
}
