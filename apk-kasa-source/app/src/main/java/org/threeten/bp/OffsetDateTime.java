package org.threeten.bp;

import androidx.core.location.LocationRequestCompat;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Comparator;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.ValueRange;
import org.threeten.bp.temporal.e;
import org.threeten.bp.temporal.f;
import org.threeten.bp.temporal.g;
import org.threeten.bp.temporal.h;
import org.threeten.bp.temporal.i;
import vk0.d;

/* JADX INFO: loaded from: classes8.dex */
public final class OffsetDateTime extends vk0.b implements org.threeten.bp.temporal.c, Comparable<OffsetDateTime>, Serializable {
    private static final long serialVersionUID = 2287754244819255394L;
    private final LocalDateTime dateTime;
    private final ZoneOffset offset;
    public static final OffsetDateTime MIN = LocalDateTime.MIN.atOffset(ZoneOffset.MAX);
    public static final OffsetDateTime MAX = LocalDateTime.MAX.atOffset(ZoneOffset.MIN);
    public static final h<OffsetDateTime> FROM = new a();
    private static final Comparator<OffsetDateTime> INSTANT_COMPARATOR = new b();

    static class a implements h<OffsetDateTime> {
        a() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OffsetDateTime a(org.threeten.bp.temporal.b bVar) {
            return OffsetDateTime.from(bVar);
        }
    }

    static class b implements Comparator<OffsetDateTime> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2) {
            int iB = d.b(offsetDateTime.toEpochSecond(), offsetDateTime2.toEpochSecond());
            return iB == 0 ? d.b(offsetDateTime.getNano(), offsetDateTime2.getNano()) : iB;
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85895a;

        static {
            int[] iArr = new int[ChronoField.values().length];
            f85895a = iArr;
            try {
                iArr[ChronoField.INSTANT_SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85895a[ChronoField.OFFSET_SECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        this.dateTime = (LocalDateTime) d.h(localDateTime, "dateTime");
        this.offset = (ZoneOffset) d.h(zoneOffset, "offset");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [org.threeten.bp.OffsetDateTime] */
    public static OffsetDateTime from(org.threeten.bp.temporal.b bVar) {
        if (bVar instanceof OffsetDateTime) {
            return (OffsetDateTime) bVar;
        }
        try {
            ZoneOffset zoneOffsetFrom = ZoneOffset.from(bVar);
            try {
                bVar = of(LocalDateTime.from(bVar), zoneOffsetFrom);
                return bVar;
            } catch (DateTimeException unused) {
                return ofInstant(Instant.from(bVar), zoneOffsetFrom);
            }
        } catch (DateTimeException unused2) {
            throw new DateTimeException("Unable to obtain OffsetDateTime from TemporalAccessor: " + bVar + ", type " + bVar.getClass().getName());
        }
    }

    public static OffsetDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    public static OffsetDateTime of(LocalDate localDate, LocalTime localTime, ZoneOffset zoneOffset) {
        return new OffsetDateTime(LocalDateTime.of(localDate, localTime), zoneOffset);
    }

    public static OffsetDateTime ofInstant(Instant instant, ZoneId zoneId) {
        d.h(instant, "instant");
        d.h(zoneId, "zone");
        ZoneOffset offset = zoneId.getRules().getOffset(instant);
        return new OffsetDateTime(LocalDateTime.ofEpochSecond(instant.getEpochSecond(), instant.getNano(), offset), offset);
    }

    public static OffsetDateTime parse(CharSequence charSequence) {
        return parse(charSequence, org.threeten.bp.format.b.f85985o);
    }

    static OffsetDateTime readExternal(DataInput dataInput) throws IOException {
        return of(LocalDateTime.readExternal(dataInput), ZoneOffset.readExternal(dataInput));
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static Comparator<OffsetDateTime> timeLineOrder() {
        return INSTANT_COMPARATOR;
    }

    private Object writeReplace() {
        return new Ser((byte) 69, this);
    }

    @Override // org.threeten.bp.temporal.c
    public org.threeten.bp.temporal.a adjustInto(org.threeten.bp.temporal.a aVar) {
        return aVar.with(ChronoField.EPOCH_DAY, toLocalDate().toEpochDay()).with(ChronoField.NANO_OF_DAY, toLocalTime().toNanoOfDay()).with(ChronoField.OFFSET_SECONDS, getOffset().getTotalSeconds());
    }

    public ZonedDateTime atZoneSameInstant(ZoneId zoneId) {
        return ZonedDateTime.ofInstant(this.dateTime, this.offset, zoneId);
    }

    public ZonedDateTime atZoneSimilarLocal(ZoneId zoneId) {
        return ZonedDateTime.ofLocal(this.dateTime, zoneId, this.offset);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OffsetDateTime)) {
            return false;
        }
        OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
        return this.dateTime.equals(offsetDateTime.dateTime) && this.offset.equals(offsetDateTime.offset);
    }

    public String format(org.threeten.bp.format.b bVar) {
        d.h(bVar, "formatter");
        return bVar.b(this);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public int get(f fVar) {
        if (!(fVar instanceof ChronoField)) {
            return super.get(fVar);
        }
        int i11 = c.f85895a[((ChronoField) fVar).ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? this.dateTime.get(fVar) : getOffset().getTotalSeconds();
        }
        throw new DateTimeException("Field too large for an int: " + fVar);
    }

    public int getDayOfMonth() {
        return this.dateTime.getDayOfMonth();
    }

    public DayOfWeek getDayOfWeek() {
        return this.dateTime.getDayOfWeek();
    }

    public int getDayOfYear() {
        return this.dateTime.getDayOfYear();
    }

    public int getHour() {
        return this.dateTime.getHour();
    }

    @Override // org.threeten.bp.temporal.b
    public long getLong(f fVar) {
        if (!(fVar instanceof ChronoField)) {
            return fVar.getFrom(this);
        }
        int i11 = c.f85895a[((ChronoField) fVar).ordinal()];
        return i11 != 1 ? i11 != 2 ? this.dateTime.getLong(fVar) : getOffset().getTotalSeconds() : toEpochSecond();
    }

    public int getMinute() {
        return this.dateTime.getMinute();
    }

    public Month getMonth() {
        return this.dateTime.getMonth();
    }

    public int getMonthValue() {
        return this.dateTime.getMonthValue();
    }

    public int getNano() {
        return this.dateTime.getNano();
    }

    public ZoneOffset getOffset() {
        return this.offset;
    }

    public int getSecond() {
        return this.dateTime.getSecond();
    }

    public int getYear() {
        return this.dateTime.getYear();
    }

    public int hashCode() {
        return this.dateTime.hashCode() ^ this.offset.hashCode();
    }

    public boolean isAfter(OffsetDateTime offsetDateTime) {
        long epochSecond = toEpochSecond();
        long epochSecond2 = offsetDateTime.toEpochSecond();
        return epochSecond > epochSecond2 || (epochSecond == epochSecond2 && toLocalTime().getNano() > offsetDateTime.toLocalTime().getNano());
    }

    public boolean isBefore(OffsetDateTime offsetDateTime) {
        long epochSecond = toEpochSecond();
        long epochSecond2 = offsetDateTime.toEpochSecond();
        return epochSecond < epochSecond2 || (epochSecond == epochSecond2 && toLocalTime().getNano() < offsetDateTime.toLocalTime().getNano());
    }

    public boolean isEqual(OffsetDateTime offsetDateTime) {
        return toEpochSecond() == offsetDateTime.toEpochSecond() && toLocalTime().getNano() == offsetDateTime.toLocalTime().getNano();
    }

    @Override // org.threeten.bp.temporal.b
    public boolean isSupported(f fVar) {
        return (fVar instanceof ChronoField) || (fVar != null && fVar.isSupportedBy(this));
    }

    public OffsetDateTime minusDays(long j11) {
        return j11 == Long.MIN_VALUE ? plusDays(LocationRequestCompat.PASSIVE_INTERVAL).plusDays(1L) : plusDays(-j11);
    }

    public OffsetDateTime minusHours(long j11) {
        return j11 == Long.MIN_VALUE ? plusHours(LocationRequestCompat.PASSIVE_INTERVAL).plusHours(1L) : plusHours(-j11);
    }

    public OffsetDateTime minusMinutes(long j11) {
        return j11 == Long.MIN_VALUE ? plusMinutes(LocationRequestCompat.PASSIVE_INTERVAL).plusMinutes(1L) : plusMinutes(-j11);
    }

    public OffsetDateTime minusMonths(long j11) {
        return j11 == Long.MIN_VALUE ? plusMonths(LocationRequestCompat.PASSIVE_INTERVAL).plusMonths(1L) : plusMonths(-j11);
    }

    public OffsetDateTime minusNanos(long j11) {
        return j11 == Long.MIN_VALUE ? plusNanos(LocationRequestCompat.PASSIVE_INTERVAL).plusNanos(1L) : plusNanos(-j11);
    }

    public OffsetDateTime minusSeconds(long j11) {
        return j11 == Long.MIN_VALUE ? plusSeconds(LocationRequestCompat.PASSIVE_INTERVAL).plusSeconds(1L) : plusSeconds(-j11);
    }

    public OffsetDateTime minusWeeks(long j11) {
        return j11 == Long.MIN_VALUE ? plusWeeks(LocationRequestCompat.PASSIVE_INTERVAL).plusWeeks(1L) : plusWeeks(-j11);
    }

    public OffsetDateTime minusYears(long j11) {
        return j11 == Long.MIN_VALUE ? plusYears(LocationRequestCompat.PASSIVE_INTERVAL).plusYears(1L) : plusYears(-j11);
    }

    public OffsetDateTime plusDays(long j11) {
        return with(this.dateTime.plusDays(j11), this.offset);
    }

    public OffsetDateTime plusHours(long j11) {
        return with(this.dateTime.plusHours(j11), this.offset);
    }

    public OffsetDateTime plusMinutes(long j11) {
        return with(this.dateTime.plusMinutes(j11), this.offset);
    }

    public OffsetDateTime plusMonths(long j11) {
        return with(this.dateTime.plusMonths(j11), this.offset);
    }

    public OffsetDateTime plusNanos(long j11) {
        return with(this.dateTime.plusNanos(j11), this.offset);
    }

    public OffsetDateTime plusSeconds(long j11) {
        return with(this.dateTime.plusSeconds(j11), this.offset);
    }

    public OffsetDateTime plusWeeks(long j11) {
        return with(this.dateTime.plusWeeks(j11), this.offset);
    }

    public OffsetDateTime plusYears(long j11) {
        return with(this.dateTime.plusYears(j11), this.offset);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public <R> R query(h<R> hVar) {
        if (hVar == g.a()) {
            return (R) IsoChronology.INSTANCE;
        }
        if (hVar == g.e()) {
            return (R) ChronoUnit.NANOS;
        }
        if (hVar == g.d() || hVar == g.f()) {
            return (R) getOffset();
        }
        if (hVar == g.b()) {
            return (R) toLocalDate();
        }
        if (hVar == g.c()) {
            return (R) toLocalTime();
        }
        if (hVar == g.g()) {
            return null;
        }
        return (R) super.query(hVar);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public ValueRange range(f fVar) {
        return fVar instanceof ChronoField ? (fVar == ChronoField.INSTANT_SECONDS || fVar == ChronoField.OFFSET_SECONDS) ? fVar.range() : this.dateTime.range(fVar) : fVar.rangeRefinedBy(this);
    }

    public long toEpochSecond() {
        return this.dateTime.toEpochSecond(this.offset);
    }

    public Instant toInstant() {
        return this.dateTime.toInstant(this.offset);
    }

    public LocalDate toLocalDate() {
        return this.dateTime.toLocalDate();
    }

    public LocalDateTime toLocalDateTime() {
        return this.dateTime;
    }

    public LocalTime toLocalTime() {
        return this.dateTime.toLocalTime();
    }

    public OffsetTime toOffsetTime() {
        return OffsetTime.of(this.dateTime.toLocalTime(), this.offset);
    }

    public String toString() {
        return this.dateTime.toString() + this.offset.toString();
    }

    public ZonedDateTime toZonedDateTime() {
        return ZonedDateTime.of(this.dateTime, this.offset);
    }

    public OffsetDateTime truncatedTo(i iVar) {
        return with(this.dateTime.truncatedTo(iVar), this.offset);
    }

    @Override // org.threeten.bp.temporal.a
    public long until(org.threeten.bp.temporal.a aVar, i iVar) {
        OffsetDateTime offsetDateTimeFrom = from(aVar);
        if (!(iVar instanceof ChronoUnit)) {
            return iVar.between(this, offsetDateTimeFrom);
        }
        return this.dateTime.until(offsetDateTimeFrom.withOffsetSameInstant(this.offset).dateTime, iVar);
    }

    public OffsetDateTime withDayOfMonth(int i11) {
        return with(this.dateTime.withDayOfMonth(i11), this.offset);
    }

    public OffsetDateTime withDayOfYear(int i11) {
        return with(this.dateTime.withDayOfYear(i11), this.offset);
    }

    public OffsetDateTime withHour(int i11) {
        return with(this.dateTime.withHour(i11), this.offset);
    }

    public OffsetDateTime withMinute(int i11) {
        return with(this.dateTime.withMinute(i11), this.offset);
    }

    public OffsetDateTime withMonth(int i11) {
        return with(this.dateTime.withMonth(i11), this.offset);
    }

    public OffsetDateTime withNano(int i11) {
        return with(this.dateTime.withNano(i11), this.offset);
    }

    public OffsetDateTime withOffsetSameInstant(ZoneOffset zoneOffset) {
        if (zoneOffset.equals(this.offset)) {
            return this;
        }
        return new OffsetDateTime(this.dateTime.plusSeconds(zoneOffset.getTotalSeconds() - this.offset.getTotalSeconds()), zoneOffset);
    }

    public OffsetDateTime withOffsetSameLocal(ZoneOffset zoneOffset) {
        return with(this.dateTime, zoneOffset);
    }

    public OffsetDateTime withSecond(int i11) {
        return with(this.dateTime.withSecond(i11), this.offset);
    }

    public OffsetDateTime withYear(int i11) {
        return with(this.dateTime.withYear(i11), this.offset);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        this.dateTime.writeExternal(dataOutput);
        this.offset.writeExternal(dataOutput);
    }

    public static OffsetDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static OffsetDateTime parse(CharSequence charSequence, org.threeten.bp.format.b bVar) {
        d.h(bVar, "formatter");
        return (OffsetDateTime) bVar.h(charSequence, FROM);
    }

    @Override // java.lang.Comparable
    public int compareTo(OffsetDateTime offsetDateTime) {
        if (getOffset().equals(offsetDateTime.getOffset())) {
            return toLocalDateTime().compareTo((org.threeten.bp.chrono.b<?>) offsetDateTime.toLocalDateTime());
        }
        int iB = d.b(toEpochSecond(), offsetDateTime.toEpochSecond());
        if (iB != 0) {
            return iB;
        }
        int nano = toLocalTime().getNano() - offsetDateTime.toLocalTime().getNano();
        return nano == 0 ? toLocalDateTime().compareTo((org.threeten.bp.chrono.b<?>) offsetDateTime.toLocalDateTime()) : nano;
    }

    public boolean isSupported(i iVar) {
        return iVar instanceof ChronoUnit ? iVar.isDateBased() || iVar.isTimeBased() : iVar != null && iVar.isSupportedBy(this);
    }

    public static OffsetDateTime now(Clock clock) {
        d.h(clock, RtspHeaders.Values.CLOCK);
        Instant instant = clock.instant();
        return ofInstant(instant, clock.getZone().getRules().getOffset(instant));
    }

    public static OffsetDateTime of(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return new OffsetDateTime(localDateTime, zoneOffset);
    }

    private OffsetDateTime with(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.dateTime == localDateTime && this.offset.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
    }

    @Override // vk0.b
    public OffsetDateTime minus(e eVar) {
        return (OffsetDateTime) eVar.subtractFrom(this);
    }

    @Override // vk0.b
    public OffsetDateTime plus(e eVar) {
        return (OffsetDateTime) eVar.addTo(this);
    }

    public static OffsetDateTime of(int i11, int i12, int i13, int i14, int i15, int i16, int i17, ZoneOffset zoneOffset) {
        return new OffsetDateTime(LocalDateTime.of(i11, i12, i13, i14, i15, i16, i17), zoneOffset);
    }

    @Override // vk0.b, org.threeten.bp.temporal.a
    public OffsetDateTime minus(long j11, i iVar) {
        return j11 == Long.MIN_VALUE ? plus(LocationRequestCompat.PASSIVE_INTERVAL, iVar).plus(1L, iVar) : plus(-j11, iVar);
    }

    @Override // org.threeten.bp.temporal.a
    public OffsetDateTime plus(long j11, i iVar) {
        if (iVar instanceof ChronoUnit) {
            return with(this.dateTime.plus(j11, iVar), this.offset);
        }
        return (OffsetDateTime) iVar.addTo(this, j11);
    }

    @Override // vk0.b, org.threeten.bp.temporal.a
    public OffsetDateTime with(org.threeten.bp.temporal.c cVar) {
        if (!(cVar instanceof LocalDate) && !(cVar instanceof LocalTime) && !(cVar instanceof LocalDateTime)) {
            if (cVar instanceof Instant) {
                return ofInstant((Instant) cVar, this.offset);
            }
            if (cVar instanceof ZoneOffset) {
                return with(this.dateTime, (ZoneOffset) cVar);
            }
            if (cVar instanceof OffsetDateTime) {
                return (OffsetDateTime) cVar;
            }
            return (OffsetDateTime) cVar.adjustInto(this);
        }
        return with(this.dateTime.with(cVar), this.offset);
    }

    @Override // org.threeten.bp.temporal.a
    public OffsetDateTime with(f fVar, long j11) {
        if (fVar instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) fVar;
            int i11 = c.f85895a[chronoField.ordinal()];
            if (i11 == 1) {
                return ofInstant(Instant.ofEpochSecond(j11, getNano()), this.offset);
            }
            if (i11 != 2) {
                return with(this.dateTime.with(fVar, j11), this.offset);
            }
            return with(this.dateTime, ZoneOffset.ofTotalSeconds(chronoField.checkValidIntValue(j11)));
        }
        return (OffsetDateTime) fVar.adjustInto(this, j11);
    }
}
