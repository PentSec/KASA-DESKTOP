package org.threeten.bp;

import androidx.core.location.LocationRequestCompat;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.List;
import org.threeten.bp.chrono.d;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.ValueRange;
import org.threeten.bp.temporal.c;
import org.threeten.bp.temporal.e;
import org.threeten.bp.temporal.f;
import org.threeten.bp.temporal.g;
import org.threeten.bp.temporal.h;
import org.threeten.bp.temporal.i;
import org.threeten.bp.zone.ZoneOffsetTransition;
import org.threeten.bp.zone.ZoneRules;

/* JADX INFO: loaded from: classes8.dex */
public final class ZonedDateTime extends d<LocalDate> implements Serializable {
    public static final h<ZonedDateTime> FROM = new a();
    private static final long serialVersionUID = -6260982410461394882L;
    private final LocalDateTime dateTime;
    private final ZoneOffset offset;
    private final ZoneId zone;

    static class a implements h<ZonedDateTime> {
        a() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZonedDateTime a(org.threeten.bp.temporal.b bVar) {
            return ZonedDateTime.from(bVar);
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85906a;

        static {
            int[] iArr = new int[ChronoField.values().length];
            f85906a = iArr;
            try {
                iArr[ChronoField.INSTANT_SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85906a[ChronoField.OFFSET_SECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private ZonedDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        this.dateTime = localDateTime;
        this.offset = zoneOffset;
        this.zone = zoneId;
    }

    private static ZonedDateTime create(long j11, int i11, ZoneId zoneId) {
        ZoneOffset offset = zoneId.getRules().getOffset(Instant.ofEpochSecond(j11, i11));
        return new ZonedDateTime(LocalDateTime.ofEpochSecond(j11, i11, offset), offset, zoneId);
    }

    public static ZonedDateTime from(org.threeten.bp.temporal.b bVar) {
        if (bVar instanceof ZonedDateTime) {
            return (ZonedDateTime) bVar;
        }
        try {
            ZoneId zoneIdFrom = ZoneId.from(bVar);
            ChronoField chronoField = ChronoField.INSTANT_SECONDS;
            if (bVar.isSupported(chronoField)) {
                try {
                    return create(bVar.getLong(chronoField), bVar.get(ChronoField.NANO_OF_SECOND), zoneIdFrom);
                } catch (DateTimeException unused) {
                }
            }
            return of(LocalDateTime.from(bVar), zoneIdFrom);
        } catch (DateTimeException unused2) {
            throw new DateTimeException("Unable to obtain ZonedDateTime from TemporalAccessor: " + bVar + ", type " + bVar.getClass().getName());
        }
    }

    public static ZonedDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    public static ZonedDateTime of(LocalDate localDate, LocalTime localTime, ZoneId zoneId) {
        return of(LocalDateTime.of(localDate, localTime), zoneId);
    }

    public static ZonedDateTime ofInstant(Instant instant, ZoneId zoneId) {
        vk0.d.h(instant, "instant");
        vk0.d.h(zoneId, "zone");
        return create(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    private static ZonedDateTime ofLenient(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        vk0.d.h(localDateTime, "localDateTime");
        vk0.d.h(zoneOffset, "offset");
        vk0.d.h(zoneId, "zone");
        if (!(zoneId instanceof ZoneOffset) || zoneOffset.equals(zoneId)) {
            return new ZonedDateTime(localDateTime, zoneOffset, zoneId);
        }
        throw new IllegalArgumentException("ZoneId must match ZoneOffset");
    }

    public static ZonedDateTime ofLocal(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        vk0.d.h(localDateTime, "localDateTime");
        vk0.d.h(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, (ZoneOffset) zoneId, zoneId);
        }
        ZoneRules rules = zoneId.getRules();
        List<ZoneOffset> validOffsets = rules.getValidOffsets(localDateTime);
        if (validOffsets.size() == 1) {
            zoneOffset = validOffsets.get(0);
        } else if (validOffsets.size() == 0) {
            ZoneOffsetTransition transition = rules.getTransition(localDateTime);
            localDateTime = localDateTime.plusSeconds(transition.getDuration().getSeconds());
            zoneOffset = transition.getOffsetAfter();
        } else if (zoneOffset == null || !validOffsets.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) vk0.d.h(validOffsets.get(0), "offset");
        }
        return new ZonedDateTime(localDateTime, zoneOffset, zoneId);
    }

    public static ZonedDateTime ofStrict(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        vk0.d.h(localDateTime, "localDateTime");
        vk0.d.h(zoneOffset, "offset");
        vk0.d.h(zoneId, "zone");
        ZoneRules rules = zoneId.getRules();
        if (rules.isValidOffset(localDateTime, zoneOffset)) {
            return new ZonedDateTime(localDateTime, zoneOffset, zoneId);
        }
        ZoneOffsetTransition transition = rules.getTransition(localDateTime);
        if (transition != null && transition.isGap()) {
            throw new DateTimeException("LocalDateTime '" + localDateTime + "' does not exist in zone '" + zoneId + "' due to a gap in the local time-line, typically caused by daylight savings");
        }
        throw new DateTimeException("ZoneOffset '" + zoneOffset + "' is not valid for LocalDateTime '" + localDateTime + "' in zone '" + zoneId + "'");
    }

    public static ZonedDateTime parse(CharSequence charSequence) {
        return parse(charSequence, org.threeten.bp.format.b.f85986p);
    }

    static ZonedDateTime readExternal(DataInput dataInput) throws IOException {
        return ofLenient(LocalDateTime.readExternal(dataInput), ZoneOffset.readExternal(dataInput), (ZoneId) Ser.read(dataInput));
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private ZonedDateTime resolveInstant(LocalDateTime localDateTime) {
        return ofInstant(localDateTime, this.offset, this.zone);
    }

    private ZonedDateTime resolveLocal(LocalDateTime localDateTime) {
        return ofLocal(localDateTime, this.zone, this.offset);
    }

    private ZonedDateTime resolveOffset(ZoneOffset zoneOffset) {
        return (zoneOffset.equals(this.offset) || !this.zone.getRules().isValidOffset(this.dateTime, zoneOffset)) ? this : new ZonedDateTime(this.dateTime, zoneOffset, this.zone);
    }

    private Object writeReplace() {
        return new Ser((byte) 6, this);
    }

    @Override // org.threeten.bp.chrono.d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZonedDateTime)) {
            return false;
        }
        ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
        return this.dateTime.equals(zonedDateTime.dateTime) && this.offset.equals(zonedDateTime.offset) && this.zone.equals(zonedDateTime.zone);
    }

    @Override // org.threeten.bp.chrono.d
    public String format(org.threeten.bp.format.b bVar) {
        return super.format(bVar);
    }

    @Override // org.threeten.bp.chrono.d, vk0.c, org.threeten.bp.temporal.b
    public int get(f fVar) {
        if (!(fVar instanceof ChronoField)) {
            return super.get(fVar);
        }
        int i11 = b.f85906a[((ChronoField) fVar).ordinal()];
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

    @Override // org.threeten.bp.chrono.d, org.threeten.bp.temporal.b
    public long getLong(f fVar) {
        if (!(fVar instanceof ChronoField)) {
            return fVar.getFrom(this);
        }
        int i11 = b.f85906a[((ChronoField) fVar).ordinal()];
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

    @Override // org.threeten.bp.chrono.d
    public ZoneOffset getOffset() {
        return this.offset;
    }

    public int getSecond() {
        return this.dateTime.getSecond();
    }

    public int getYear() {
        return this.dateTime.getYear();
    }

    @Override // org.threeten.bp.chrono.d
    public ZoneId getZone() {
        return this.zone;
    }

    @Override // org.threeten.bp.chrono.d
    public int hashCode() {
        return (this.dateTime.hashCode() ^ this.offset.hashCode()) ^ Integer.rotateLeft(this.zone.hashCode(), 3);
    }

    @Override // org.threeten.bp.temporal.b
    public boolean isSupported(f fVar) {
        return (fVar instanceof ChronoField) || (fVar != null && fVar.isSupportedBy(this));
    }

    public ZonedDateTime minusDays(long j11) {
        return j11 == Long.MIN_VALUE ? plusDays(LocationRequestCompat.PASSIVE_INTERVAL).plusDays(1L) : plusDays(-j11);
    }

    public ZonedDateTime minusHours(long j11) {
        return j11 == Long.MIN_VALUE ? plusHours(LocationRequestCompat.PASSIVE_INTERVAL).plusHours(1L) : plusHours(-j11);
    }

    public ZonedDateTime minusMinutes(long j11) {
        return j11 == Long.MIN_VALUE ? plusMinutes(LocationRequestCompat.PASSIVE_INTERVAL).plusMinutes(1L) : plusMinutes(-j11);
    }

    public ZonedDateTime minusMonths(long j11) {
        return j11 == Long.MIN_VALUE ? plusMonths(LocationRequestCompat.PASSIVE_INTERVAL).plusMonths(1L) : plusMonths(-j11);
    }

    public ZonedDateTime minusNanos(long j11) {
        return j11 == Long.MIN_VALUE ? plusNanos(LocationRequestCompat.PASSIVE_INTERVAL).plusNanos(1L) : plusNanos(-j11);
    }

    public ZonedDateTime minusSeconds(long j11) {
        return j11 == Long.MIN_VALUE ? plusSeconds(LocationRequestCompat.PASSIVE_INTERVAL).plusSeconds(1L) : plusSeconds(-j11);
    }

    public ZonedDateTime minusWeeks(long j11) {
        return j11 == Long.MIN_VALUE ? plusWeeks(LocationRequestCompat.PASSIVE_INTERVAL).plusWeeks(1L) : plusWeeks(-j11);
    }

    public ZonedDateTime minusYears(long j11) {
        return j11 == Long.MIN_VALUE ? plusYears(LocationRequestCompat.PASSIVE_INTERVAL).plusYears(1L) : plusYears(-j11);
    }

    public ZonedDateTime plusDays(long j11) {
        return resolveLocal(this.dateTime.plusDays(j11));
    }

    public ZonedDateTime plusHours(long j11) {
        return resolveInstant(this.dateTime.plusHours(j11));
    }

    public ZonedDateTime plusMinutes(long j11) {
        return resolveInstant(this.dateTime.plusMinutes(j11));
    }

    public ZonedDateTime plusMonths(long j11) {
        return resolveLocal(this.dateTime.plusMonths(j11));
    }

    public ZonedDateTime plusNanos(long j11) {
        return resolveInstant(this.dateTime.plusNanos(j11));
    }

    public ZonedDateTime plusSeconds(long j11) {
        return resolveInstant(this.dateTime.plusSeconds(j11));
    }

    public ZonedDateTime plusWeeks(long j11) {
        return resolveLocal(this.dateTime.plusWeeks(j11));
    }

    public ZonedDateTime plusYears(long j11) {
        return resolveLocal(this.dateTime.plusYears(j11));
    }

    @Override // org.threeten.bp.chrono.d, vk0.c, org.threeten.bp.temporal.b
    public <R> R query(h<R> hVar) {
        return hVar == g.b() ? (R) toLocalDate() : (R) super.query(hVar);
    }

    @Override // org.threeten.bp.chrono.d, vk0.c, org.threeten.bp.temporal.b
    public ValueRange range(f fVar) {
        return fVar instanceof ChronoField ? (fVar == ChronoField.INSTANT_SECONDS || fVar == ChronoField.OFFSET_SECONDS) ? fVar.range() : this.dateTime.range(fVar) : fVar.rangeRefinedBy(this);
    }

    @Override // org.threeten.bp.chrono.d
    public LocalTime toLocalTime() {
        return this.dateTime.toLocalTime();
    }

    public OffsetDateTime toOffsetDateTime() {
        return OffsetDateTime.of(this.dateTime, this.offset);
    }

    @Override // org.threeten.bp.chrono.d
    public String toString() {
        String str = this.dateTime.toString() + this.offset.toString();
        if (this.offset == this.zone) {
            return str;
        }
        return str + '[' + this.zone.toString() + ']';
    }

    public ZonedDateTime truncatedTo(i iVar) {
        return resolveLocal(this.dateTime.truncatedTo(iVar));
    }

    @Override // org.threeten.bp.temporal.a
    public long until(org.threeten.bp.temporal.a aVar, i iVar) {
        ZonedDateTime zonedDateTimeFrom = from((org.threeten.bp.temporal.b) aVar);
        if (!(iVar instanceof ChronoUnit)) {
            return iVar.between(this, zonedDateTimeFrom);
        }
        ZonedDateTime zonedDateTimeWithZoneSameInstant = zonedDateTimeFrom.withZoneSameInstant(this.zone);
        return iVar.isDateBased() ? this.dateTime.until(zonedDateTimeWithZoneSameInstant.dateTime, iVar) : toOffsetDateTime().until(zonedDateTimeWithZoneSameInstant.toOffsetDateTime(), iVar);
    }

    public ZonedDateTime withDayOfMonth(int i11) {
        return resolveLocal(this.dateTime.withDayOfMonth(i11));
    }

    public ZonedDateTime withDayOfYear(int i11) {
        return resolveLocal(this.dateTime.withDayOfYear(i11));
    }

    public ZonedDateTime withFixedOffsetZone() {
        if (this.zone.equals(this.offset)) {
            return this;
        }
        LocalDateTime localDateTime = this.dateTime;
        ZoneOffset zoneOffset = this.offset;
        return new ZonedDateTime(localDateTime, zoneOffset, zoneOffset);
    }

    public ZonedDateTime withHour(int i11) {
        return resolveLocal(this.dateTime.withHour(i11));
    }

    public ZonedDateTime withMinute(int i11) {
        return resolveLocal(this.dateTime.withMinute(i11));
    }

    public ZonedDateTime withMonth(int i11) {
        return resolveLocal(this.dateTime.withMonth(i11));
    }

    public ZonedDateTime withNano(int i11) {
        return resolveLocal(this.dateTime.withNano(i11));
    }

    public ZonedDateTime withSecond(int i11) {
        return resolveLocal(this.dateTime.withSecond(i11));
    }

    public ZonedDateTime withYear(int i11) {
        return resolveLocal(this.dateTime.withYear(i11));
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        this.dateTime.writeExternal(dataOutput);
        this.offset.writeExternal(dataOutput);
        this.zone.write(dataOutput);
    }

    public static ZonedDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static ZonedDateTime of(LocalDateTime localDateTime, ZoneId zoneId) {
        return ofLocal(localDateTime, zoneId, null);
    }

    public static ZonedDateTime parse(CharSequence charSequence, org.threeten.bp.format.b bVar) {
        vk0.d.h(bVar, "formatter");
        return (ZonedDateTime) bVar.h(charSequence, FROM);
    }

    public boolean isSupported(i iVar) {
        return iVar instanceof ChronoUnit ? iVar.isDateBased() || iVar.isTimeBased() : iVar != null && iVar.isSupportedBy(this);
    }

    @Override // org.threeten.bp.chrono.d
    public LocalDate toLocalDate() {
        return this.dateTime.toLocalDate();
    }

    @Override // org.threeten.bp.chrono.d
    public LocalDateTime toLocalDateTime() {
        return this.dateTime;
    }

    @Override // org.threeten.bp.chrono.d
    public ZonedDateTime withEarlierOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(this.dateTime);
        if (transition != null && transition.isOverlap()) {
            ZoneOffset offsetBefore = transition.getOffsetBefore();
            if (!offsetBefore.equals(this.offset)) {
                return new ZonedDateTime(this.dateTime, offsetBefore, this.zone);
            }
        }
        return this;
    }

    @Override // org.threeten.bp.chrono.d
    public ZonedDateTime withLaterOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(toLocalDateTime());
        if (transition != null) {
            ZoneOffset offsetAfter = transition.getOffsetAfter();
            if (!offsetAfter.equals(this.offset)) {
                return new ZonedDateTime(this.dateTime, offsetAfter, this.zone);
            }
        }
        return this;
    }

    @Override // org.threeten.bp.chrono.d
    public ZonedDateTime withZoneSameInstant(ZoneId zoneId) {
        vk0.d.h(zoneId, "zone");
        return this.zone.equals(zoneId) ? this : create(this.dateTime.toEpochSecond(this.offset), this.dateTime.getNano(), zoneId);
    }

    @Override // org.threeten.bp.chrono.d
    public ZonedDateTime withZoneSameLocal(ZoneId zoneId) {
        vk0.d.h(zoneId, "zone");
        return this.zone.equals(zoneId) ? this : ofLocal(this.dateTime, zoneId, this.offset);
    }

    public static ZonedDateTime now(Clock clock) {
        vk0.d.h(clock, RtspHeaders.Values.CLOCK);
        return ofInstant(clock.instant(), clock.getZone());
    }

    public static ZonedDateTime of(int i11, int i12, int i13, int i14, int i15, int i16, int i17, ZoneId zoneId) {
        return ofLocal(LocalDateTime.of(i11, i12, i13, i14, i15, i16, i17), zoneId, null);
    }

    public static ZonedDateTime ofInstant(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        vk0.d.h(localDateTime, "localDateTime");
        vk0.d.h(zoneOffset, "offset");
        vk0.d.h(zoneId, "zone");
        return create(localDateTime.toEpochSecond(zoneOffset), localDateTime.getNano(), zoneId);
    }

    @Override // org.threeten.bp.chrono.d, vk0.b
    public ZonedDateTime minus(e eVar) {
        return (ZonedDateTime) eVar.subtractFrom(this);
    }

    @Override // org.threeten.bp.chrono.d, vk0.b
    public ZonedDateTime plus(e eVar) {
        return (ZonedDateTime) eVar.addTo(this);
    }

    @Override // org.threeten.bp.chrono.d, vk0.b, org.threeten.bp.temporal.a
    public ZonedDateTime with(c cVar) {
        if (cVar instanceof LocalDate) {
            return resolveLocal(LocalDateTime.of((LocalDate) cVar, this.dateTime.toLocalTime()));
        }
        if (cVar instanceof LocalTime) {
            return resolveLocal(LocalDateTime.of(this.dateTime.toLocalDate(), (LocalTime) cVar));
        }
        if (cVar instanceof LocalDateTime) {
            return resolveLocal((LocalDateTime) cVar);
        }
        if (cVar instanceof Instant) {
            Instant instant = (Instant) cVar;
            return create(instant.getEpochSecond(), instant.getNano(), this.zone);
        }
        if (cVar instanceof ZoneOffset) {
            return resolveOffset((ZoneOffset) cVar);
        }
        return (ZonedDateTime) cVar.adjustInto(this);
    }

    @Override // org.threeten.bp.chrono.d, vk0.b, org.threeten.bp.temporal.a
    public ZonedDateTime minus(long j11, i iVar) {
        return j11 == Long.MIN_VALUE ? plus(LocationRequestCompat.PASSIVE_INTERVAL, iVar).plus(1L, iVar) : plus(-j11, iVar);
    }

    @Override // org.threeten.bp.chrono.d, org.threeten.bp.temporal.a
    public ZonedDateTime plus(long j11, i iVar) {
        if (iVar instanceof ChronoUnit) {
            if (iVar.isDateBased()) {
                return resolveLocal(this.dateTime.plus(j11, iVar));
            }
            return resolveInstant(this.dateTime.plus(j11, iVar));
        }
        return (ZonedDateTime) iVar.addTo(this, j11);
    }

    @Override // org.threeten.bp.chrono.d, org.threeten.bp.temporal.a
    public ZonedDateTime with(f fVar, long j11) {
        if (fVar instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) fVar;
            int i11 = b.f85906a[chronoField.ordinal()];
            if (i11 == 1) {
                return create(j11, getNano(), this.zone);
            }
            if (i11 != 2) {
                return resolveLocal(this.dateTime.with(fVar, j11));
            }
            return resolveOffset(ZoneOffset.ofTotalSeconds(chronoField.checkValidIntValue(j11)));
        }
        return (ZonedDateTime) fVar.adjustInto(this, j11);
    }
}
