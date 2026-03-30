package u1;

/* JADX INFO: compiled from: TransportImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class r<T> implements s1.e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f90386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s1.b f90388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s1.d<T, byte[]> f90389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f90390e;

    r(o oVar, String str, s1.b bVar, s1.d<T, byte[]> dVar, s sVar) {
        this.f90386a = oVar;
        this.f90387b = str;
        this.f90388c = bVar;
        this.f90389d = dVar;
        this.f90390e = sVar;
    }

    @Override // s1.e
    public void a(s1.c<T> cVar) {
        b(cVar, new s1.g() { // from class: u1.q
            @Override // s1.g
            public final void a(Exception exc) {
                r.d(exc);
            }
        });
    }

    @Override // s1.e
    public void b(s1.c<T> cVar, s1.g gVar) {
        this.f90390e.a(n.a().e(this.f90386a).c(cVar).f(this.f90387b).d(this.f90389d).b(this.f90388c).a(), gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Exception exc) {
    }
}
