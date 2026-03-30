package org.threeten.bp;

import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.libtpmediastatistics.SSLClient;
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
import org.threeten.bp.temporal.e;
import org.threeten.bp.temporal.f;
import org.threeten.bp.temporal.g;
import org.threeten.bp.temporal.h;
import org.threeten.bp.temporal.i;
import vk0.c;
import vk0.d;

/* JADX INFO: loaded from: classes8.dex */
public final class LocalTime extends c implements org.threeten.bp.temporal.a, org.threeten.bp.temporal.c, Comparable<LocalTime>, Serializable {
    public static final h<LocalTime> FROM = new a();
    private static final LocalTime[] HOURS = new LocalTime[24];
    static final int HOURS_PER_DAY = 24;
    public static final LocalTime MAX;
    static final long MICROS_PER_DAY = 86400000000L;
    public static final LocalTime MIDNIGHT;
    static final long MILLIS_PER_DAY = 86400000;
    public static final LocalTime MIN;
    static final int MINUTES_PER_DAY = 1440;
    static final int MINUTES_PER_HOUR = 60;
    static final long NANOS_PER_DAY = 86400000000000L;
    static final long NANOS_PER_HOUR = 3600000000000L;
    static final long NANOS_PER_MINUTE = 60000000000L;
    static final long NANOS_PER_SECOND = 1000000000;
    public static final LocalTime NOON;
    static final int SECONDS_PER_DAY = 86400;
    static final int SECONDS_PER_HOUR = 3600;
    static final int SECONDS_PER_MINUTE = 60;
    private static final long serialVersionUID = 6414437269572265201L;
    private final byte hour;
    private final byte minute;
    private final int nano;
    private final byte second;

    static class a implements h<LocalTime> {
        a() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalTime a(org.threeten.bp.temporal.b bVar) {
            return LocalTime.from(bVar);
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f85892b;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            f85892b = iArr;
            try {
                iArr[ChronoUnit.NANOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85892b[ChronoUnit.MICROS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85892b[ChronoUnit.MILLIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85892b[ChronoUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85892b[ChronoUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85892b[ChronoUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f85892b[ChronoUnit.HALF_DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[ChronoField.values().length];
            f85891a = iArr2;
            try {
                iArr2[ChronoField.NANO_OF_SECOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f85891a[ChronoField.NANO_OF_DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f85891a[ChronoField.MICRO_OF_SECOND.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f85891a[ChronoField.MICRO_OF_DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f85891a[ChronoField.MILLI_OF_SECOND.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f85891a[ChronoField.MILLI_OF_DAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f85891a[ChronoField.SECOND_OF_MINUTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f85891a[ChronoField.SECOND_OF_DAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f85891a[ChronoField.MINUTE_OF_HOUR.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f85891a[ChronoField.MINUTE_OF_DAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f85891a[ChronoField.HOUR_OF_AMPM.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f85891a[ChronoField.CLOCK_HOUR_OF_AMPM.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f85891a[ChronoField.HOUR_OF_DAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f85891a[ChronoField.CLOCK_HOUR_OF_DAY.ordinal()] = 14;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f85891a[ChronoField.AMPM_OF_DAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    static {
        int i11 = 0;
        while (true) {
            LocalTime[] localTimeArr = HOURS;
            if (i11 >= localTimeArr.length) {
                LocalTime localTime = localTimeArr[0];
                MIDNIGHT = localTime;
                NOON = localTimeArr[12];
                MIN = localTime;
                MAX = new LocalTime(23, 59, 59, Year.MAX_VALUE);
                return;
            }
            localTimeArr[i11] = new LocalTime(i11, 0, 0, 0);
            i11++;
        }
    }

    private LocalTime(int i11, int i12, int i13, int i14) {
        this.hour = (byte) i11;
        this.minute = (byte) i12;
        this.second = (byte) i13;
        this.nano = i14;
    }

    private static LocalTime create(int i11, int i12, int i13, int i14) {
        return ((i12 | i13) | i14) == 0 ? HOURS[i11] : new LocalTime(i11, i12, i13, i14);
    }

    public static LocalTime from(org.threeten.bp.temporal.b bVar) {
        LocalTime localTime = (LocalTime) bVar.query(g.c());
        if (localTime != null) {
            return localTime;
        }
        throw new DateTimeException("Unable to obtain LocalTime from TemporalAccessor: " + bVar + ", type " + bVar.getClass().getName());
    }

    private int get0(f fVar) {
        switch (b.f85891a[((ChronoField) fVar).ordinal()]) {
            case 1:
                return this.nano;
            case 2:
                throw new DateTimeException("Field too large for an int: " + fVar);
            case 3:
                return this.nano / 1000;
            case 4:
                throw new DateTimeException("Field too large for an int: " + fVar);
            case 5:
                return this.nano / PlaybackException.CUSTOM_ERROR_CODE_BASE;
            case 6:
                return (int) (toNanoOfDay() / 1000000);
            case 7:
                return this.second;
            case 8:
                return toSecondOfDay();
            case 9:
                return this.minute;
            case 10:
                return (this.hour * 60) + this.minute;
            case 11:
                return this.hour % 12;
            case 12:
                int i11 = this.hour % 12;
                if (i11 % 12 == 0) {
                    return 12;
                }
                return i11;
            case 13:
                return this.hour;
            case 14:
                byte b11 = this.hour;
                if (b11 == 0) {
                    return 24;
                }
                return b11;
            case 15:
                return this.hour / 12;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + fVar);
        }
    }

    public static LocalTime now() {
        return now(Clock.systemDefaultZone());
    }

    public static LocalTime of(int i11, int i12) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i11);
        if (i12 == 0) {
            return HOURS[i11];
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i12);
        return new LocalTime(i11, i12, 0, 0);
    }

    public static LocalTime ofNanoOfDay(long j11) {
        ChronoField.NANO_OF_DAY.checkValidValue(j11);
        int i11 = (int) (j11 / NANOS_PER_HOUR);
        long j12 = j11 - (((long) i11) * NANOS_PER_HOUR);
        int i12 = (int) (j12 / NANOS_PER_MINUTE);
        long j13 = j12 - (((long) i12) * NANOS_PER_MINUTE);
        int i13 = (int) (j13 / NANOS_PER_SECOND);
        return create(i11, i12, i13, (int) (j13 - (((long) i13) * NANOS_PER_SECOND)));
    }

    public static LocalTime ofSecondOfDay(long j11) {
        ChronoField.SECOND_OF_DAY.checkValidValue(j11);
        int i11 = (int) (j11 / 3600);
        long j12 = j11 - ((long) (i11 * SECONDS_PER_HOUR));
        int i12 = (int) (j12 / 60);
        return create(i11, i12, (int) (j12 - ((long) (i12 * 60))), 0);
    }

    public static LocalTime parse(CharSequence charSequence) {
        return parse(charSequence, org.threeten.bp.format.b.f85981k);
    }

    static LocalTime readExternal(DataInput dataInput) throws IOException {
        int i11;
        int i12;
        int i13 = dataInput.readByte();
        int i14 = 0;
        if (i13 < 0) {
            i13 = ~i13;
            i11 = 0;
            i12 = 0;
        } else {
            byte b11 = dataInput.readByte();
            if (b11 < 0) {
                int i15 = ~b11;
                i12 = 0;
                i14 = i15;
                i11 = 0;
            } else {
                byte b12 = dataInput.readByte();
                if (b12 < 0) {
                    i11 = ~b12;
                } else {
                    i14 = dataInput.readInt();
                    i11 = b12;
                }
                i12 = i14;
                i14 = b11;
            }
        }
        return of(i13, i14, i11, i12);
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 5, this);
    }

    @Override // org.threeten.bp.temporal.c
    public org.threeten.bp.temporal.a adjustInto(org.threeten.bp.temporal.a aVar) {
        return aVar.with(ChronoField.NANO_OF_DAY, toNanoOfDay());
    }

    public LocalDateTime atDate(LocalDate localDate) {
        return LocalDateTime.of(localDate, this);
    }

    public OffsetTime atOffset(ZoneOffset zoneOffset) {
        return OffsetTime.of(this, zoneOffset);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalTime)) {
            return false;
        }
        LocalTime localTime = (LocalTime) obj;
        return this.hour == localTime.hour && this.minute == localTime.minute && this.second == localTime.second && this.nano == localTime.nano;
    }

    public String format(org.threeten.bp.format.b bVar) {
        d.h(bVar, "formatter");
        return bVar.b(this);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public int get(f fVar) {
        return fVar instanceof ChronoField ? get0(fVar) : super.get(fVar);
    }

    public int getHour() {
        return this.hour;
    }

    @Override // org.threeten.bp.temporal.b
    public long getLong(f fVar) {
        return fVar instanceof ChronoField ? fVar == ChronoField.NANO_OF_DAY ? toNanoOfDay() : fVar == ChronoField.MICRO_OF_DAY ? toNanoOfDay() / 1000 : get0(fVar) : fVar.getFrom(this);
    }

    public int getMinute() {
        return this.minute;
    }

    public int getNano() {
        return this.nano;
    }

    public int getSecond() {
        return this.second;
    }

    public int hashCode() {
        long nanoOfDay = toNanoOfDay();
        return (int) (nanoOfDay ^ (nanoOfDay >>> 32));
    }

    public boolean isAfter(LocalTime localTime) {
        return compareTo(localTime) > 0;
    }

    public boolean isBefore(LocalTime localTime) {
        return compareTo(localTime) < 0;
    }

    @Override // org.threeten.bp.temporal.b
    public boolean isSupported(f fVar) {
        return fVar instanceof ChronoField ? fVar.isTimeBased() : fVar != null && fVar.isSupportedBy(this);
    }

    public LocalTime minusHours(long j11) {
        return plusHours(-(j11 % 24));
    }

    public LocalTime minusMinutes(long j11) {
        return plusMinutes(-(j11 % 1440));
    }

    public LocalTime minusNanos(long j11) {
        return plusNanos(-(j11 % NANOS_PER_DAY));
    }

    public LocalTime minusSeconds(long j11) {
        return plusSeconds(-(j11 % 86400));
    }

    public LocalTime plusHours(long j11) {
        return j11 == 0 ? this : create(((((int) (j11 % 24)) + this.hour) + 24) % 24, this.minute, this.second, this.nano);
    }

    public LocalTime plusMinutes(long j11) {
        if (j11 == 0) {
            return this;
        }
        int i11 = (this.hour * 60) + this.minute;
        int i12 = ((((int) (j11 % 1440)) + i11) + MINUTES_PER_DAY) % MINUTES_PER_DAY;
        return i11 == i12 ? this : create(i12 / 60, i12 % 60, this.second, this.nano);
    }

    public LocalTime plusNanos(long j11) {
        if (j11 == 0) {
            return this;
        }
        long nanoOfDay = toNanoOfDay();
        long j12 = (((j11 % NANOS_PER_DAY) + nanoOfDay) + NANOS_PER_DAY) % NANOS_PER_DAY;
        return nanoOfDay == j12 ? this : create((int) (j12 / NANOS_PER_HOUR), (int) ((j12 / NANOS_PER_MINUTE) % 60), (int) ((j12 / NANOS_PER_SECOND) % 60), (int) (j12 % NANOS_PER_SECOND));
    }

    public LocalTime plusSeconds(long j11) {
        if (j11 == 0) {
            return this;
        }
        int i11 = (this.hour * 3600) + (this.minute * 60) + this.second;
        int i12 = ((((int) (j11 % 86400)) + i11) + SECONDS_PER_DAY) % SECONDS_PER_DAY;
        return i11 == i12 ? this : create(i12 / SECONDS_PER_HOUR, (i12 / 60) % 60, i12 % 60, this.nano);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vk0.c, org.threeten.bp.temporal.b
    public <R> R query(h<R> hVar) {
        if (hVar == g.e()) {
            return (R) ChronoUnit.NANOS;
        }
        if (hVar == g.c()) {
            return this;
        }
        if (hVar == g.a() || hVar == g.g() || hVar == g.f() || hVar == g.d() || hVar == g.b()) {
            return null;
        }
        return hVar.a(this);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public ValueRange range(f fVar) {
        return super.range(fVar);
    }

    public long toNanoOfDay() {
        return (((long) this.hour) * NANOS_PER_HOUR) + (((long) this.minute) * NANOS_PER_MINUTE) + (((long) this.second) * NANOS_PER_SECOND) + ((long) this.nano);
    }

    public int toSecondOfDay() {
        return (this.hour * 3600) + (this.minute * 60) + this.second;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(18);
        byte b11 = this.hour;
        byte b12 = this.minute;
        byte b13 = this.second;
        int i11 = this.nano;
        sb2.append(b11 < 10 ? "0" : "");
        sb2.append((int) b11);
        sb2.append(b12 < 10 ? ":0" : SSLClient.COLON);
        sb2.append((int) b12);
        if (b13 > 0 || i11 > 0) {
            sb2.append(b13 >= 10 ? SSLClient.COLON : ":0");
            sb2.append((int) b13);
            if (i11 > 0) {
                sb2.append('.');
                if (i11 % PlaybackException.CUSTOM_ERROR_CODE_BASE == 0) {
                    sb2.append(Integer.toString((i11 / PlaybackException.CUSTOM_ERROR_CODE_BASE) + 1000).substring(1));
                } else if (i11 % 1000 == 0) {
                    sb2.append(Integer.toString((i11 / 1000) + PlaybackException.CUSTOM_ERROR_CODE_BASE).substring(1));
                } else {
                    sb2.append(Integer.toString(i11 + 1000000000).substring(1));
                }
            }
        }
        return sb2.toString();
    }

    public LocalTime truncatedTo(i iVar) {
        if (iVar == ChronoUnit.NANOS) {
            return this;
        }
        Duration duration = iVar.getDuration();
        if (duration.getSeconds() > 86400) {
            throw new DateTimeException("Unit is too large to be used for truncation");
        }
        long nanos = duration.toNanos();
        if (NANOS_PER_DAY % nanos == 0) {
            return ofNanoOfDay((toNanoOfDay() / nanos) * nanos);
        }
        throw new DateTimeException("Unit must divide into a standard day without remainder");
    }

    @Override // org.threeten.bp.temporal.a
    public long until(org.threeten.bp.temporal.a aVar, i iVar) {
        LocalTime localTimeFrom = from(aVar);
        if (!(iVar instanceof ChronoUnit)) {
            return iVar.between(this, localTimeFrom);
        }
        long nanoOfDay = localTimeFrom.toNanoOfDay() - toNanoOfDay();
        switch (b.f85892b[((ChronoUnit) iVar).ordinal()]) {
            case 1:
                return nanoOfDay;
            case 2:
                return nanoOfDay / 1000;
            case 3:
                return nanoOfDay / 1000000;
            case 4:
                return nanoOfDay / NANOS_PER_SECOND;
            case 5:
                return nanoOfDay / NANOS_PER_MINUTE;
            case 6:
                return nanoOfDay / NANOS_PER_HOUR;
            case 7:
                return nanoOfDay / 43200000000000L;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + iVar);
        }
    }

    public LocalTime withHour(int i11) {
        if (this.hour == i11) {
            return this;
        }
        ChronoField.HOUR_OF_DAY.checkValidValue(i11);
        return create(i11, this.minute, this.second, this.nano);
    }

    public LocalTime withMinute(int i11) {
        if (this.minute == i11) {
            return this;
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i11);
        return create(this.hour, i11, this.second, this.nano);
    }

    public LocalTime withNano(int i11) {
        if (this.nano == i11) {
            return this;
        }
        ChronoField.NANO_OF_SECOND.checkValidValue(i11);
        return create(this.hour, this.minute, this.second, i11);
    }

    public LocalTime withSecond(int i11) {
        if (this.second == i11) {
            return this;
        }
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i11);
        return create(this.hour, this.minute, i11, this.nano);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        if (this.nano != 0) {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(this.minute);
            dataOutput.writeByte(this.second);
            dataOutput.writeInt(this.nano);
            return;
        }
        if (this.second != 0) {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(this.minute);
            dataOutput.writeByte(~this.second);
        } else if (this.minute == 0) {
            dataOutput.writeByte(~this.hour);
        } else {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(~this.minute);
        }
    }

    public static LocalTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static LocalTime parse(CharSequence charSequence, org.threeten.bp.format.b bVar) {
        d.h(bVar, "formatter");
        return (LocalTime) bVar.h(charSequence, FROM);
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalTime localTime) {
        int iA = d.a(this.hour, localTime.hour);
        if (iA != 0) {
            return iA;
        }
        int iA2 = d.a(this.minute, localTime.minute);
        if (iA2 != 0) {
            return iA2;
        }
        int iA3 = d.a(this.second, localTime.second);
        return iA3 == 0 ? d.a(this.nano, localTime.nano) : iA3;
    }

    public static LocalTime now(Clock clock) {
        d.h(clock, RtspHeaders.Values.CLOCK);
        Instant instant = clock.instant();
        long epochSecond = ((instant.getEpochSecond() % 86400) + ((long) clock.getZone().getRules().getOffset(instant).getTotalSeconds())) % 86400;
        if (epochSecond < 0) {
            epochSecond += 86400;
        }
        return ofSecondOfDay(epochSecond, instant.getNano());
    }

    /* JADX INFO: renamed from: minus, reason: merged with bridge method [inline-methods] */
    public LocalTime m171minus(e eVar) {
        return (LocalTime) eVar.subtractFrom(this);
    }

    /* JADX INFO: renamed from: plus, reason: merged with bridge method [inline-methods] */
    public LocalTime m172plus(e eVar) {
        return (LocalTime) eVar.addTo(this);
    }

    @Override // org.threeten.bp.temporal.a
    public LocalTime with(org.threeten.bp.temporal.c cVar) {
        if (cVar instanceof LocalTime) {
            return (LocalTime) cVar;
        }
        return (LocalTime) cVar.adjustInto(this);
    }

    public boolean isSupported(i iVar) {
        if (iVar instanceof ChronoUnit) {
            return iVar.isTimeBased();
        }
        return iVar != null && iVar.isSupportedBy(this);
    }

    @Override // org.threeten.bp.temporal.a
    public LocalTime minus(long j11, i iVar) {
        return j11 == Long.MIN_VALUE ? plus(LocationRequestCompat.PASSIVE_INTERVAL, iVar).plus(1L, iVar) : plus(-j11, iVar);
    }

    @Override // org.threeten.bp.temporal.a
    public LocalTime plus(long j11, i iVar) {
        if (iVar instanceof ChronoUnit) {
            switch (b.f85892b[((ChronoUnit) iVar).ordinal()]) {
                case 1:
                    return plusNanos(j11);
                case 2:
                    return plusNanos((j11 % MICROS_PER_DAY) * 1000);
                case 3:
                    return plusNanos((j11 % MILLIS_PER_DAY) * 1000000);
                case 4:
                    return plusSeconds(j11);
                case 5:
                    return plusMinutes(j11);
                case 6:
                    return plusHours(j11);
                case 7:
                    return plusHours((j11 % 2) * 12);
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported unit: " + iVar);
            }
        }
        return (LocalTime) iVar.addTo(this, j11);
    }

    public static LocalTime of(int i11, int i12, int i13) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i11);
        if ((i12 | i13) == 0) {
            return HOURS[i11];
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i12);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i13);
        return new LocalTime(i11, i12, i13, 0);
    }

    static LocalTime ofSecondOfDay(long j11, int i11) {
        ChronoField.SECOND_OF_DAY.checkValidValue(j11);
        ChronoField.NANO_OF_SECOND.checkValidValue(i11);
        int i12 = (int) (j11 / 3600);
        long j12 = j11 - ((long) (i12 * SECONDS_PER_HOUR));
        int i13 = (int) (j12 / 60);
        return create(i12, i13, (int) (j12 - ((long) (i13 * 60))), i11);
    }

    @Override // org.threeten.bp.temporal.a
    public LocalTime with(f fVar, long j11) {
        if (fVar instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) fVar;
            chronoField.checkValidValue(j11);
            switch (b.f85891a[chronoField.ordinal()]) {
                case 1:
                    return withNano((int) j11);
                case 2:
                    return ofNanoOfDay(j11);
                case 3:
                    return withNano(((int) j11) * 1000);
                case 4:
                    return ofNanoOfDay(j11 * 1000);
                case 5:
                    return withNano(((int) j11) * PlaybackException.CUSTOM_ERROR_CODE_BASE);
                case 6:
                    return ofNanoOfDay(j11 * 1000000);
                case 7:
                    return withSecond((int) j11);
                case 8:
                    return plusSeconds(j11 - ((long) toSecondOfDay()));
                case 9:
                    return withMinute((int) j11);
                case 10:
                    return plusMinutes(j11 - ((long) ((this.hour * 60) + this.minute)));
                case 11:
                    return plusHours(j11 - ((long) (this.hour % 12)));
                case 12:
                    if (j11 == 12) {
                        j11 = 0;
                    }
                    return plusHours(j11 - ((long) (this.hour % 12)));
                case 13:
                    return withHour((int) j11);
                case 14:
                    if (j11 == 24) {
                        j11 = 0;
                    }
                    return withHour((int) j11);
                case 15:
                    return plusHours((j11 - ((long) (this.hour / 12))) * 12);
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported field: " + fVar);
            }
        }
        return (LocalTime) fVar.adjustInto(this, j11);
    }

    public static LocalTime of(int i11, int i12, int i13, int i14) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i11);
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i12);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i13);
        ChronoField.NANO_OF_SECOND.checkValidValue(i14);
        return create(i11, i12, i13, i14);
    }
}
