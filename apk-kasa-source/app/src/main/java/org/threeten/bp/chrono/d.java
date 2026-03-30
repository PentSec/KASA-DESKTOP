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
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;
import org.threeten.bp.temporal.g;
import org.threeten.bp.temporal.h;
import org.threeten.bp.temporal.i;

/* JADX INFO: compiled from: ChronoZonedDateTime.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class d<D extends org.threeten.bp.chrono.a> extends vk0.b implements Comparable<d<?>> {
    private static Comparator<d<?>> INSTANT_COMPARATOR = new a();

    /* JADX INFO: compiled from: ChronoZonedDateTime.java */
    static class a implements Comparator<d<?>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d<?> dVar, d<?> dVar2) {
            int iB = vk0.d.b(dVar.toEpochSecond(), dVar2.toEpochSecond());
            return iB == 0 ? vk0.d.b(dVar.toLocalTime().toNanoOfDay(), dVar2.toLocalTime().toNanoOfDay()) : iB;
        }
    }

    /* JADX INFO: compiled from: ChronoZonedDateTime.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85917a;

        static {
            int[] iArr = new int[ChronoField.values().length];
            f85917a = iArr;
            try {
                iArr[ChronoField.INSTANT_SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85917a[ChronoField.OFFSET_SECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static d<?> from(org.threeten.bp.temporal.b bVar) {
        vk0.d.h(bVar, "temporal");
        if (bVar instanceof d) {
            return (d) bVar;
        }
        e eVar = (e) bVar.query(g.a());
        if (eVar != null) {
            return eVar.zonedDateTime(bVar);
        }
        throw new DateTimeException("No Chronology found to create ChronoZonedDateTime: " + bVar.getClass());
    }

    public static Comparator<d<?>> timeLineOrder() {
        return INSTANT_COMPARATOR;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && compareTo((d<?>) obj) == 0;
    }

    public String format(org.threeten.bp.format.b bVar) {
        vk0.d.h(bVar, "formatter");
        return bVar.b(this);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public int get(org.threeten.bp.temporal.f fVar) {
        if (!(fVar instanceof ChronoField)) {
            return super.get(fVar);
        }
        int i11 = b.f85917a[((ChronoField) fVar).ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? toLocalDateTime().get(fVar) : getOffset().getTotalSeconds();
        }
        throw new UnsupportedTemporalTypeException("Field too large for an int: " + fVar);
    }

    public e getChronology() {
        return toLocalDate().getChronology();
    }

    @Override // org.threeten.bp.temporal.b
    public long getLong(org.threeten.bp.temporal.f fVar) {
        if (!(fVar instanceof ChronoField)) {
            return fVar.getFrom(this);
        }
        int i11 = b.f85917a[((ChronoField) fVar).ordinal()];
        return i11 != 1 ? i11 != 2 ? toLocalDateTime().getLong(fVar) : getOffset().getTotalSeconds() : toEpochSecond();
    }

    public abstract ZoneOffset getOffset();

    public abstract ZoneId getZone();

    public int hashCode() {
        return (toLocalDateTime().hashCode() ^ getOffset().hashCode()) ^ Integer.rotateLeft(getZone().hashCode(), 3);
    }

    public boolean isAfter(d<?> dVar) {
        long epochSecond = toEpochSecond();
        long epochSecond2 = dVar.toEpochSecond();
        return epochSecond > epochSecond2 || (epochSecond == epochSecond2 && toLocalTime().getNano() > dVar.toLocalTime().getNano());
    }

    public boolean isBefore(d<?> dVar) {
        long epochSecond = toEpochSecond();
        long epochSecond2 = dVar.toEpochSecond();
        return epochSecond < epochSecond2 || (epochSecond == epochSecond2 && toLocalTime().getNano() < dVar.toLocalTime().getNano());
    }

    public boolean isEqual(d<?> dVar) {
        return toEpochSecond() == dVar.toEpochSecond() && toLocalTime().getNano() == dVar.toLocalTime().getNano();
    }

    @Override // org.threeten.bp.temporal.a
    public abstract d<D> plus(long j11, i iVar);

    @Override // vk0.c, org.threeten.bp.temporal.b
    public <R> R query(h<R> hVar) {
        return (hVar == g.g() || hVar == g.f()) ? (R) getZone() : hVar == g.a() ? (R) toLocalDate().getChronology() : hVar == g.e() ? (R) ChronoUnit.NANOS : hVar == g.d() ? (R) getOffset() : hVar == g.b() ? (R) LocalDate.ofEpochDay(toLocalDate().toEpochDay()) : hVar == g.c() ? (R) toLocalTime() : (R) super.query(hVar);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public ValueRange range(org.threeten.bp.temporal.f fVar) {
        return fVar instanceof ChronoField ? (fVar == ChronoField.INSTANT_SECONDS || fVar == ChronoField.OFFSET_SECONDS) ? fVar.range() : toLocalDateTime().range(fVar) : fVar.rangeRefinedBy(this);
    }

    public long toEpochSecond() {
        return ((toLocalDate().toEpochDay() * 86400) + ((long) toLocalTime().toSecondOfDay())) - ((long) getOffset().getTotalSeconds());
    }

    public Instant toInstant() {
        return Instant.ofEpochSecond(toEpochSecond(), toLocalTime().getNano());
    }

    public D toLocalDate() {
        return (D) toLocalDateTime().toLocalDate();
    }

    public abstract org.threeten.bp.chrono.b<D> toLocalDateTime();

    public LocalTime toLocalTime() {
        return toLocalDateTime().toLocalTime();
    }

    public String toString() {
        String str = toLocalDateTime().toString() + getOffset().toString();
        if (getOffset() == getZone()) {
            return str;
        }
        return str + '[' + getZone().toString() + ']';
    }

    @Override // org.threeten.bp.temporal.a
    public abstract d<D> with(org.threeten.bp.temporal.f fVar, long j11);

    public abstract d<D> withEarlierOffsetAtOverlap();

    public abstract d<D> withLaterOffsetAtOverlap();

    public abstract d<D> withZoneSameInstant(ZoneId zoneId);

    public abstract d<D> withZoneSameLocal(ZoneId zoneId);

    @Override // java.lang.Comparable
    public int compareTo(d<?> dVar) {
        int iB = vk0.d.b(toEpochSecond(), dVar.toEpochSecond());
        if (iB != 0) {
            return iB;
        }
        int nano = toLocalTime().getNano() - dVar.toLocalTime().getNano();
        if (nano != 0) {
            return nano;
        }
        int iCompareTo = toLocalDateTime().compareTo(dVar.toLocalDateTime());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = getZone().getId().compareTo(dVar.getZone().getId());
        return iCompareTo2 == 0 ? toLocalDate().getChronology().compareTo(dVar.toLocalDate().getChronology()) : iCompareTo2;
    }

    @Override // vk0.b
    public d<D> minus(org.threeten.bp.temporal.e eVar) {
        return toLocalDate().getChronology().ensureChronoZonedDateTime(super.minus(eVar));
    }

    @Override // vk0.b
    public d<D> plus(org.threeten.bp.temporal.e eVar) {
        return toLocalDate().getChronology().ensureChronoZonedDateTime(super.plus(eVar));
    }

    @Override // vk0.b, org.threeten.bp.temporal.a
    public d<D> with(org.threeten.bp.temporal.c cVar) {
        return toLocalDate().getChronology().ensureChronoZonedDateTime(super.with(cVar));
    }

    @Override // vk0.b, org.threeten.bp.temporal.a
    public d<D> minus(long j11, i iVar) {
        return toLocalDate().getChronology().ensureChronoZonedDateTime(super.minus(j11, iVar));
    }
}
