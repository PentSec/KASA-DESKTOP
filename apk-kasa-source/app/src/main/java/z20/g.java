package z20;

import u20.a8;

/* JADX INFO: compiled from: RemoteTransportParams.java */
/* JADX INFO: loaded from: classes6.dex */
public class g extends a8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f93540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f93541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n7.a f93542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f93543d;

    public g(String str, String str2, n7.a aVar, String str3) {
        this.f93540a = str;
        this.f93541b = str2;
        this.f93542c = aVar;
        this.f93543d = str3;
    }

    public n7.a a() {
        return this.f93542c;
    }

    public String b() {
        return this.f93541b;
    }

    public String c() {
        return this.f93540a;
    }

    public String d() {
        return this.f93543d;
    }

    public void e(n7.a aVar) {
        this.f93542c = aVar;
    }

    public void f(String str) {
        this.f93543d = str;
    }
}
