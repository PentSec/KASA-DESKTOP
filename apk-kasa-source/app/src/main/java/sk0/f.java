package sk0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f89123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected f f89124b;

    public f(int i11) {
        this(i11, null);
    }

    public abstract void a(int i11, int i12, String str, String str2, String str3, String[] strArr);

    public abstract a b(String str, boolean z11);

    public abstract void c(c cVar);

    public abstract void d();

    public abstract j e(int i11, String str, String str2, String str3, Object obj);

    public abstract void f(String str, String str2, String str3, int i11);

    public abstract q g(int i11, String str, String str2, String str3, String[] strArr);

    public abstract void h(String str, String str2, String str3);

    public abstract void i(String str, String str2);

    public abstract a j(int i11, u uVar, String str, boolean z11);

    public f(int i11, f fVar) {
        if (i11 != 262144 && i11 != 327680) {
            throw new IllegalArgumentException();
        }
        this.f89123a = i11;
        this.f89124b = fVar;
    }
}
