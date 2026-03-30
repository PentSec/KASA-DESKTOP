package nk0;

/* JADX INFO: compiled from: ReadableIntervalConverter.java */
/* JADX INFO: loaded from: classes8.dex */
class p extends a implements i, g, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final p f83588a = new p();

    protected p() {
    }

    @Override // nk0.a, nk0.i
    public boolean c(Object obj, org.joda.time.a aVar) {
        return true;
    }

    @Override // nk0.m
    public void d(org.joda.time.f fVar, Object obj, org.joda.time.a aVar) {
        org.joda.time.j jVar = (org.joda.time.j) obj;
        if (aVar == null) {
            aVar = org.joda.time.c.j(jVar);
        }
        int[] iArr = aVar.get(fVar, jVar.getStartMillis(), jVar.getEndMillis());
        for (int i11 = 0; i11 < iArr.length; i11++) {
            fVar.setValue(i11, iArr[i11]);
        }
    }

    @Override // nk0.c
    public Class<?> e() {
        return org.joda.time.j.class;
    }

    @Override // nk0.g
    public long g(Object obj) {
        return ((org.joda.time.j) obj).toDurationMillis();
    }

    @Override // nk0.i
    public void j(org.joda.time.e eVar, Object obj, org.joda.time.a aVar) {
        org.joda.time.j jVar = (org.joda.time.j) obj;
        eVar.setInterval(jVar);
        if (aVar != null) {
            eVar.setChronology(aVar);
        } else {
            eVar.setChronology(jVar.getChronology());
        }
    }
}
