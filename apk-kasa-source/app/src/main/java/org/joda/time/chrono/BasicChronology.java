package org.joda.time.chrono;

import androidx.core.location.LocationRequestCompat;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.chrono.AssembledChronology;
import org.joda.time.field.MillisDurationField;
import org.joda.time.field.PreciseDurationField;

/* JADX INFO: loaded from: classes8.dex */
abstract class BasicChronology extends AssembledChronology {
    private static final int CACHE_MASK = 1023;
    private static final int CACHE_SIZE = 1024;
    private static final org.joda.time.b cClockhourOfDayField;
    private static final org.joda.time.b cClockhourOfHalfdayField;
    private static final org.joda.time.d cDaysField;
    private static final org.joda.time.b cHalfdayOfDayField;
    private static final org.joda.time.d cHalfdaysField;
    private static final org.joda.time.b cHourOfDayField;
    private static final org.joda.time.b cHourOfHalfdayField;
    private static final org.joda.time.d cHoursField;
    private static final org.joda.time.d cMillisField;
    private static final org.joda.time.b cMillisOfDayField;
    private static final org.joda.time.b cMillisOfSecondField;
    private static final org.joda.time.b cMinuteOfDayField;
    private static final org.joda.time.b cMinuteOfHourField;
    private static final org.joda.time.d cMinutesField;
    private static final org.joda.time.b cSecondOfDayField;
    private static final org.joda.time.b cSecondOfMinuteField;
    private static final org.joda.time.d cSecondsField;
    private static final org.joda.time.d cWeeksField;
    private static final long serialVersionUID = 8283225332206808863L;
    private final int iMinDaysInFirstWeek;
    private final transient b[] iYearInfoCache;

    private static class a extends org.joda.time.field.g {
        a() {
            super(DateTimeFieldType.halfdayOfDay(), BasicChronology.cHalfdaysField, BasicChronology.cDaysField);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsText(int i11, Locale locale) {
            return k.h(locale).p(i11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumTextLength(Locale locale) {
            return k.h(locale).l();
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long set(long j11, String str, Locale locale) {
            return set(j11, k.h(locale).o(str));
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f85548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f85549b;

        b(int i11, long j11) {
            this.f85548a = i11;
            this.f85549b = j11;
        }
    }

    static {
        org.joda.time.d dVar = MillisDurationField.INSTANCE;
        cMillisField = dVar;
        PreciseDurationField preciseDurationField = new PreciseDurationField(DurationFieldType.seconds(), 1000L);
        cSecondsField = preciseDurationField;
        PreciseDurationField preciseDurationField2 = new PreciseDurationField(DurationFieldType.minutes(), 60000L);
        cMinutesField = preciseDurationField2;
        PreciseDurationField preciseDurationField3 = new PreciseDurationField(DurationFieldType.hours(), 3600000L);
        cHoursField = preciseDurationField3;
        PreciseDurationField preciseDurationField4 = new PreciseDurationField(DurationFieldType.halfdays(), 43200000L);
        cHalfdaysField = preciseDurationField4;
        PreciseDurationField preciseDurationField5 = new PreciseDurationField(DurationFieldType.days(), 86400000L);
        cDaysField = preciseDurationField5;
        cWeeksField = new PreciseDurationField(DurationFieldType.weeks(), 604800000L);
        cMillisOfSecondField = new org.joda.time.field.g(DateTimeFieldType.millisOfSecond(), dVar, preciseDurationField);
        cMillisOfDayField = new org.joda.time.field.g(DateTimeFieldType.millisOfDay(), dVar, preciseDurationField5);
        cSecondOfMinuteField = new org.joda.time.field.g(DateTimeFieldType.secondOfMinute(), preciseDurationField, preciseDurationField2);
        cSecondOfDayField = new org.joda.time.field.g(DateTimeFieldType.secondOfDay(), preciseDurationField, preciseDurationField5);
        cMinuteOfHourField = new org.joda.time.field.g(DateTimeFieldType.minuteOfHour(), preciseDurationField2, preciseDurationField3);
        cMinuteOfDayField = new org.joda.time.field.g(DateTimeFieldType.minuteOfDay(), preciseDurationField2, preciseDurationField5);
        org.joda.time.field.g gVar = new org.joda.time.field.g(DateTimeFieldType.hourOfDay(), preciseDurationField3, preciseDurationField5);
        cHourOfDayField = gVar;
        org.joda.time.field.g gVar2 = new org.joda.time.field.g(DateTimeFieldType.hourOfHalfday(), preciseDurationField3, preciseDurationField4);
        cHourOfHalfdayField = gVar2;
        cClockhourOfDayField = new org.joda.time.field.j(gVar, DateTimeFieldType.clockhourOfDay());
        cClockhourOfHalfdayField = new org.joda.time.field.j(gVar2, DateTimeFieldType.clockhourOfHalfday());
        cHalfdayOfDayField = new a();
    }

    BasicChronology(org.joda.time.a aVar, Object obj, int i11) {
        super(aVar, obj);
        this.iYearInfoCache = new b[1024];
        if (i11 >= 1 && i11 <= 7) {
            this.iMinDaysInFirstWeek = i11;
            return;
        }
        throw new IllegalArgumentException("Invalid min days in first week: " + i11);
    }

    private long getDateTimeMillis0(int i11, int i12, int i13, int i14) {
        long dateMidnightMillis = getDateMidnightMillis(i11, i12, i13);
        if (dateMidnightMillis == Long.MIN_VALUE) {
            dateMidnightMillis = getDateMidnightMillis(i11, i12, i13 + 1);
            i14 -= 86400000;
        }
        long j11 = ((long) i14) + dateMidnightMillis;
        if (j11 < 0 && dateMidnightMillis > 0) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        if (j11 <= 0 || dateMidnightMillis >= 0) {
            return j11;
        }
        return Long.MIN_VALUE;
    }

    private b getYearInfo(int i11) {
        b[] bVarArr = this.iYearInfoCache;
        int i12 = i11 & CACHE_MASK;
        b bVar = bVarArr[i12];
        if (bVar != null && bVar.f85548a == i11) {
            return bVar;
        }
        b bVar2 = new b(i11, calculateFirstDayOfYearMillis(i11));
        this.iYearInfoCache[i12] = bVar2;
        return bVar2;
    }

    @Override // org.joda.time.chrono.AssembledChronology
    protected void assemble(AssembledChronology.a aVar) {
        aVar.f85522a = cMillisField;
        aVar.f85523b = cSecondsField;
        aVar.f85524c = cMinutesField;
        aVar.f85525d = cHoursField;
        aVar.f85526e = cHalfdaysField;
        aVar.f85527f = cDaysField;
        aVar.f85528g = cWeeksField;
        aVar.f85534m = cMillisOfSecondField;
        aVar.f85535n = cMillisOfDayField;
        aVar.f85536o = cSecondOfMinuteField;
        aVar.f85537p = cSecondOfDayField;
        aVar.f85538q = cMinuteOfHourField;
        aVar.f85539r = cMinuteOfDayField;
        aVar.f85540s = cHourOfDayField;
        aVar.f85542u = cHourOfHalfdayField;
        aVar.f85541t = cClockhourOfDayField;
        aVar.f85543v = cClockhourOfHalfdayField;
        aVar.f85544w = cHalfdayOfDayField;
        g gVar = new g(this);
        aVar.E = gVar;
        m mVar = new m(gVar, this);
        aVar.F = mVar;
        org.joda.time.field.d dVar = new org.joda.time.field.d(new org.joda.time.field.f(mVar, 99), DateTimeFieldType.centuryOfEra(), 100);
        aVar.H = dVar;
        aVar.f85532k = dVar.getDurationField();
        aVar.G = new org.joda.time.field.f(new org.joda.time.field.i((org.joda.time.field.d) aVar.H), DateTimeFieldType.yearOfCentury(), 1);
        aVar.I = new j(this);
        aVar.f85545x = new i(this, aVar.f85527f);
        aVar.f85546y = new org.joda.time.chrono.a(this, aVar.f85527f);
        aVar.f85547z = new org.joda.time.chrono.b(this, aVar.f85527f);
        aVar.D = new l(this);
        aVar.B = new f(this);
        aVar.A = new e(this, aVar.f85528g);
        aVar.C = new org.joda.time.field.f(new org.joda.time.field.i(aVar.B, aVar.f85532k, DateTimeFieldType.weekyearOfCentury(), 100), DateTimeFieldType.weekyearOfCentury(), 1);
        aVar.f85531j = aVar.E.getDurationField();
        aVar.f85530i = aVar.D.getDurationField();
        aVar.f85529h = aVar.B.getDurationField();
    }

    abstract long calculateFirstDayOfYearMillis(int i11);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BasicChronology basicChronology = (BasicChronology) obj;
        return getMinimumDaysInFirstWeek() == basicChronology.getMinimumDaysInFirstWeek() && getZone().equals(basicChronology.getZone());
    }

    abstract long getApproxMillisAtEpochDividedByTwo();

    abstract long getAverageMillisPerMonth();

    abstract long getAverageMillisPerYear();

    abstract long getAverageMillisPerYearDividedByTwo();

    long getDateMidnightMillis(int i11, int i12, int i13) {
        org.joda.time.field.e.o(DateTimeFieldType.year(), i11, getMinYear() - 1, getMaxYear() + 1);
        org.joda.time.field.e.o(DateTimeFieldType.monthOfYear(), i12, 1, getMaxMonth(i11));
        int daysInYearMonth = getDaysInYearMonth(i11, i12);
        if (i13 >= 1 && i13 <= daysInYearMonth) {
            long yearMonthDayMillis = getYearMonthDayMillis(i11, i12, i13);
            if (yearMonthDayMillis < 0 && i11 == getMaxYear() + 1) {
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }
            if (yearMonthDayMillis <= 0 || i11 != getMinYear() - 1) {
                return yearMonthDayMillis;
            }
            return Long.MIN_VALUE;
        }
        throw new IllegalFieldValueException(DateTimeFieldType.dayOfMonth(), Integer.valueOf(i13), 1, Integer.valueOf(daysInYearMonth), "year: " + i11 + " month: " + i12);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        org.joda.time.a base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i11, i12, i13, i14);
        }
        org.joda.time.field.e.o(DateTimeFieldType.millisOfDay(), i14, 0, 86399999);
        return getDateTimeMillis0(i11, i12, i13, i14);
    }

    int getDayOfMonth(long j11) {
        int year = getYear(j11);
        return getDayOfMonth(j11, year, getMonthOfYear(j11, year));
    }

    int getDayOfWeek(long j11) {
        long j12;
        if (j11 >= 0) {
            j12 = j11 / 86400000;
        } else {
            j12 = (j11 - 86399999) / 86400000;
            if (j12 < -3) {
                return ((int) ((j12 + 4) % 7)) + 7;
            }
        }
        return ((int) ((j12 + 3) % 7)) + 1;
    }

    int getDayOfYear(long j11) {
        return getDayOfYear(j11, getYear(j11));
    }

    int getDaysInMonthMax() {
        return 31;
    }

    abstract int getDaysInMonthMax(int i11);

    int getDaysInMonthMaxForSet(long j11, int i11) {
        return getDaysInMonthMax(j11);
    }

    int getDaysInYear(int i11) {
        return isLeapYear(i11) ? 366 : 365;
    }

    int getDaysInYearMax() {
        return 366;
    }

    abstract int getDaysInYearMonth(int i11, int i12);

    long getFirstWeekOfYearMillis(int i11) {
        long yearMillis = getYearMillis(i11);
        int dayOfWeek = getDayOfWeek(yearMillis);
        return dayOfWeek > 8 - this.iMinDaysInFirstWeek ? yearMillis + (((long) (8 - dayOfWeek)) * 86400000) : yearMillis - (((long) (dayOfWeek - 1)) * 86400000);
    }

    int getMaxMonth() {
        return 12;
    }

    abstract int getMaxYear();

    int getMillisOfDay(long j11) {
        return j11 >= 0 ? (int) (j11 % 86400000) : ((int) ((j11 + 1) % 86400000)) + 86399999;
    }

    abstract int getMinYear();

    public int getMinimumDaysInFirstWeek() {
        return this.iMinDaysInFirstWeek;
    }

    int getMonthOfYear(long j11) {
        return getMonthOfYear(j11, getYear(j11));
    }

    abstract int getMonthOfYear(long j11, int i11);

    abstract long getTotalMillisByYearMonth(int i11, int i12);

    int getWeekOfWeekyear(long j11) {
        return getWeekOfWeekyear(j11, getYear(j11));
    }

    int getWeeksInYear(int i11) {
        return (int) ((getFirstWeekOfYearMillis(i11 + 1) - getFirstWeekOfYearMillis(i11)) / 604800000);
    }

    int getWeekyear(long j11) {
        int year = getYear(j11);
        int weekOfWeekyear = getWeekOfWeekyear(j11, year);
        return weekOfWeekyear == 1 ? getYear(j11 + 604800000) : weekOfWeekyear > 51 ? getYear(j11 - 1209600000) : year;
    }

    int getYear(long j11) {
        long averageMillisPerYearDividedByTwo = getAverageMillisPerYearDividedByTwo();
        long approxMillisAtEpochDividedByTwo = (j11 >> 1) + getApproxMillisAtEpochDividedByTwo();
        if (approxMillisAtEpochDividedByTwo < 0) {
            approxMillisAtEpochDividedByTwo = (approxMillisAtEpochDividedByTwo - averageMillisPerYearDividedByTwo) + 1;
        }
        int i11 = (int) (approxMillisAtEpochDividedByTwo / averageMillisPerYearDividedByTwo);
        long yearMillis = getYearMillis(i11);
        long j12 = j11 - yearMillis;
        if (j12 < 0) {
            return i11 - 1;
        }
        if (j12 >= 31536000000L) {
            return yearMillis + (isLeapYear(i11) ? 31622400000L : 31536000000L) <= j11 ? i11 + 1 : i11;
        }
        return i11;
    }

    abstract long getYearDifference(long j11, long j12);

    long getYearMillis(int i11) {
        return getYearInfo(i11).f85549b;
    }

    long getYearMonthDayMillis(int i11, int i12, int i13) {
        return getYearMillis(i11) + getTotalMillisByYearMonth(i11, i12) + (((long) (i13 - 1)) * 86400000);
    }

    long getYearMonthMillis(int i11, int i12) {
        return getYearMillis(i11) + getTotalMillisByYearMonth(i11, i12);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public DateTimeZone getZone() {
        org.joda.time.a base = getBase();
        return base != null ? base.getZone() : DateTimeZone.UTC;
    }

    public int hashCode() {
        return (getClass().getName().hashCode() * 11) + getZone().hashCode() + getMinimumDaysInFirstWeek();
    }

    boolean isLeapDay(long j11) {
        return false;
    }

    abstract boolean isLeapYear(int i11);

    abstract long setYear(long j11, int i11);

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder(60);
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        sb2.append(name);
        sb2.append('[');
        DateTimeZone zone = getZone();
        if (zone != null) {
            sb2.append(zone.getID());
        }
        if (getMinimumDaysInFirstWeek() != 4) {
            sb2.append(",mdfw=");
            sb2.append(getMinimumDaysInFirstWeek());
        }
        sb2.append(']');
        return sb2.toString();
    }

    int getDayOfYear(long j11, int i11) {
        return ((int) ((j11 - getYearMillis(i11)) / 86400000)) + 1;
    }

    int getDaysInMonthMax(long j11) {
        int year = getYear(j11);
        return getDaysInYearMonth(year, getMonthOfYear(j11, year));
    }

    int getMaxMonth(int i11) {
        return getMaxMonth();
    }

    int getWeekOfWeekyear(long j11, int i11) {
        long firstWeekOfYearMillis = getFirstWeekOfYearMillis(i11);
        if (j11 < firstWeekOfYearMillis) {
            return getWeeksInYear(i11 - 1);
        }
        if (j11 >= getFirstWeekOfYearMillis(i11 + 1)) {
            return 1;
        }
        return ((int) ((j11 - firstWeekOfYearMillis) / 604800000)) + 1;
    }

    int getDayOfMonth(long j11, int i11) {
        return getDayOfMonth(j11, i11, getMonthOfYear(j11, i11));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14, int i15, int i16, int i17) throws IllegalArgumentException {
        org.joda.time.a base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17);
        }
        org.joda.time.field.e.o(DateTimeFieldType.hourOfDay(), i14, 0, 23);
        org.joda.time.field.e.o(DateTimeFieldType.minuteOfHour(), i15, 0, 59);
        org.joda.time.field.e.o(DateTimeFieldType.secondOfMinute(), i16, 0, 59);
        org.joda.time.field.e.o(DateTimeFieldType.millisOfSecond(), i17, 0, 999);
        return getDateTimeMillis0(i11, i12, i13, (i14 * 3600000) + (i15 * 60000) + (i16 * 1000) + i17);
    }

    int getDayOfMonth(long j11, int i11, int i12) {
        return ((int) ((j11 - (getYearMillis(i11) + getTotalMillisByYearMonth(i11, i12))) / 86400000)) + 1;
    }
}
