package v30;

/* JADX INFO: compiled from: TACommitBus.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f91143b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f91144a;

    public static a a() {
        if (f91143b == null) {
            synchronized (a.class) {
                if (f91143b == null) {
                    f91143b = new a();
                }
            }
        }
        return f91143b;
    }

    public void b(String str) {
        k kVar = this.f91144a;
        if (kVar != null) {
            kVar.j(str);
        }
    }

    public void c(k kVar) {
        if (kVar != null) {
            this.f91144a = kVar;
        }
    }

    public void d() {
        if (this.f91144a != null) {
            this.f91144a = null;
        }
    }
}
