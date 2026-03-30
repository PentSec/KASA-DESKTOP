package wj0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f92185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gk0.a f92187e;

    public c(int i11, int i12, gk0.a aVar, String str) {
        super(false, str);
        this.f92185c = i11;
        this.f92186d = i12;
        this.f92187e = new gk0.a(aVar);
    }

    public gk0.a c() {
        return this.f92187e;
    }

    public int d() {
        return this.f92187e.b();
    }

    public int e() {
        return this.f92185c;
    }

    public int f() {
        return this.f92186d;
    }
}
