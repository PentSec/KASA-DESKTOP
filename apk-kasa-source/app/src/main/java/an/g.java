package an;

/* JADX INFO: compiled from: AppPermissionToken.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f656a;

    /* JADX INFO: compiled from: AppPermissionToken.java */
    interface a {
        void a();

        void b();
    }

    g(a aVar) {
        this.f656a = aVar;
    }

    public void a() {
        a aVar = this.f656a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void b() {
        a aVar = this.f656a;
        if (aVar != null) {
            aVar.b();
        }
    }
}
