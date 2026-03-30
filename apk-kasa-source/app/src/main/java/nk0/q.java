package nk0;

import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: ReadablePartialConverter.java */
/* JADX INFO: loaded from: classes8.dex */
class q extends a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final q f83589a = new q();

    protected q() {
    }

    @Override // nk0.a, nk0.h, nk0.l
    public org.joda.time.a a(Object obj, org.joda.time.a aVar) {
        return aVar == null ? org.joda.time.c.c(((org.joda.time.k) obj).getChronology()) : aVar;
    }

    @Override // nk0.a, nk0.h, nk0.l
    public org.joda.time.a b(Object obj, DateTimeZone dateTimeZone) {
        return a(obj, null).withZone(dateTimeZone);
    }

    @Override // nk0.c
    public Class<?> e() {
        return org.joda.time.k.class;
    }

    @Override // nk0.a, nk0.l
    public int[] i(org.joda.time.k kVar, Object obj, org.joda.time.a aVar) {
        org.joda.time.k kVar2 = (org.joda.time.k) obj;
        int size = kVar.size();
        int[] iArr = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr[i11] = kVar2.get(kVar.getFieldType(i11));
        }
        aVar.validate(kVar, iArr);
        return iArr;
    }
}
