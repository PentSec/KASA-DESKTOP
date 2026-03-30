package nk0;

/* JADX INFO: compiled from: LongConverter.java */
/* JADX INFO: loaded from: classes8.dex */
class j extends a implements h, l, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j f83584a = new j();

    protected j() {
    }

    @Override // nk0.c
    public Class<?> e() {
        return Long.class;
    }

    @Override // nk0.g
    public long g(Object obj) {
        return ((Long) obj).longValue();
    }

    @Override // nk0.a, nk0.h
    public long k(Object obj, org.joda.time.a aVar) {
        return ((Long) obj).longValue();
    }
}
