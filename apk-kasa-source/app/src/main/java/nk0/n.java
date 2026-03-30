package nk0;

/* JADX INFO: compiled from: ReadableDurationConverter.java */
/* JADX INFO: loaded from: classes8.dex */
class n extends a implements g, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final n f83586a = new n();

    protected n() {
    }

    @Override // nk0.m
    public void d(org.joda.time.f fVar, Object obj, org.joda.time.a aVar) {
        int[] iArr = org.joda.time.c.c(aVar).get(fVar, ((org.joda.time.h) obj).getMillis());
        for (int i11 = 0; i11 < iArr.length; i11++) {
            fVar.setValue(i11, iArr[i11]);
        }
    }

    @Override // nk0.c
    public Class<?> e() {
        return org.joda.time.h.class;
    }

    @Override // nk0.g
    public long g(Object obj) {
        return ((org.joda.time.h) obj).getMillis();
    }
}
