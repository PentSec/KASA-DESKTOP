package org.threeten.bp.chrono;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Calendar;
import org.threeten.bp.Clock;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.Period;
import org.threeten.bp.ZoneId;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;
import org.threeten.bp.temporal.i;

/* JADX INFO: loaded from: classes8.dex */
public final class JapaneseDate extends ChronoDateImpl<JapaneseDate> {
    static final LocalDate MIN_DATE = LocalDate.of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    private transient JapaneseEra era;
    private final LocalDate isoDate;
    private transient int yearOfEra;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85912a;

        static {
            int[] iArr = new int[ChronoField.values().length];
            f85912a = iArr;
            try {
                iArr[ChronoField.DAY_OF_YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85912a[ChronoField.YEAR_OF_ERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85912a[ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85912a[ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85912a[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85912a[ChronoField.ALIGNED_WEEK_OF_YEAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f85912a[ChronoField.ERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    JapaneseDate(LocalDate localDate) {
        if (localDate.isBefore(MIN_DATE)) {
            throw new DateTimeException("Minimum supported date is January 1st Meiji 6");
        }
        this.era = JapaneseEra.from(localDate);
        this.yearOfEra = localDate.getYear() - (r0.startDate().getYear() - 1);
        this.isoDate = localDate;
    }

    private ValueRange actualRange(int i11) {
        Calendar calendar = Calendar.getInstance(JapaneseChronology.LOCALE);
        calendar.set(0, this.era.getValue() + 2);
        calendar.set(this.yearOfEra, this.isoDate.getMonthValue() - 1, this.isoDate.getDayOfMonth());
        return ValueRange.of(calendar.getActualMinimum(i11), calendar.getActualMaximum(i11));
    }

    public static JapaneseDate from(org.threeten.bp.temporal.b bVar) {
        return JapaneseChronology.INSTANCE.date(bVar);
    }

    private long getDayOfYear() {
        return this.yearOfEra == 1 ? (this.isoDate.getDayOfYear() - this.era.startDate().getDayOfYear()) + 1 : this.isoDate.getDayOfYear();
    }

    public static JapaneseDate now() {
        return now(Clock.systemDefaultZone());
    }

    public static JapaneseDate of(JapaneseEra japaneseEra, int i11, int i12, int i13) {
        vk0.d.h(japaneseEra, "era");
        if (i11 < 1) {
            throw new DateTimeException("Invalid YearOfEra: " + i11);
        }
        LocalDate localDateStartDate = japaneseEra.startDate();
        LocalDate localDateEndDate = japaneseEra.endDate();
        LocalDate localDateOf = LocalDate.of((localDateStartDate.getYear() - 1) + i11, i12, i13);
        if (!localDateOf.isBefore(localDateStartDate) && !localDateOf.isAfter(localDateEndDate)) {
            return new JapaneseDate(japaneseEra, i11, localDateOf);
        }
        throw new DateTimeException("Requested date is outside bounds of era " + japaneseEra);
    }

    static JapaneseDate ofYearDay(JapaneseEra japaneseEra, int i11, int i12) {
        vk0.d.h(japaneseEra, "era");
        if (i11 < 1) {
            throw new DateTimeException("Invalid YearOfEra: " + i11);
        }
        LocalDate localDateStartDate = japaneseEra.startDate();
        LocalDate localDateEndDate = japaneseEra.endDate();
        if (i11 == 1 && (i12 = i12 + (localDateStartDate.getDayOfYear() - 1)) > localDateStartDate.lengthOfYear()) {
            throw new DateTimeException("DayOfYear exceeds maximum allowed in the first year of era " + japaneseEra);
        }
        LocalDate localDateOfYearDay = LocalDate.ofYearDay((localDateStartDate.getYear() - 1) + i11, i12);
        if (!localDateOfYearDay.isBefore(localDateStartDate) && !localDateOfYearDay.isAfter(localDateEndDate)) {
            return new JapaneseDate(japaneseEra, i11, localDateOfYearDay);
        }
        throw new DateTimeException("Requested date is outside bounds of era " + japaneseEra);
    }

    static org.threeten.bp.chrono.a readExternal(DataInput dataInput) throws IOException {
        return JapaneseChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.era = JapaneseEra.from(this.isoDate);
        this.yearOfEra = this.isoDate.getYear() - (r2.startDate().getYear() - 1);
    }

    private JapaneseDate withYear(JapaneseEra japaneseEra, int i11) {
        return with(this.isoDate.withYear(JapaneseChronology.INSTANCE.prolepticYear(japaneseEra, i11)));
    }

    private Object writeReplace() {
        return new Ser((byte) 1, this);
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, org.threeten.bp.chrono.a
    public final b<JapaneseDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    @Override // org.threeten.bp.chrono.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JapaneseDate) {
            return this.isoDate.equals(((JapaneseDate) obj).isoDate);
        }
        return false;
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, org.threeten.bp.temporal.b
    public long getLong(org.threeten.bp.temporal.f fVar) {
        if (!(fVar instanceof ChronoField)) {
            return fVar.getFrom(this);
        }
        switch (a.f85912a[((ChronoField) fVar).ordinal()]) {
            case 1:
                return getDayOfYear();
            case 2:
                return this.yearOfEra;
            case 3:
            case 4:
            case 5:
            case 6:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + fVar);
            case 7:
                return this.era.getValue();
            default:
                return this.isoDate.getLong(fVar);
        }
    }

    @Override // org.threeten.bp.chrono.a
    public int hashCode() {
        return getChronology().getId().hashCode() ^ this.isoDate.hashCode();
    }

    @Override // org.threeten.bp.chrono.a, org.threeten.bp.temporal.b
    public boolean isSupported(org.threeten.bp.temporal.f fVar) {
        if (fVar == ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH || fVar == ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR || fVar == ChronoField.ALIGNED_WEEK_OF_MONTH || fVar == ChronoField.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        return super.isSupported(fVar);
    }

    @Override // org.threeten.bp.chrono.a
    public int lengthOfMonth() {
        return this.isoDate.lengthOfMonth();
    }

    @Override // org.threeten.bp.chrono.a
    public int lengthOfYear() {
        Calendar calendar = Calendar.getInstance(JapaneseChronology.LOCALE);
        calendar.set(0, this.era.getValue() + 2);
        calendar.set(this.yearOfEra, this.isoDate.getMonthValue() - 1, this.isoDate.getDayOfMonth());
        return calendar.getActualMaximum(6);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public ValueRange range(org.threeten.bp.temporal.f fVar) {
        if (!(fVar instanceof ChronoField)) {
            return fVar.rangeRefinedBy(this);
        }
        if (isSupported(fVar)) {
            ChronoField chronoField = (ChronoField) fVar;
            int i11 = a.f85912a[chronoField.ordinal()];
            return i11 != 1 ? i11 != 2 ? getChronology().range(chronoField) : actualRange(1) : actualRange(6);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + fVar);
    }

    @Override // org.threeten.bp.chrono.a
    public long toEpochDay() {
        return this.isoDate.toEpochDay();
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, org.threeten.bp.temporal.a
    public /* bridge */ /* synthetic */ long until(org.threeten.bp.temporal.a aVar, i iVar) {
        return super.until(aVar, iVar);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(get(ChronoField.YEAR));
        dataOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        dataOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }

    public static JapaneseDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    @Override // org.threeten.bp.chrono.a
    public JapaneseChronology getChronology() {
        return JapaneseChronology.INSTANCE;
    }

    @Override // org.threeten.bp.chrono.a
    public JapaneseEra getEra() {
        return this.era;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.threeten.bp.chrono.ChronoDateImpl
    public JapaneseDate plusDays(long j11) {
        return with(this.isoDate.plusDays(j11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.threeten.bp.chrono.ChronoDateImpl
    public JapaneseDate plusMonths(long j11) {
        return with(this.isoDate.plusMonths(j11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.threeten.bp.chrono.ChronoDateImpl
    public JapaneseDate plusYears(long j11) {
        return with(this.isoDate.plusYears(j11));
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, org.threeten.bp.chrono.a
    public c until(org.threeten.bp.chrono.a aVar) {
        Period periodUntil = this.isoDate.until(aVar);
        return getChronology().period(periodUntil.getYears(), periodUntil.getMonths(), periodUntil.getDays());
    }

    public static JapaneseDate now(Clock clock) {
        return new JapaneseDate(LocalDate.now(clock));
    }

    private JapaneseDate withYear(int i11) {
        return withYear(getEra(), i11);
    }

    @Override // org.threeten.bp.chrono.a, vk0.b
    public JapaneseDate minus(org.threeten.bp.temporal.e eVar) {
        return (JapaneseDate) super.minus(eVar);
    }

    @Override // org.threeten.bp.chrono.a, vk0.b, org.threeten.bp.temporal.a
    public JapaneseDate with(org.threeten.bp.temporal.c cVar) {
        return (JapaneseDate) super.with(cVar);
    }

    @Override // org.threeten.bp.chrono.a, vk0.b, org.threeten.bp.temporal.a
    public JapaneseDate minus(long j11, i iVar) {
        return (JapaneseDate) super.minus(j11, iVar);
    }

    @Override // org.threeten.bp.chrono.a, vk0.b
    public JapaneseDate plus(org.threeten.bp.temporal.e eVar) {
        return (JapaneseDate) super.plus(eVar);
    }

    @Override // org.threeten.bp.chrono.a, org.threeten.bp.temporal.a
    public JapaneseDate with(org.threeten.bp.temporal.f fVar, long j11) {
        if (fVar instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) fVar;
            if (getLong(chronoField) == j11) {
                return this;
            }
            int[] iArr = a.f85912a;
            int i11 = iArr[chronoField.ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 7) {
                int iCheckValidIntValue = getChronology().range(chronoField).checkValidIntValue(j11, chronoField);
                int i12 = iArr[chronoField.ordinal()];
                if (i12 == 1) {
                    return with(this.isoDate.plusDays(((long) iCheckValidIntValue) - getDayOfYear()));
                }
                if (i12 == 2) {
                    return withYear(iCheckValidIntValue);
                }
                if (i12 == 7) {
                    return withYear(JapaneseEra.of(iCheckValidIntValue), this.yearOfEra);
                }
            }
            return with(this.isoDate.with(fVar, j11));
        }
        return (JapaneseDate) fVar.adjustInto(this, j11);
    }

    @Override // org.threeten.bp.chrono.ChronoDateImpl, org.threeten.bp.chrono.a, org.threeten.bp.temporal.a
    public JapaneseDate plus(long j11, i iVar) {
        return (JapaneseDate) super.plus(j11, iVar);
    }

    JapaneseDate(JapaneseEra japaneseEra, int i11, LocalDate localDate) {
        if (!localDate.isBefore(MIN_DATE)) {
            this.era = japaneseEra;
            this.yearOfEra = i11;
            this.isoDate = localDate;
            return;
        }
        throw new DateTimeException("Minimum supported date is January 1st Meiji 6");
    }

    public static JapaneseDate of(int i11, int i12, int i13) {
        return new JapaneseDate(LocalDate.of(i11, i12, i13));
    }

    private JapaneseDate with(LocalDate localDate) {
        return localDate.equals(this.isoDate) ? this : new JapaneseDate(localDate);
    }
}
