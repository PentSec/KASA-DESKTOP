package org.threeten.bp;

import androidx.core.location.LocationRequestCompat;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;
import org.threeten.bp.temporal.c;
import org.threeten.bp.temporal.e;
import org.threeten.bp.temporal.f;
import org.threeten.bp.temporal.g;
import org.threeten.bp.temporal.h;
import org.threeten.bp.temporal.i;
import vk0.d;

/* JADX INFO: loaded from: classes8.dex */
public final class LocalDateTime extends org.threeten.bp.chrono.b<LocalDate> implements Serializable {
    private static final long serialVersionUID = 6207766400415563566L;
    private final LocalDate date;
    private final LocalTime time;
    public static final LocalDateTime MIN = of(LocalDate.MIN, LocalTime.MIN);
    public static final LocalDateTime MAX = of(LocalDate.MAX, LocalTime.MAX);
    public static final h<LocalDateTime> FROM = new a();

    static class a implements h<LocalDateTime> {
        a() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalDateTime a(org.threeten.bp.temporal.b bVar) {
            return LocalDateTime.from(bVar);
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85890a;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            f85890a = iArr;
            try {
                iArr[ChronoUnit.NANOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85890a[ChronoUnit.MICROS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85890a[ChronoUnit.MILLIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85890a[ChronoUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85890a[ChronoUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85890a[ChronoUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f85890a[ChronoUnit.HALF_DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.date = localDate;
        this.time = localTime;
    }

    private int compareTo0(LocalDateTime localDateTime) {
        int iCompareTo0 = this.date.compareTo0(localDateTime.toLocalDate());
        return iCompareTo0 == 0 ? this.time.compareTo(localDateTime.toLocalTime()) : iCompareTo0;
    }

    public static LocalDateTime from(org.threeten.bp.temporal.b bVar) {
        if (bVar instanceof LocalDateTime) {
            return (LocalDateTime) bVar;
        }
        if (bVar instanceof ZonedDateTime) {
            return ((ZonedDateTime) bVar).toLocalDateTime();
        }
        try {
            return new LocalDateTime(LocalDate.from(bVar), LocalTime.from(bVar));
        } catch (DateTimeException unused) {
            throw new DateTimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + bVar + ", type " + bVar.getClass().getName());
        }
    }

    public static LocalDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    public static LocalDateTime of(int i11, Month month, int i12, int i13, int i14) {
        return new LocalDateTime(LocalDate.of(i11, month, i12), LocalTime.of(i13, i14));
    }

    public static LocalDateTime ofEpochSecond(long j11, int i11, ZoneOffset zoneOffset) {
        d.h(zoneOffset, "offset");
        return new LocalDateTime(LocalDate.ofEpochDay(d.d(j11 + ((long) zoneOffset.getTotalSeconds()), 86400L)), LocalTime.ofSecondOfDay(d.f(r2, 86400), i11));
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        d.h(instant, "instant");
        d.h(zoneId, "zone");
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), zoneId.getRules().getOffset(instant));
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        return parse(charSequence, org.threeten.bp.format.b.f85984n);
    }

    private LocalDateTime plusWithOverflow(LocalDate localDate, long j11, long j12, long j13, long j14, int i11) {
        if ((j11 | j12 | j13 | j14) == 0) {
            return with(localDate, this.time);
        }
        long j15 = i11;
        long nanoOfDay = this.time.toNanoOfDay();
        long j16 = (((j14 % 86400000000000L) + ((j13 % 86400) * 1000000000) + ((j12 % 1440) * 60000000000L) + ((j11 % 24) * 3600000000000L)) * j15) + nanoOfDay;
        long jD = (((j14 / 86400000000000L) + (j13 / 86400) + (j12 / 1440) + (j11 / 24)) * j15) + d.d(j16, 86400000000000L);
        long jG = d.g(j16, 86400000000000L);
        return with(localDate.plusDays(jD), jG == nanoOfDay ? this.time : LocalTime.ofNanoOfDay(jG));
    }

    static LocalDateTime readExternal(DataInput dataInput) throws IOException {
        return of(LocalDate.readExternal(dataInput), LocalTime.readExternal(dataInput));
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 4, this);
    }

    @Override // org.threeten.bp.chrono.b, org.threeten.bp.temporal.c
    public org.threeten.bp.temporal.a adjustInto(org.threeten.bp.temporal.a aVar) {
        return super.adjustInto(aVar);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.of(this, zoneOffset);
    }

    @Override // org.threeten.bp.chrono.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalDateTime)) {
            return false;
        }
        LocalDateTime localDateTime = (LocalDateTime) obj;
        return this.date.equals(localDateTime.date) && this.time.equals(localDateTime.time);
    }

    @Override // org.threeten.bp.chrono.b
    public String format(org.threeten.bp.format.b bVar) {
        return super.format(bVar);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public int get(f fVar) {
        return fVar instanceof ChronoField ? fVar.isTimeBased() ? this.time.get(fVar) : this.date.get(fVar) : super.get(fVar);
    }

    public int getDayOfMonth() {
        return this.date.getDayOfMonth();
    }

    public DayOfWeek getDayOfWeek() {
        return this.date.getDayOfWeek();
    }

    public int getDayOfYear() {
        return this.date.getDayOfYear();
    }

    public int getHour() {
        return this.time.getHour();
    }

    @Override // org.threeten.bp.temporal.b
    public long getLong(f fVar) {
        return fVar instanceof ChronoField ? fVar.isTimeBased() ? this.time.getLong(fVar) : this.date.getLong(fVar) : fVar.getFrom(this);
    }

    public int getMinute() {
        return this.time.getMinute();
    }

    public Month getMonth() {
        return this.date.getMonth();
    }

    public int getMonthValue() {
        return this.date.getMonthValue();
    }

    public int getNano() {
        return this.time.getNano();
    }

    public int getSecond() {
        return this.time.getSecond();
    }

    public int getYear() {
        return this.date.getYear();
    }

    @Override // org.threeten.bp.chrono.b
    public int hashCode() {
        return this.date.hashCode() ^ this.time.hashCode();
    }

    @Override // org.threeten.bp.chrono.b
    public boolean isAfter(org.threeten.bp.chrono.b<?> bVar) {
        return bVar instanceof LocalDateTime ? compareTo0((LocalDateTime) bVar) > 0 : super.isAfter(bVar);
    }

    @Override // org.threeten.bp.chrono.b
    public boolean isBefore(org.threeten.bp.chrono.b<?> bVar) {
        return bVar instanceof LocalDateTime ? compareTo0((LocalDateTime) bVar) < 0 : super.isBefore(bVar);
    }

    @Override // org.threeten.bp.chrono.b
    public boolean isEqual(org.threeten.bp.chrono.b<?> bVar) {
        return bVar instanceof LocalDateTime ? compareTo0((LocalDateTime) bVar) == 0 : super.isEqual(bVar);
    }

    @Override // org.threeten.bp.temporal.b
    public boolean isSupported(f fVar) {
        return fVar instanceof ChronoField ? fVar.isDateBased() || fVar.isTimeBased() : fVar != null && fVar.isSupportedBy(this);
    }

    public LocalDateTime minusDays(long j11) {
        return j11 == Long.MIN_VALUE ? plusDays(LocationRequestCompat.PASSIVE_INTERVAL).plusDays(1L) : plusDays(-j11);
    }

    public LocalDateTime minusHours(long j11) {
        return plusWithOverflow(this.date, j11, 0L, 0L, 0L, -1);
    }

    public LocalDateTime minusMinutes(long j11) {
        return plusWithOverflow(this.date, 0L, j11, 0L, 0L, -1);
    }

    public LocalDateTime minusMonths(long j11) {
        return j11 == Long.MIN_VALUE ? plusMonths(LocationRequestCompat.PASSIVE_INTERVAL).plusMonths(1L) : plusMonths(-j11);
    }

    public LocalDateTime minusNanos(long j11) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j11, -1);
    }

    public LocalDateTime minusSeconds(long j11) {
        return plusWithOverflow(this.date, 0L, 0L, j11, 0L, -1);
    }

    public LocalDateTime minusWeeks(long j11) {
        return j11 == Long.MIN_VALUE ? plusWeeks(LocationRequestCompat.PASSIVE_INTERVAL).plusWeeks(1L) : plusWeeks(-j11);
    }

    public LocalDateTime minusYears(long j11) {
        return j11 == Long.MIN_VALUE ? plusYears(LocationRequestCompat.PASSIVE_INTERVAL).plusYears(1L) : plusYears(-j11);
    }

    public LocalDateTime plusDays(long j11) {
        return with(this.date.plusDays(j11), this.time);
    }

    public LocalDateTime plusHours(long j11) {
        return plusWithOverflow(this.date, j11, 0L, 0L, 0L, 1);
    }

    public LocalDateTime plusMinutes(long j11) {
        return plusWithOverflow(this.date, 0L, j11, 0L, 0L, 1);
    }

    public LocalDateTime plusMonths(long j11) {
        return with(this.date.plusMonths(j11), this.time);
    }

    public LocalDateTime plusNanos(long j11) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j11, 1);
    }

    public LocalDateTime plusSeconds(long j11) {
        return plusWithOverflow(this.date, 0L, 0L, j11, 0L, 1);
    }

    public LocalDateTime plusWeeks(long j11) {
        return with(this.date.plusWeeks(j11), this.time);
    }

    public LocalDateTime plusYears(long j11) {
        return with(this.date.plusYears(j11), this.time);
    }

    @Override // org.threeten.bp.chrono.b, vk0.c, org.threeten.bp.temporal.b
    public <R> R query(h<R> hVar) {
        return hVar == g.b() ? (R) toLocalDate() : (R) super.query(hVar);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public ValueRange range(f fVar) {
        return fVar instanceof ChronoField ? fVar.isTimeBased() ? this.time.range(fVar) : this.date.range(fVar) : fVar.rangeRefinedBy(this);
    }

    @Override // org.threeten.bp.chrono.b
    public LocalTime toLocalTime() {
        return this.time;
    }

    @Override // org.threeten.bp.chrono.b
    public String toString() {
        return this.date.toString() + 'T' + this.time.toString();
    }

    public LocalDateTime truncatedTo(i iVar) {
        return with(this.date, this.time.truncatedTo(iVar));
    }

    @Override // org.threeten.bp.temporal.a
    public long until(org.threeten.bp.temporal.a aVar, i iVar) {
        LocalDateTime localDateTimeFrom = from((org.threeten.bp.temporal.b) aVar);
        if (!(iVar instanceof ChronoUnit)) {
            return iVar.between(this, localDateTimeFrom);
        }
        ChronoUnit chronoUnit = (ChronoUnit) iVar;
        if (!chronoUnit.isTimeBased()) {
            LocalDate localDatePlusDays = localDateTimeFrom.date;
            if (localDatePlusDays.isAfter(this.date) && localDateTimeFrom.time.isBefore(this.time)) {
                localDatePlusDays = localDatePlusDays.minusDays(1L);
            } else if (localDatePlusDays.isBefore(this.date) && localDateTimeFrom.time.isAfter(this.time)) {
                localDatePlusDays = localDatePlusDays.plusDays(1L);
            }
            return this.date.until(localDatePlusDays, iVar);
        }
        long jDaysUntil = this.date.daysUntil(localDateTimeFrom.date);
        long nanoOfDay = localDateTimeFrom.time.toNanoOfDay() - this.time.toNanoOfDay();
        if (jDaysUntil > 0 && nanoOfDay < 0) {
            jDaysUntil--;
            nanoOfDay += 86400000000000L;
        } else if (jDaysUntil < 0 && nanoOfDay > 0) {
            jDaysUntil++;
            nanoOfDay -= 86400000000000L;
        }
        switch (b.f85890a[chronoUnit.ordinal()]) {
            case 1:
                return d.j(d.m(jDaysUntil, 86400000000000L), nanoOfDay);
            case 2:
                return d.j(d.m(jDaysUntil, 86400000000L), nanoOfDay / 1000);
            case 3:
                return d.j(d.m(jDaysUntil, 86400000L), nanoOfDay / 1000000);
            case 4:
                return d.j(d.l(jDaysUntil, 86400), nanoOfDay / 1000000000);
            case 5:
                return d.j(d.l(jDaysUntil, 1440), nanoOfDay / 60000000000L);
            case 6:
                return d.j(d.l(jDaysUntil, 24), nanoOfDay / 3600000000000L);
            case 7:
                return d.j(d.l(jDaysUntil, 2), nanoOfDay / 43200000000000L);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + iVar);
        }
    }

    public LocalDateTime withDayOfMonth(int i11) {
        return with(this.date.withDayOfMonth(i11), this.time);
    }

    public LocalDateTime withDayOfYear(int i11) {
        return with(this.date.withDayOfYear(i11), this.time);
    }

    public LocalDateTime withHour(int i11) {
        return with(this.date, this.time.withHour(i11));
    }

    public LocalDateTime withMinute(int i11) {
        return with(this.date, this.time.withMinute(i11));
    }

    public LocalDateTime withMonth(int i11) {
        return with(this.date.withMonth(i11), this.time);
    }

    public LocalDateTime withNano(int i11) {
        return with(this.date, this.time.withNano(i11));
    }

    public LocalDateTime withSecond(int i11) {
        return with(this.date, this.time.withSecond(i11));
    }

    public LocalDateTime withYear(int i11) {
        return with(this.date.withYear(i11), this.time);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        this.date.writeExternal(dataOutput);
        this.time.writeExternal(dataOutput);
    }

    public static LocalDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static LocalDateTime parse(CharSequence charSequence, org.threeten.bp.format.b bVar) {
        d.h(bVar, "formatter");
        return (LocalDateTime) bVar.h(charSequence, FROM);
    }

    @Override // org.threeten.bp.chrono.b
    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.of(this, zoneId);
    }

    @Override // org.threeten.bp.chrono.b, java.lang.Comparable
    public int compareTo(org.threeten.bp.chrono.b<?> bVar) {
        return bVar instanceof LocalDateTime ? compareTo0((LocalDateTime) bVar) : super.compareTo(bVar);
    }

    @Override // org.threeten.bp.chrono.b
    public LocalDate toLocalDate() {
        return this.date;
    }

    public static LocalDateTime now(Clock clock) {
        d.h(clock, RtspHeaders.Values.CLOCK);
        Instant instant = clock.instant();
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), clock.getZone().getRules().getOffset(instant));
    }

    public static LocalDateTime of(int i11, Month month, int i12, int i13, int i14, int i15) {
        return new LocalDateTime(LocalDate.of(i11, month, i12), LocalTime.of(i13, i14, i15));
    }

    public boolean isSupported(i iVar) {
        return iVar instanceof ChronoUnit ? iVar.isDateBased() || iVar.isTimeBased() : iVar != null && iVar.isSupportedBy(this);
    }

    private LocalDateTime with(LocalDate localDate, LocalTime localTime) {
        return (this.date == localDate && this.time == localTime) ? this : new LocalDateTime(localDate, localTime);
    }

    @Override // org.threeten.bp.chrono.b, vk0.b
    public LocalDateTime minus(e eVar) {
        return (LocalDateTime) eVar.subtractFrom(this);
    }

    @Override // org.threeten.bp.chrono.b, vk0.b
    public LocalDateTime plus(e eVar) {
        return (LocalDateTime) eVar.addTo(this);
    }

    @Override // org.threeten.bp.chrono.b, vk0.b, org.threeten.bp.temporal.a
    public LocalDateTime minus(long j11, i iVar) {
        return j11 == Long.MIN_VALUE ? plus(LocationRequestCompat.PASSIVE_INTERVAL, iVar).plus(1L, iVar) : plus(-j11, iVar);
    }

    @Override // org.threeten.bp.chrono.b, org.threeten.bp.temporal.a
    public LocalDateTime plus(long j11, i iVar) {
        if (iVar instanceof ChronoUnit) {
            switch (b.f85890a[((ChronoUnit) iVar).ordinal()]) {
                case 1:
                    return plusNanos(j11);
                case 2:
                    return plusDays(j11 / 86400000000L).plusNanos((j11 % 86400000000L) * 1000);
                case 3:
                    return plusDays(j11 / 86400000).plusNanos((j11 % 86400000) * 1000000);
                case 4:
                    return plusSeconds(j11);
                case 5:
                    return plusMinutes(j11);
                case 6:
                    return plusHours(j11);
                case 7:
                    return plusDays(j11 / 256).plusHours((j11 % 256) * 12);
                default:
                    return with(this.date.plus(j11, iVar), this.time);
            }
        }
        return (LocalDateTime) iVar.addTo(this, j11);
    }

    public static LocalDateTime of(int i11, Month month, int i12, int i13, int i14, int i15, int i16) {
        return new LocalDateTime(LocalDate.of(i11, month, i12), LocalTime.of(i13, i14, i15, i16));
    }

    @Override // org.threeten.bp.chrono.b, vk0.b, org.threeten.bp.temporal.a
    public LocalDateTime with(c cVar) {
        if (cVar instanceof LocalDate) {
            return with((LocalDate) cVar, this.time);
        }
        if (cVar instanceof LocalTime) {
            return with(this.date, (LocalTime) cVar);
        }
        if (cVar instanceof LocalDateTime) {
            return (LocalDateTime) cVar;
        }
        return (LocalDateTime) cVar.adjustInto(this);
    }

    public static LocalDateTime of(int i11, int i12, int i13, int i14, int i15) {
        return new LocalDateTime(LocalDate.of(i11, i12, i13), LocalTime.of(i14, i15));
    }

    public static LocalDateTime of(int i11, int i12, int i13, int i14, int i15, int i16) {
        return new LocalDateTime(LocalDate.of(i11, i12, i13), LocalTime.of(i14, i15, i16));
    }

    @Override // org.threeten.bp.chrono.b, org.threeten.bp.temporal.a
    public LocalDateTime with(f fVar, long j11) {
        if (fVar instanceof ChronoField) {
            if (fVar.isTimeBased()) {
                return with(this.date, this.time.with(fVar, j11));
            }
            return with(this.date.with(fVar, j11), this.time);
        }
        return (LocalDateTime) fVar.adjustInto(this, j11);
    }

    public static LocalDateTime of(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return new LocalDateTime(LocalDate.of(i11, i12, i13), LocalTime.of(i14, i15, i16, i17));
    }

    public static LocalDateTime of(LocalDate localDate, LocalTime localTime) {
        d.h(localDate, "date");
        d.h(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }
}
