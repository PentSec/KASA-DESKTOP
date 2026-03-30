package i00;

/* JADX INFO: compiled from: GroupRemoveHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f77672b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f77673a;

    public static b a() {
        if (f77672b == null) {
            synchronized (b.class) {
                if (f77672b == null) {
                    f77672b = new b();
                }
            }
        }
        return f77672b;
    }

    public void b(String str) {
        a aVar = this.f77673a;
        if (aVar != null) {
            aVar.D4(str);
        }
    }

    public void c(String str) {
        a aVar = this.f77673a;
        if (aVar != null) {
            aVar.F0(str);
        }
    }

    public void d(a aVar) {
        this.f77673a = aVar;
    }

    public void e() {
        this.f77673a = null;
    }
}
