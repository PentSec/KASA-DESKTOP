package nk0;

import org.joda.time.DateTimeZone;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: ReadableInstantConverter.java */
/* JADX INFO: loaded from: classes8.dex */
class o extends a implements h, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final o f83587a = new o();

    protected o() {
    }

    @Override // nk0.a, nk0.h, nk0.l
    public org.joda.time.a a(Object obj, org.joda.time.a aVar) {
        return aVar == null ? org.joda.time.c.c(((org.joda.time.i) obj).getChronology()) : aVar;
    }

    @Override // nk0.a, nk0.h, nk0.l
    public org.joda.time.a b(Object obj, DateTimeZone dateTimeZone) {
        org.joda.time.a chronology = ((org.joda.time.i) obj).getChronology();
        if (chronology == null) {
            return ISOChronology.getInstance(dateTimeZone);
        }
        if (chronology.getZone() == dateTimeZone) {
            return chronology;
        }
        org.joda.time.a aVarWithZone = chronology.withZone(dateTimeZone);
        return aVarWithZone == null ? ISOChronology.getInstance(dateTimeZone) : aVarWithZone;
    }

    @Override // nk0.c
    public Class<?> e() {
        return org.joda.time.i.class;
    }

    @Override // nk0.a, nk0.h
    public long k(Object obj, org.joda.time.a aVar) {
        return ((org.joda.time.i) obj).getMillis();
    }
}
