package ve0;

/* JADX INFO: compiled from: AsyncPoster.java */
/* JADX INFO: loaded from: classes7.dex */
class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f91400a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f91401b;

    a(c cVar) {
        this.f91401b = cVar;
    }

    public void a(l lVar, Object obj) {
        this.f91400a.a(g.a(lVar, obj));
        this.f91401b.c().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVarB = this.f91400a.b();
        if (gVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f91401b.e(gVarB);
    }
}
