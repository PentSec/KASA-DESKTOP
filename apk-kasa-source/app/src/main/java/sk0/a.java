package sk0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f89103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected a f89104b;

    public a(int i11) {
        this(i11, null);
    }

    public abstract void a(String str, Object obj);

    public abstract a b(String str, String str2);

    public abstract a c(String str);

    public abstract void d();

    public abstract void e(String str, String str2, String str3);

    public a(int i11, a aVar) {
        if (i11 != 262144 && i11 != 327680) {
            throw new IllegalArgumentException();
        }
        this.f89103a = i11;
        this.f89104b = aVar;
    }
}
