package org.joda.time;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.joda.time.base.BasePartial;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class YearMonthDay extends BasePartial {
    public static final int DAY_OF_MONTH = 2;
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.year(), DateTimeFieldType.monthOfYear(), DateTimeFieldType.dayOfMonth()};
    public static final int MONTH_OF_YEAR = 1;
    public static final int YEAR = 0;
    private static final long serialVersionUID = 797544782896179L;

    public YearMonthDay() {
    }

    public static YearMonthDay fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new YearMonthDay(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        }
        throw new IllegalArgumentException("The calendar must not be null");
    }

    public static YearMonthDay fromDateFields(Date date) {
        if (date != null) {
            return new YearMonthDay(date.getYear() + 1900, date.getMonth() + 1, date.getDate());
        }
        throw new IllegalArgumentException("The date must not be null");
    }

    public Property dayOfMonth() {
        return new Property(this, 2);
    }

    public int getDayOfMonth() {
        return getValue(2);
    }

    @Override // org.joda.time.base.e
    protected b getField(int i11, a aVar) {
        if (i11 == 0) {
            return aVar.year();
        }
        if (i11 == 1) {
            return aVar.monthOfYear();
        }
        if (i11 == 2) {
            return aVar.dayOfMonth();
        }
        throw new IndexOutOfBoundsException("Invalid index: " + i11);
    }

    @Override // org.joda.time.base.e, org.joda.time.k
    public DateTimeFieldType getFieldType(int i11) {
        return FIELD_TYPES[i11];
    }

    @Override // org.joda.time.base.e
    public DateTimeFieldType[] getFieldTypes() {
        return (DateTimeFieldType[]) FIELD_TYPES.clone();
    }

    public int getMonthOfYear() {
        return getValue(1);
    }

    public int getYear() {
        return getValue(0);
    }

    public YearMonthDay minus(l lVar) {
        return withPeriodAdded(lVar, -1);
    }

    public YearMonthDay minusDays(int i11) {
        return withFieldAdded(DurationFieldType.days(), org.joda.time.field.e.k(i11));
    }

    public YearMonthDay minusMonths(int i11) {
        return withFieldAdded(DurationFieldType.months(), org.joda.time.field.e.k(i11));
    }

    public YearMonthDay minusYears(int i11) {
        return withFieldAdded(DurationFieldType.years(), org.joda.time.field.e.k(i11));
    }

    public Property monthOfYear() {
        return new Property(this, 1);
    }

    public YearMonthDay plus(l lVar) {
        return withPeriodAdded(lVar, 1);
    }

    public YearMonthDay plusDays(int i11) {
        return withFieldAdded(DurationFieldType.days(), i11);
    }

    public YearMonthDay plusMonths(int i11) {
        return withFieldAdded(DurationFieldType.months(), i11);
    }

    public YearMonthDay plusYears(int i11) {
        return withFieldAdded(DurationFieldType.years(), i11);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.base.BasePartial, org.joda.time.k
    public int size() {
        return 3;
    }

    public DateMidnight toDateMidnight() {
        return toDateMidnight(null);
    }

    public DateTime toDateTime(TimeOfDay timeOfDay) {
        return toDateTime(timeOfDay, null);
    }

    public DateTime toDateTimeAtCurrentTime() {
        return toDateTimeAtCurrentTime(null);
    }

    public DateTime toDateTimeAtMidnight() {
        return toDateTimeAtMidnight(null);
    }

    public Interval toInterval() {
        return toInterval(null);
    }

    public LocalDate toLocalDate() {
        return new LocalDate(getYear(), getMonthOfYear(), getDayOfMonth(), getChronology());
    }

    public String toString() {
        return org.joda.time.format.i.u().l(this);
    }

    public YearMonthDay withChronologyRetainFields(a aVar) {
        a aVarWithUTC = c.c(aVar).withUTC();
        if (aVarWithUTC == getChronology()) {
            return this;
        }
        YearMonthDay yearMonthDay = new YearMonthDay(this, aVarWithUTC);
        aVarWithUTC.validate(yearMonthDay, getValues());
        return yearMonthDay;
    }

    public YearMonthDay withDayOfMonth(int i11) {
        return new YearMonthDay(this, getChronology().dayOfMonth().set(this, 2, getValues(), i11));
    }

    public YearMonthDay withField(DateTimeFieldType dateTimeFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i11 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new YearMonthDay(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i11));
    }

    public YearMonthDay withFieldAdded(DurationFieldType durationFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i11 == 0) {
            return this;
        }
        return new YearMonthDay(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i11));
    }

    public YearMonthDay withMonthOfYear(int i11) {
        return new YearMonthDay(this, getChronology().monthOfYear().set(this, 1, getValues(), i11));
    }

    public YearMonthDay withPeriodAdded(l lVar, int i11) {
        if (lVar == null || i11 == 0) {
            return this;
        }
        int[] values = getValues();
        for (int i12 = 0; i12 < lVar.size(); i12++) {
            int iIndexOf = indexOf(lVar.getFieldType(i12));
            if (iIndexOf >= 0) {
                values = getField(iIndexOf).add(this, iIndexOf, values, org.joda.time.field.e.h(lVar.getValue(i12), i11));
            }
        }
        return new YearMonthDay(this, values);
    }

    public YearMonthDay withYear(int i11) {
        return new YearMonthDay(this, getChronology().year().set(this, 0, getValues(), i11));
    }

    public Property year() {
        return new Property(this, 0);
    }

    public YearMonthDay(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public DateMidnight toDateMidnight(DateTimeZone dateTimeZone) {
        return new DateMidnight(getYear(), getMonthOfYear(), getDayOfMonth(), getChronology().withZone(dateTimeZone));
    }

    public DateTime toDateTime(TimeOfDay timeOfDay, DateTimeZone dateTimeZone) {
        a aVarWithZone = getChronology().withZone(dateTimeZone);
        long j11 = aVarWithZone.set(this, c.b());
        if (timeOfDay != null) {
            j11 = aVarWithZone.set(timeOfDay, j11);
        }
        return new DateTime(j11, aVarWithZone);
    }

    public DateTime toDateTimeAtCurrentTime(DateTimeZone dateTimeZone) {
        a aVarWithZone = getChronology().withZone(dateTimeZone);
        return new DateTime(aVarWithZone.set(this, c.b()), aVarWithZone);
    }

    public DateTime toDateTimeAtMidnight(DateTimeZone dateTimeZone) {
        return new DateTime(getYear(), getMonthOfYear(), getDayOfMonth(), 0, 0, 0, 0, getChronology().withZone(dateTimeZone));
    }

    public Interval toInterval(DateTimeZone dateTimeZone) {
        return toDateMidnight(c.m(dateTimeZone)).toInterval();
    }

    @Deprecated
    public static class Property extends org.joda.time.field.a implements Serializable {
        private static final long serialVersionUID = 5727734012190224363L;
        private final int iFieldIndex;
        private final YearMonthDay iYearMonthDay;

        Property(YearMonthDay yearMonthDay, int i11) {
            this.iYearMonthDay = yearMonthDay;
            this.iFieldIndex = i11;
        }

        public YearMonthDay addToCopy(int i11) {
            return new YearMonthDay(this.iYearMonthDay, getField().add(this.iYearMonthDay, this.iFieldIndex, this.iYearMonthDay.getValues(), i11));
        }

        public YearMonthDay addWrapFieldToCopy(int i11) {
            return new YearMonthDay(this.iYearMonthDay, getField().addWrapField(this.iYearMonthDay, this.iFieldIndex, this.iYearMonthDay.getValues(), i11));
        }

        @Override // org.joda.time.field.a
        public int get() {
            return this.iYearMonthDay.getValue(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public b getField() {
            return this.iYearMonthDay.getField(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        protected k getReadablePartial() {
            return this.iYearMonthDay;
        }

        public YearMonthDay getYearMonthDay() {
            return this.iYearMonthDay;
        }

        public YearMonthDay setCopy(int i11) {
            return new YearMonthDay(this.iYearMonthDay, getField().set(this.iYearMonthDay, this.iFieldIndex, this.iYearMonthDay.getValues(), i11));
        }

        public YearMonthDay withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public YearMonthDay withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public YearMonthDay setCopy(String str, Locale locale) {
            return new YearMonthDay(this.iYearMonthDay, getField().set(this.iYearMonthDay, this.iFieldIndex, this.iYearMonthDay.getValues(), str, locale));
        }

        public YearMonthDay setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public YearMonthDay(a aVar) {
        super(aVar);
    }

    public YearMonthDay(long j11) {
        super(j11);
    }

    public YearMonthDay(long j11, a aVar) {
        super(j11, aVar);
    }

    public YearMonthDay(Object obj) {
        super(obj, null, org.joda.time.format.i.g());
    }

    public YearMonthDay(Object obj, a aVar) {
        super(obj, c.c(aVar), org.joda.time.format.i.g());
    }

    public YearMonthDay(int i11, int i12, int i13) {
        this(i11, i12, i13, null);
    }

    public YearMonthDay(int i11, int i12, int i13, a aVar) {
        super(new int[]{i11, i12, i13}, aVar);
    }

    YearMonthDay(YearMonthDay yearMonthDay, int[] iArr) {
        super(yearMonthDay, iArr);
    }

    YearMonthDay(YearMonthDay yearMonthDay, a aVar) {
        super((BasePartial) yearMonthDay, aVar);
    }
}
