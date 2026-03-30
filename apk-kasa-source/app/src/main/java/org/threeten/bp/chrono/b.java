package org.threeten.bp.chrono;

import java.util.Comparator;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Instant;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.chrono.a;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.g;
import org.threeten.bp.temporal.h;
import org.threeten.bp.temporal.i;

/* JADX INFO: compiled from: ChronoLocalDateTime.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b<D extends org.threeten.bp.chrono.a> extends vk0.b implements org.threeten.bp.temporal.c, Comparable<b<?>> {
    private static final Comparator<b<?>> DATE_TIME_COMPARATOR = new a();

    /* JADX INFO: compiled from: ChronoLocalDateTime.java */
    static class a implements Comparator<b<?>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b<?> bVar, b<?> bVar2) {
            int iB = vk0.d.b(bVar.toLocalDate().toEpochDay(), bVar2.toLocalDate().toEpochDay());
            return iB == 0 ? vk0.d.b(bVar.toLocalTime().toNanoOfDay(), bVar2.toLocalTime().toNanoOfDay()) : iB;
        }
    }

    public static b<?> from(org.threeten.bp.temporal.b bVar) {
        vk0.d.h(bVar, "temporal");
        if (bVar instanceof b) {
            return (b) bVar;
        }
        e eVar = (e) bVar.query(g.a());
        if (eVar != null) {
            return eVar.localDateTime(bVar);
        }
        throw new DateTimeException("No Chronology found to create ChronoLocalDateTime: " + bVar.getClass());
    }

    public static Comparator<b<?>> timeLineOrder() {
        return DATE_TIME_COMPARATOR;
    }

    public org.threeten.bp.temporal.a adjustInto(org.threeten.bp.temporal.a aVar) {
        return aVar.with(ChronoField.EPOCH_DAY, toLocalDate().toEpochDay()).with(ChronoField.NANO_OF_DAY, toLocalTime().toNanoOfDay());
    }

    public abstract d<D> atZone(ZoneId zoneId);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && compareTo((b<?>) obj) == 0;
    }

    public String format(org.threeten.bp.format.b bVar) {
        vk0.d.h(bVar, "formatter");
        return bVar.b(this);
    }

    public e getChronology() {
        return toLocalDate().getChronology();
    }

    public int hashCode() {
        return toLocalDate().hashCode() ^ toLocalTime().hashCode();
    }

    public boolean isAfter(b<?> bVar) {
        long epochDay = toLocalDate().toEpochDay();
        long epochDay2 = bVar.toLocalDate().toEpochDay();
        return epochDay > epochDay2 || (epochDay == epochDay2 && toLocalTime().toNanoOfDay() > bVar.toLocalTime().toNanoOfDay());
    }

    public boolean isBefore(b<?> bVar) {
        long epochDay = toLocalDate().toEpochDay();
        long epochDay2 = bVar.toLocalDate().toEpochDay();
        return epochDay < epochDay2 || (epochDay == epochDay2 && toLocalTime().toNanoOfDay() < bVar.toLocalTime().toNanoOfDay());
    }

    public boolean isEqual(b<?> bVar) {
        return toLocalTime().toNanoOfDay() == bVar.toLocalTime().toNanoOfDay() && toLocalDate().toEpochDay() == bVar.toLocalDate().toEpochDay();
    }

    @Override // org.threeten.bp.temporal.a
    public abstract b<D> plus(long j11, i iVar);

    @Override // vk0.c, org.threeten.bp.temporal.b
    public <R> R query(h<R> hVar) {
        if (hVar == g.a()) {
            return (R) getChronology();
        }
        if (hVar == g.e()) {
            return (R) ChronoUnit.NANOS;
        }
        if (hVar == g.b()) {
            return (R) LocalDate.ofEpochDay(toLocalDate().toEpochDay());
        }
        if (hVar == g.c()) {
            return (R) toLocalTime();
        }
        if (hVar == g.f() || hVar == g.g() || hVar == g.d()) {
            return null;
        }
        return (R) super.query(hVar);
    }

    public long toEpochSecond(ZoneOffset zoneOffset) {
        vk0.d.h(zoneOffset, "offset");
        return ((toLocalDate().toEpochDay() * 86400) + ((long) toLocalTime().toSecondOfDay())) - ((long) zoneOffset.getTotalSeconds());
    }

    public Instant toInstant(ZoneOffset zoneOffset) {
        return Instant.ofEpochSecond(toEpochSecond(zoneOffset), toLocalTime().getNano());
    }

    public abstract D toLocalDate();

    public abstract LocalTime toLocalTime();

    public String toString() {
        return toLocalDate().toString() + 'T' + toLocalTime().toString();
    }

    @Override // org.threeten.bp.temporal.a
    public abstract b<D> with(org.threeten.bp.temporal.f fVar, long j11);

    @Override // java.lang.Comparable
    public int compareTo(b<?> bVar) {
        int iCompareTo = toLocalDate().compareTo(bVar.toLocalDate());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = toLocalTime().compareTo(bVar.toLocalTime());
        return iCompareTo2 == 0 ? getChronology().compareTo(bVar.getChronology()) : iCompareTo2;
    }

    @Override // vk0.b
    public b<D> minus(org.threeten.bp.temporal.e eVar) {
        return toLocalDate().getChronology().ensureChronoLocalDateTime(super.minus(eVar));
    }

    @Override // vk0.b
    public b<D> plus(org.threeten.bp.temporal.e eVar) {
        return toLocalDate().getChronology().ensureChronoLocalDateTime(super.plus(eVar));
    }

    @Override // vk0.b, org.threeten.bp.temporal.a
    public b<D> with(org.threeten.bp.temporal.c cVar) {
        return toLocalDate().getChronology().ensureChronoLocalDateTime(super.with(cVar));
    }

    @Override // vk0.b, org.threeten.bp.temporal.a
    public b<D> minus(long j11, i iVar) {
        return toLocalDate().getChronology().ensureChronoLocalDateTime(super.minus(j11, iVar));
    }
}
