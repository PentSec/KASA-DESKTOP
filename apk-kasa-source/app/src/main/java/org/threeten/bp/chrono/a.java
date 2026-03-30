package org.threeten.bp.chrono;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Comparator;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.g;
import org.threeten.bp.temporal.h;
import org.threeten.bp.temporal.i;

/* JADX INFO: compiled from: ChronoLocalDate.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends vk0.b implements org.threeten.bp.temporal.c, Comparable<a> {
    private static final Comparator<a> DATE_COMPARATOR = new C0664a();

    /* JADX INFO: renamed from: org.threeten.bp.chrono.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChronoLocalDate.java */
    static class C0664a implements Comparator<a> {
        C0664a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return vk0.d.b(aVar.toEpochDay(), aVar2.toEpochDay());
        }
    }

    public static a from(org.threeten.bp.temporal.b bVar) {
        vk0.d.h(bVar, "temporal");
        if (bVar instanceof a) {
            return (a) bVar;
        }
        e eVar = (e) bVar.query(g.a());
        if (eVar != null) {
            return eVar.date(bVar);
        }
        throw new DateTimeException("No Chronology found to create ChronoLocalDate: " + bVar.getClass());
    }

    public static Comparator<a> timeLineOrder() {
        return DATE_COMPARATOR;
    }

    public org.threeten.bp.temporal.a adjustInto(org.threeten.bp.temporal.a aVar) {
        return aVar.with(ChronoField.EPOCH_DAY, toEpochDay());
    }

    public b<?> atTime(LocalTime localTime) {
        return ChronoLocalDateTimeImpl.of(this, localTime);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && compareTo((a) obj) == 0;
    }

    public String format(org.threeten.bp.format.b bVar) {
        vk0.d.h(bVar, "formatter");
        return bVar.b(this);
    }

    public abstract e getChronology();

    public f getEra() {
        return getChronology().eraOf(get(ChronoField.ERA));
    }

    public int hashCode() {
        long epochDay = toEpochDay();
        return ((int) (epochDay ^ (epochDay >>> 32))) ^ getChronology().hashCode();
    }

    public boolean isAfter(a aVar) {
        return toEpochDay() > aVar.toEpochDay();
    }

    public boolean isBefore(a aVar) {
        return toEpochDay() < aVar.toEpochDay();
    }

    public boolean isEqual(a aVar) {
        return toEpochDay() == aVar.toEpochDay();
    }

    public boolean isLeapYear() {
        return getChronology().isLeapYear(getLong(ChronoField.YEAR));
    }

    @Override // org.threeten.bp.temporal.b
    public boolean isSupported(org.threeten.bp.temporal.f fVar) {
        return fVar instanceof ChronoField ? fVar.isDateBased() : fVar != null && fVar.isSupportedBy(this);
    }

    public abstract int lengthOfMonth();

    public int lengthOfYear() {
        return isLeapYear() ? 366 : 365;
    }

    @Override // org.threeten.bp.temporal.a
    public abstract a plus(long j11, i iVar);

    @Override // vk0.c, org.threeten.bp.temporal.b
    public <R> R query(h<R> hVar) {
        if (hVar == g.a()) {
            return (R) getChronology();
        }
        if (hVar == g.e()) {
            return (R) ChronoUnit.DAYS;
        }
        if (hVar == g.b()) {
            return (R) LocalDate.ofEpochDay(toEpochDay());
        }
        if (hVar == g.c() || hVar == g.f() || hVar == g.g() || hVar == g.d()) {
            return null;
        }
        return (R) super.query(hVar);
    }

    public long toEpochDay() {
        return getLong(ChronoField.EPOCH_DAY);
    }

    public String toString() {
        long j11 = getLong(ChronoField.YEAR_OF_ERA);
        long j12 = getLong(ChronoField.MONTH_OF_YEAR);
        long j13 = getLong(ChronoField.DAY_OF_MONTH);
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append(getChronology().toString());
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(getEra());
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(j11);
        sb2.append(j12 < 10 ? "-0" : "-");
        sb2.append(j12);
        sb2.append(j13 >= 10 ? "-" : "-0");
        sb2.append(j13);
        return sb2.toString();
    }

    public abstract c until(a aVar);

    @Override // org.threeten.bp.temporal.a
    public abstract a with(org.threeten.bp.temporal.f fVar, long j11);

    @Override // java.lang.Comparable
    public int compareTo(a aVar) {
        int iB = vk0.d.b(toEpochDay(), aVar.toEpochDay());
        return iB == 0 ? getChronology().compareTo(aVar.getChronology()) : iB;
    }

    @Override // vk0.b
    public a minus(org.threeten.bp.temporal.e eVar) {
        return getChronology().ensureChronoLocalDate(super.minus(eVar));
    }

    @Override // vk0.b
    public a plus(org.threeten.bp.temporal.e eVar) {
        return getChronology().ensureChronoLocalDate(super.plus(eVar));
    }

    @Override // vk0.b, org.threeten.bp.temporal.a
    public a with(org.threeten.bp.temporal.c cVar) {
        return getChronology().ensureChronoLocalDate(super.with(cVar));
    }

    public boolean isSupported(i iVar) {
        if (iVar instanceof ChronoUnit) {
            return iVar.isDateBased();
        }
        return iVar != null && iVar.isSupportedBy(this);
    }

    @Override // vk0.b, org.threeten.bp.temporal.a
    public a minus(long j11, i iVar) {
        return getChronology().ensureChronoLocalDate(super.minus(j11, iVar));
    }
}
