package nk0;

/* JADX INFO: compiled from: ConverterManager.java */
/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static d f83573f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f83574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f83575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f83576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f83577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f83578e;

    protected d() {
        o oVar = o.f83587a;
        s sVar = s.f83591a;
        b bVar = b.f83572a;
        f fVar = f.f83583a;
        j jVar = j.f83584a;
        k kVar = k.f83585a;
        this.f83574a = new e(new c[]{oVar, sVar, bVar, fVar, jVar, kVar});
        this.f83575b = new e(new c[]{q.f83589a, oVar, sVar, bVar, fVar, jVar, kVar});
        n nVar = n.f83586a;
        p pVar = p.f83588a;
        this.f83576c = new e(new c[]{nVar, pVar, sVar, jVar, kVar});
        this.f83577d = new e(new c[]{nVar, r.f83590a, pVar, sVar, kVar});
        this.f83578e = new e(new c[]{pVar, sVar, kVar});
    }

    public static d b() {
        if (f83573f == null) {
            f83573f = new d();
        }
        return f83573f;
    }

    public g a(Object obj) {
        g gVar = (g) this.f83576c.b(obj == null ? null : obj.getClass());
        if (gVar != null) {
            return gVar;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("No duration converter found for type: ");
        sb2.append(obj == null ? "null" : obj.getClass().getName());
        throw new IllegalArgumentException(sb2.toString());
    }

    public h c(Object obj) {
        h hVar = (h) this.f83574a.b(obj == null ? null : obj.getClass());
        if (hVar != null) {
            return hVar;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("No instant converter found for type: ");
        sb2.append(obj == null ? "null" : obj.getClass().getName());
        throw new IllegalArgumentException(sb2.toString());
    }

    public i d(Object obj) {
        i iVar = (i) this.f83578e.b(obj == null ? null : obj.getClass());
        if (iVar != null) {
            return iVar;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("No interval converter found for type: ");
        sb2.append(obj == null ? "null" : obj.getClass().getName());
        throw new IllegalArgumentException(sb2.toString());
    }

    public l e(Object obj) {
        l lVar = (l) this.f83575b.b(obj == null ? null : obj.getClass());
        if (lVar != null) {
            return lVar;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("No partial converter found for type: ");
        sb2.append(obj == null ? "null" : obj.getClass().getName());
        throw new IllegalArgumentException(sb2.toString());
    }

    public m f(Object obj) {
        m mVar = (m) this.f83577d.b(obj == null ? null : obj.getClass());
        if (mVar != null) {
            return mVar;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("No period converter found for type: ");
        sb2.append(obj == null ? "null" : obj.getClass().getName());
        throw new IllegalArgumentException(sb2.toString());
    }

    public String toString() {
        return "ConverterManager[" + this.f83574a.d() + " instant," + this.f83575b.d() + " partial," + this.f83576c.d() + " duration," + this.f83577d.d() + " period," + this.f83578e.d() + " interval]";
    }
}
