package org.threeten.bp;

import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.threeten.bp.format.DateTimeParseException;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.e;
import org.threeten.bp.temporal.i;
import vk0.d;

/* JADX INFO: loaded from: classes8.dex */
public final class Duration implements e, Comparable<Duration>, Serializable {
    private static final int NANOS_PER_MILLI = 1000000;
    private static final int NANOS_PER_SECOND = 1000000000;
    private static final long serialVersionUID = 3078945930695997490L;
    private final int nanos;
    private final long seconds;
    public static final Duration ZERO = new Duration(0, 0);
    private static final BigInteger BI_NANOS_PER_SECOND = BigInteger.valueOf(1000000000);
    private static final Pattern PATTERN = Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)D)?(T(?:([-+]?[0-9]+)H)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)(?:[.,]([0-9]{0,9}))?S)?)?", 2);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85885a;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            f85885a = iArr;
            try {
                iArr[ChronoUnit.NANOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85885a[ChronoUnit.MICROS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85885a[ChronoUnit.MILLIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85885a[ChronoUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private Duration(long j11, int i11) {
        this.seconds = j11;
        this.nanos = i11;
    }

    public static Duration between(org.threeten.bp.temporal.a aVar, org.threeten.bp.temporal.a aVar2) {
        ChronoUnit chronoUnit = ChronoUnit.SECONDS;
        long jUntil = aVar.until(aVar2, chronoUnit);
        ChronoField chronoField = ChronoField.NANO_OF_SECOND;
        long j11 = 0;
        if (aVar.isSupported(chronoField) && aVar2.isSupported(chronoField)) {
            try {
                long j12 = aVar.getLong(chronoField);
                long j13 = aVar2.getLong(chronoField) - j12;
                if (jUntil > 0 && j13 < 0) {
                    j13 += 1000000000;
                } else if (jUntil < 0 && j13 > 0) {
                    j13 -= 1000000000;
                } else if (jUntil == 0 && j13 != 0) {
                    try {
                        jUntil = aVar.until(aVar2.with(chronoField, j12), chronoUnit);
                    } catch (ArithmeticException | DateTimeException unused) {
                    }
                }
                j11 = j13;
            } catch (ArithmeticException | DateTimeException unused2) {
            }
        }
        return ofSeconds(jUntil, j11);
    }

    private static Duration create(boolean z11, long j11, long j12, long j13, long j14, int i11) {
        long j15 = d.j(j11, d.j(j12, d.j(j13, j14)));
        return z11 ? ofSeconds(j15, i11).negated() : ofSeconds(j15, i11);
    }

    public static Duration from(e eVar) {
        d.h(eVar, "amount");
        Duration durationPlus = ZERO;
        for (i iVar : eVar.getUnits()) {
            durationPlus = durationPlus.plus(eVar.get(iVar), iVar);
        }
        return durationPlus;
    }

    public static Duration of(long j11, i iVar) {
        return ZERO.plus(j11, iVar);
    }

    public static Duration ofDays(long j11) {
        return create(d.l(j11, 86400), 0);
    }

    public static Duration ofHours(long j11) {
        return create(d.l(j11, 3600), 0);
    }

    public static Duration ofMillis(long j11) {
        long j12 = j11 / 1000;
        int i11 = (int) (j11 % 1000);
        if (i11 < 0) {
            i11 += 1000;
            j12--;
        }
        return create(j12, i11 * 1000000);
    }

    public static Duration ofMinutes(long j11) {
        return create(d.l(j11, 60), 0);
    }

    public static Duration ofNanos(long j11) {
        long j12 = j11 / 1000000000;
        int i11 = (int) (j11 % 1000000000);
        if (i11 < 0) {
            i11 += NANOS_PER_SECOND;
            j12--;
        }
        return create(j12, i11);
    }

    public static Duration ofSeconds(long j11) {
        return create(j11, 0);
    }

    public static Duration parse(CharSequence charSequence) {
        d.h(charSequence, "text");
        Matcher matcher = PATTERN.matcher(charSequence);
        if (matcher.matches() && !ExifInterface.GPS_DIRECTION_TRUE.equals(matcher.group(3))) {
            boolean zEquals = "-".equals(matcher.group(1));
            String strGroup = matcher.group(2);
            String strGroup2 = matcher.group(4);
            String strGroup3 = matcher.group(5);
            String strGroup4 = matcher.group(6);
            String strGroup5 = matcher.group(7);
            if (strGroup != null || strGroup2 != null || strGroup3 != null || strGroup4 != null) {
                try {
                    return create(zEquals, parseNumber(charSequence, strGroup, 86400, "days"), parseNumber(charSequence, strGroup2, 3600, "hours"), parseNumber(charSequence, strGroup3, 60, "minutes"), parseNumber(charSequence, strGroup4, 1, "seconds"), parseFraction(charSequence, strGroup5, strGroup4 != null && strGroup4.charAt(0) == '-' ? -1 : 1));
                } catch (ArithmeticException e11) {
                    throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: overflow", charSequence, 0).initCause(e11));
                }
            }
        }
        throw new DateTimeParseException("Text cannot be parsed to a Duration", charSequence, 0);
    }

    private static int parseFraction(CharSequence charSequence, String str, int i11) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        try {
            return Integer.parseInt((str + "000000000").substring(0, 9)) * i11;
        } catch (ArithmeticException e11) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: fraction", charSequence, 0).initCause(e11));
        } catch (NumberFormatException e12) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: fraction", charSequence, 0).initCause(e12));
        }
    }

    private static long parseNumber(CharSequence charSequence, String str, int i11, String str2) {
        if (str == null) {
            return 0L;
        }
        try {
            if (str.startsWith("+")) {
                str = str.substring(1);
            }
            return d.l(Long.parseLong(str), i11);
        } catch (ArithmeticException e11) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: " + str2, charSequence, 0).initCause(e11));
        } catch (NumberFormatException e12) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: " + str2, charSequence, 0).initCause(e12));
        }
    }

    static Duration readExternal(DataInput dataInput) throws IOException {
        return ofSeconds(dataInput.readLong(), dataInput.readInt());
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private BigDecimal toSeconds() {
        return BigDecimal.valueOf(this.seconds).add(BigDecimal.valueOf(this.nanos, 9));
    }

    private Object writeReplace() {
        return new Ser((byte) 1, this);
    }

    public Duration abs() {
        return isNegative() ? negated() : this;
    }

    @Override // org.threeten.bp.temporal.e
    public org.threeten.bp.temporal.a addTo(org.threeten.bp.temporal.a aVar) {
        long j11 = this.seconds;
        if (j11 != 0) {
            aVar = aVar.plus(j11, ChronoUnit.SECONDS);
        }
        int i11 = this.nanos;
        return i11 != 0 ? aVar.plus(i11, ChronoUnit.NANOS) : aVar;
    }

    public Duration dividedBy(long j11) {
        if (j11 != 0) {
            return j11 == 1 ? this : create(toSeconds().divide(BigDecimal.valueOf(j11), RoundingMode.DOWN));
        }
        throw new ArithmeticException("Cannot divide by zero");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Duration)) {
            return false;
        }
        Duration duration = (Duration) obj;
        return this.seconds == duration.seconds && this.nanos == duration.nanos;
    }

    @Override // org.threeten.bp.temporal.e
    public long get(i iVar) {
        if (iVar == ChronoUnit.SECONDS) {
            return this.seconds;
        }
        if (iVar == ChronoUnit.NANOS) {
            return this.nanos;
        }
        throw new UnsupportedTemporalTypeException("Unsupported unit: " + iVar);
    }

    public int getNano() {
        return this.nanos;
    }

    public long getSeconds() {
        return this.seconds;
    }

    @Override // org.threeten.bp.temporal.e
    public List<i> getUnits() {
        return Collections.unmodifiableList(Arrays.asList(ChronoUnit.SECONDS, ChronoUnit.NANOS));
    }

    public int hashCode() {
        long j11 = this.seconds;
        return ((int) (j11 ^ (j11 >>> 32))) + (this.nanos * 51);
    }

    public boolean isNegative() {
        return this.seconds < 0;
    }

    public boolean isZero() {
        return (this.seconds | ((long) this.nanos)) == 0;
    }

    public Duration minus(Duration duration) {
        long seconds = duration.getSeconds();
        int nano = duration.getNano();
        return seconds == Long.MIN_VALUE ? plus(LocationRequestCompat.PASSIVE_INTERVAL, -nano).plus(1L, 0L) : plus(-seconds, -nano);
    }

    public Duration minusDays(long j11) {
        return j11 == Long.MIN_VALUE ? plusDays(LocationRequestCompat.PASSIVE_INTERVAL).plusDays(1L) : plusDays(-j11);
    }

    public Duration minusHours(long j11) {
        return j11 == Long.MIN_VALUE ? plusHours(LocationRequestCompat.PASSIVE_INTERVAL).plusHours(1L) : plusHours(-j11);
    }

    public Duration minusMillis(long j11) {
        return j11 == Long.MIN_VALUE ? plusMillis(LocationRequestCompat.PASSIVE_INTERVAL).plusMillis(1L) : plusMillis(-j11);
    }

    public Duration minusMinutes(long j11) {
        return j11 == Long.MIN_VALUE ? plusMinutes(LocationRequestCompat.PASSIVE_INTERVAL).plusMinutes(1L) : plusMinutes(-j11);
    }

    public Duration minusNanos(long j11) {
        return j11 == Long.MIN_VALUE ? plusNanos(LocationRequestCompat.PASSIVE_INTERVAL).plusNanos(1L) : plusNanos(-j11);
    }

    public Duration minusSeconds(long j11) {
        return j11 == Long.MIN_VALUE ? plusSeconds(LocationRequestCompat.PASSIVE_INTERVAL).plusSeconds(1L) : plusSeconds(-j11);
    }

    public Duration multipliedBy(long j11) {
        return j11 == 0 ? ZERO : j11 == 1 ? this : create(toSeconds().multiply(BigDecimal.valueOf(j11)));
    }

    public Duration negated() {
        return multipliedBy(-1L);
    }

    public Duration plus(Duration duration) {
        return plus(duration.getSeconds(), duration.getNano());
    }

    public Duration plusDays(long j11) {
        return plus(d.l(j11, 86400), 0L);
    }

    public Duration plusHours(long j11) {
        return plus(d.l(j11, 3600), 0L);
    }

    public Duration plusMillis(long j11) {
        return plus(j11 / 1000, (j11 % 1000) * 1000000);
    }

    public Duration plusMinutes(long j11) {
        return plus(d.l(j11, 60), 0L);
    }

    public Duration plusNanos(long j11) {
        return plus(0L, j11);
    }

    public Duration plusSeconds(long j11) {
        return plus(j11, 0L);
    }

    @Override // org.threeten.bp.temporal.e
    public org.threeten.bp.temporal.a subtractFrom(org.threeten.bp.temporal.a aVar) {
        long j11 = this.seconds;
        if (j11 != 0) {
            aVar = aVar.minus(j11, ChronoUnit.SECONDS);
        }
        int i11 = this.nanos;
        return i11 != 0 ? aVar.minus(i11, ChronoUnit.NANOS) : aVar;
    }

    public long toDays() {
        return this.seconds / 86400;
    }

    public long toHours() {
        return this.seconds / 3600;
    }

    public long toMillis() {
        return d.j(d.l(this.seconds, 1000), this.nanos / 1000000);
    }

    public long toMinutes() {
        return this.seconds / 60;
    }

    public long toNanos() {
        return d.j(d.l(this.seconds, NANOS_PER_SECOND), this.nanos);
    }

    public String toString() {
        if (this == ZERO) {
            return "PT0S";
        }
        long j11 = this.seconds;
        long j12 = j11 / 3600;
        int i11 = (int) ((j11 % 3600) / 60);
        int i12 = (int) (j11 % 60);
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("PT");
        if (j12 != 0) {
            sb2.append(j12);
            sb2.append('H');
        }
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('M');
        }
        if (i12 == 0 && this.nanos == 0 && sb2.length() > 2) {
            return sb2.toString();
        }
        if (i12 >= 0 || this.nanos <= 0) {
            sb2.append(i12);
        } else if (i12 == -1) {
            sb2.append("-0");
        } else {
            sb2.append(i12 + 1);
        }
        if (this.nanos > 0) {
            int length = sb2.length();
            if (i12 < 0) {
                sb2.append(2000000000 - this.nanos);
            } else {
                sb2.append(this.nanos + NANOS_PER_SECOND);
            }
            while (sb2.charAt(sb2.length() - 1) == '0') {
                sb2.setLength(sb2.length() - 1);
            }
            sb2.setCharAt(length, '.');
        }
        sb2.append('S');
        return sb2.toString();
    }

    public Duration withNanos(int i11) {
        ChronoField.NANO_OF_SECOND.checkValidIntValue(i11);
        return create(this.seconds, i11);
    }

    public Duration withSeconds(long j11) {
        return create(j11, this.nanos);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeLong(this.seconds);
        dataOutput.writeInt(this.nanos);
    }

    public static Duration ofSeconds(long j11, long j12) {
        return create(d.j(j11, d.d(j12, 1000000000L)), d.f(j12, NANOS_PER_SECOND));
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        int iB = d.b(this.seconds, duration.seconds);
        return iB != 0 ? iB : this.nanos - duration.nanos;
    }

    public Duration plus(long j11, i iVar) {
        d.h(iVar, "unit");
        if (iVar == ChronoUnit.DAYS) {
            return plus(d.l(j11, 86400), 0L);
        }
        if (iVar.isDurationEstimated()) {
            throw new DateTimeException("Unit must not have an estimated duration");
        }
        if (j11 == 0) {
            return this;
        }
        if (iVar instanceof ChronoUnit) {
            int i11 = a.f85885a[((ChronoUnit) iVar).ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? plusSeconds(d.m(iVar.getDuration().seconds, j11)) : plusSeconds(j11) : plusMillis(j11) : plusSeconds((j11 / 1000000000) * 1000).plusNanos((j11 % 1000000000) * 1000) : plusNanos(j11);
        }
        return plusSeconds(iVar.getDuration().multipliedBy(j11).getSeconds()).plusNanos(r7.getNano());
    }

    private static Duration create(long j11, int i11) {
        if ((((long) i11) | j11) == 0) {
            return ZERO;
        }
        return new Duration(j11, i11);
    }

    public Duration minus(long j11, i iVar) {
        return j11 == Long.MIN_VALUE ? plus(LocationRequestCompat.PASSIVE_INTERVAL, iVar).plus(1L, iVar) : plus(-j11, iVar);
    }

    private static Duration create(BigDecimal bigDecimal) {
        BigInteger bigIntegerExact = bigDecimal.movePointRight(9).toBigIntegerExact();
        BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerExact.divideAndRemainder(BI_NANOS_PER_SECOND);
        if (bigIntegerArrDivideAndRemainder[0].bitLength() <= 63) {
            return ofSeconds(bigIntegerArrDivideAndRemainder[0].longValue(), bigIntegerArrDivideAndRemainder[1].intValue());
        }
        throw new ArithmeticException("Exceeds capacity of Duration: " + bigIntegerExact);
    }

    private Duration plus(long j11, long j12) {
        if ((j11 | j12) == 0) {
            return this;
        }
        return ofSeconds(d.j(d.j(this.seconds, j11), j12 / 1000000000), ((long) this.nanos) + (j12 % 1000000000));
    }
}
