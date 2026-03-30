package nk0;

import org.joda.time.PeriodType;

/* JADX INFO: compiled from: ReadablePeriodConverter.java */
/* JADX INFO: loaded from: classes8.dex */
class r extends a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final r f83590a = new r();

    protected r() {
    }

    @Override // nk0.m
    public void d(org.joda.time.f fVar, Object obj, org.joda.time.a aVar) {
        fVar.setPeriod((org.joda.time.l) obj);
    }

    @Override // nk0.c
    public Class<?> e() {
        return org.joda.time.l.class;
    }

    @Override // nk0.a, nk0.m
    public PeriodType h(Object obj) {
        return ((org.joda.time.l) obj).getPeriodType();
    }
}
