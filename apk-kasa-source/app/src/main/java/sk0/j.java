package sk0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f89172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected j f89173b;

    public j(int i11) {
        this(i11, null);
    }

    public abstract a a(String str, boolean z11);

    public abstract void b(c cVar);

    public abstract void c();

    public abstract a d(int i11, u uVar, String str, boolean z11);

    public j(int i11, j jVar) {
        if (i11 != 262144 && i11 != 327680) {
            throw new IllegalArgumentException();
        }
        this.f89172a = i11;
        this.f89173b = jVar;
    }
}
