package nk0;

/* JADX INFO: compiled from: NullConverter.java */
/* JADX INFO: loaded from: classes8.dex */
class k extends a implements h, l, g, m, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final k f83585a = new k();

    protected k() {
    }

    @Override // nk0.m
    public void d(org.joda.time.f fVar, Object obj, org.joda.time.a aVar) {
        fVar.setPeriod(null);
    }

    @Override // nk0.c
    public Class<?> e() {
        return null;
    }

    @Override // nk0.g
    public long g(Object obj) {
        return 0L;
    }

    @Override // nk0.i
    public void j(org.joda.time.e eVar, Object obj, org.joda.time.a aVar) {
        eVar.setChronology(aVar);
        long jB = org.joda.time.c.b();
        eVar.setInterval(jB, jB);
    }
}
