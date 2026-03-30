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
import org.threeten.bp.temporal.e;
import org.threeten.bp.temporal.f;
import org.threeten.bp.temporal.g;
import org.threeten.bp.temporal.h;
import org.threeten.bp.temporal.i;
import vk0.c;
import vk0.d;

/* JADX INFO: loaded from: classes8.dex */
public final class Instant extends c implements org.threeten.bp.temporal.a, org.threeten.bp.temporal.c, Comparable<Instant>, Serializable {
    private static final long MILLIS_PER_SEC = 1000;
    private static final int NANOS_PER_MILLI = 1000000;
    private static final int NANOS_PER_SECOND = 1000000000;
    private static final long serialVersionUID = -665713676816604388L;
    private final int nanos;
    private final long seconds;
    public static final Instant EPOCH = new Instant(0, 0);
    private static final long MIN_SECOND = -31557014167219200L;
    public static final Instant MIN = ofEpochSecond(MIN_SECOND, 0);
    private static final long MAX_SECOND = 31556889864403199L;
    public static final Instant MAX = ofEpochSecond(MAX_SECOND, 999999999);
    public static final h<Instant> FROM = new a();

    static class a implements h<Instant> {
        a() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Instant a(org.threeten.bp.temporal.b bVar) {
            return Instant.from(bVar);
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f85887b;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            f85887b = iArr;
            try {
                iArr[ChronoUnit.NANOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85887b[ChronoUnit.MICROS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85887b[ChronoUnit.MILLIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85887b[ChronoUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85887b[ChronoUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85887b[ChronoUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f85887b[ChronoUnit.HALF_DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f85887b[ChronoUnit.DAYS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[ChronoField.values().length];
            f85886a = iArr2;
            try {
                iArr2[ChronoField.NANO_OF_SECOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f85886a[ChronoField.MICRO_OF_SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f85886a[ChronoField.MILLI_OF_SECOND.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f85886a[ChronoField.INSTANT_SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private Instant(long j11, int i11) {
        this.seconds = j11;
        this.nanos = i11;
    }

    private static Instant create(long j11, int i11) {
        if ((((long) i11) | j11) == 0) {
            return EPOCH;
        }
        if (j11 < MIN_SECOND || j11 > MAX_SECOND) {
            throw new DateTimeException("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j11, i11);
    }

    public static Instant from(org.threeten.bp.temporal.b bVar) {
        try {
            return ofEpochSecond(bVar.getLong(ChronoField.INSTANT_SECONDS), bVar.get(ChronoField.NANO_OF_SECOND));
        } catch (DateTimeException e11) {
            throw new DateTimeException("Unable to obtain Instant from TemporalAccessor: " + bVar + ", type " + bVar.getClass().getName(), e11);
        }
    }

    private long nanosUntil(Instant instant) {
        return d.j(d.l(d.o(instant.seconds, this.seconds), NANOS_PER_SECOND), instant.nanos - this.nanos);
    }

    public static Instant now() {
        return Clock.systemUTC().instant();
    }

    public static Instant ofEpochMilli(long j11) {
        return create(d.d(j11, 1000L), d.f(j11, 1000) * 1000000);
    }

    public static Instant ofEpochSecond(long j11) {
        return create(j11, 0);
    }

    public static Instant parse(CharSequence charSequence) {
        return (Instant) org.threeten.bp.format.b.f85990t.h(charSequence, FROM);
    }

    static Instant readExternal(DataInput dataInput) throws IOException {
        return ofEpochSecond(dataInput.readLong(), dataInput.readInt());
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private long secondsUntil(Instant instant) {
        long jO = d.o(instant.seconds, this.seconds);
        long j11 = instant.nanos - this.nanos;
        return (jO <= 0 || j11 >= 0) ? (jO >= 0 || j11 <= 0) ? jO : jO + 1 : jO - 1;
    }

    private Object writeReplace() {
        return new Ser((byte) 2, this);
    }

    @Override // org.threeten.bp.temporal.c
    public org.threeten.bp.temporal.a adjustInto(org.threeten.bp.temporal.a aVar) {
        return aVar.with(ChronoField.INSTANT_SECONDS, this.seconds).with(ChronoField.NANO_OF_SECOND, this.nanos);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.ofInstant(this, zoneOffset);
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.ofInstant(this, zoneId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.seconds == instant.seconds && this.nanos == instant.nanos;
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public int get(f fVar) {
        if (!(fVar instanceof ChronoField)) {
            return range(fVar).checkValidIntValue(fVar.getFrom(this), fVar);
        }
        int i11 = b.f85886a[((ChronoField) fVar).ordinal()];
        if (i11 == 1) {
            return this.nanos;
        }
        if (i11 == 2) {
            return this.nanos / 1000;
        }
        if (i11 == 3) {
            return this.nanos / 1000000;
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + fVar);
    }

    public long getEpochSecond() {
        return this.seconds;
    }

    @Override // org.threeten.bp.temporal.b
    public long getLong(f fVar) {
        int i11;
        if (!(fVar instanceof ChronoField)) {
            return fVar.getFrom(this);
        }
        int i12 = b.f85886a[((ChronoField) fVar).ordinal()];
        if (i12 == 1) {
            i11 = this.nanos;
        } else if (i12 == 2) {
            i11 = this.nanos / 1000;
        } else {
            if (i12 != 3) {
                if (i12 == 4) {
                    return this.seconds;
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: " + fVar);
            }
            i11 = this.nanos / 1000000;
        }
        return i11;
    }

    public int getNano() {
        return this.nanos;
    }

    public int hashCode() {
        long j11 = this.seconds;
        return ((int) (j11 ^ (j11 >>> 32))) + (this.nanos * 51);
    }

    public boolean isAfter(Instant instant) {
        return compareTo(instant) > 0;
    }

    public boolean isBefore(Instant instant) {
        return compareTo(instant) < 0;
    }

    @Override // org.threeten.bp.temporal.b
    public boolean isSupported(f fVar) {
        return fVar instanceof ChronoField ? fVar == ChronoField.INSTANT_SECONDS || fVar == ChronoField.NANO_OF_SECOND || fVar == ChronoField.MICRO_OF_SECOND || fVar == ChronoField.MILLI_OF_SECOND : fVar != null && fVar.isSupportedBy(this);
    }

    public Instant minusMillis(long j11) {
        return j11 == Long.MIN_VALUE ? plusMillis(LocationRequestCompat.PASSIVE_INTERVAL).plusMillis(1L) : plusMillis(-j11);
    }

    public Instant minusNanos(long j11) {
        return j11 == Long.MIN_VALUE ? plusNanos(LocationRequestCompat.PASSIVE_INTERVAL).plusNanos(1L) : plusNanos(-j11);
    }

    public Instant minusSeconds(long j11) {
        return j11 == Long.MIN_VALUE ? plusSeconds(LocationRequestCompat.PASSIVE_INTERVAL).plusSeconds(1L) : plusSeconds(-j11);
    }

    public Instant plusMillis(long j11) {
        return plus(j11 / 1000, (j11 % 1000) * 1000000);
    }

    public Instant plusNanos(long j11) {
        return plus(0L, j11);
    }

    public Instant plusSeconds(long j11) {
        return plus(j11, 0L);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public <R> R query(h<R> hVar) {
        if (hVar == g.e()) {
            return (R) ChronoUnit.NANOS;
        }
        if (hVar == g.b() || hVar == g.c() || hVar == g.a() || hVar == g.g() || hVar == g.f() || hVar == g.d()) {
            return null;
        }
        return hVar.a(this);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public ValueRange range(f fVar) {
        return super.range(fVar);
    }

    public long toEpochMilli() {
        long j11 = this.seconds;
        return j11 >= 0 ? d.j(d.m(j11, 1000L), this.nanos / 1000000) : d.o(d.m(j11 + 1, 1000L), 1000 - ((long) (this.nanos / 1000000)));
    }

    public String toString() {
        return org.threeten.bp.format.b.f85990t.b(this);
    }

    public Instant truncatedTo(i iVar) {
        if (iVar == ChronoUnit.NANOS) {
            return this;
        }
        Duration duration = iVar.getDuration();
        if (duration.getSeconds() > 86400) {
            throw new DateTimeException("Unit is too large to be used for truncation");
        }
        long nanos = duration.toNanos();
        if (86400000000000L % nanos != 0) {
            throw new DateTimeException("Unit must divide into a standard day without remainder");
        }
        long j11 = ((this.seconds % 86400) * 1000000000) + ((long) this.nanos);
        return plusNanos((d.d(j11, nanos) * nanos) - j11);
    }

    @Override // org.threeten.bp.temporal.a
    public long until(org.threeten.bp.temporal.a aVar, i iVar) {
        Instant instantFrom = from(aVar);
        if (!(iVar instanceof ChronoUnit)) {
            return iVar.between(this, instantFrom);
        }
        switch (b.f85887b[((ChronoUnit) iVar).ordinal()]) {
            case 1:
                return nanosUntil(instantFrom);
            case 2:
                return nanosUntil(instantFrom) / 1000;
            case 3:
                return d.o(instantFrom.toEpochMilli(), toEpochMilli());
            case 4:
                return secondsUntil(instantFrom);
            case 5:
                return secondsUntil(instantFrom) / 60;
            case 6:
                return secondsUntil(instantFrom) / 3600;
            case 7:
                return secondsUntil(instantFrom) / 43200;
            case 8:
                return secondsUntil(instantFrom) / 86400;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + iVar);
        }
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeLong(this.seconds);
        dataOutput.writeInt(this.nanos);
    }

    public static Instant now(Clock clock) {
        d.h(clock, RtspHeaders.Values.CLOCK);
        return clock.instant();
    }

    public static Instant ofEpochSecond(long j11, long j12) {
        return create(d.j(j11, d.d(j12, 1000000000L)), d.f(j12, NANOS_PER_SECOND));
    }

    @Override // java.lang.Comparable
    public int compareTo(Instant instant) {
        int iB = d.b(this.seconds, instant.seconds);
        return iB != 0 ? iB : this.nanos - instant.nanos;
    }

    /* JADX INFO: renamed from: minus, reason: merged with bridge method [inline-methods] */
    public Instant m169minus(e eVar) {
        return (Instant) eVar.subtractFrom(this);
    }

    /* JADX INFO: renamed from: plus, reason: merged with bridge method [inline-methods] */
    public Instant m170plus(e eVar) {
        return (Instant) eVar.addTo(this);
    }

    @Override // org.threeten.bp.temporal.a
    public Instant with(org.threeten.bp.temporal.c cVar) {
        return (Instant) cVar.adjustInto(this);
    }

    public boolean isSupported(i iVar) {
        return iVar instanceof ChronoUnit ? iVar.isTimeBased() || iVar == ChronoUnit.DAYS : iVar != null && iVar.isSupportedBy(this);
    }

    @Override // org.threeten.bp.temporal.a
    public Instant minus(long j11, i iVar) {
        return j11 == Long.MIN_VALUE ? plus(LocationRequestCompat.PASSIVE_INTERVAL, iVar).plus(1L, iVar) : plus(-j11, iVar);
    }

    @Override // org.threeten.bp.temporal.a
    public Instant plus(long j11, i iVar) {
        if (iVar instanceof ChronoUnit) {
            switch (b.f85887b[((ChronoUnit) iVar).ordinal()]) {
                case 1:
                    return plusNanos(j11);
                case 2:
                    return plus(j11 / 1000000, (j11 % 1000000) * 1000);
                case 3:
                    return plusMillis(j11);
                case 4:
                    return plusSeconds(j11);
                case 5:
                    return plusSeconds(d.l(j11, 60));
                case 6:
                    return plusSeconds(d.l(j11, 3600));
                case 7:
                    return plusSeconds(d.l(j11, 43200));
                case 8:
                    return plusSeconds(d.l(j11, 86400));
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported unit: " + iVar);
            }
        }
        return (Instant) iVar.addTo(this, j11);
    }

    @Override // org.threeten.bp.temporal.a
    public Instant with(f fVar, long j11) {
        if (fVar instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) fVar;
            chronoField.checkValidValue(j11);
            int i11 = b.f85886a[chronoField.ordinal()];
            if (i11 == 1) {
                return j11 != ((long) this.nanos) ? create(this.seconds, (int) j11) : this;
            }
            if (i11 == 2) {
                int i12 = ((int) j11) * 1000;
                return i12 != this.nanos ? create(this.seconds, i12) : this;
            }
            if (i11 == 3) {
                int i13 = ((int) j11) * 1000000;
                return i13 != this.nanos ? create(this.seconds, i13) : this;
            }
            if (i11 == 4) {
                return j11 != this.seconds ? create(j11, this.nanos) : this;
            }
            throw new UnsupportedTemporalTypeException("Unsupported field: " + fVar);
        }
        return (Instant) fVar.adjustInto(this, j11);
    }

    private Instant plus(long j11, long j12) {
        if ((j11 | j12) == 0) {
            return this;
        }
        return ofEpochSecond(d.j(d.j(this.seconds, j11), j12 / 1000000000), ((long) this.nanos) + (j12 % 1000000000));
    }
}
