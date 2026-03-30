package org.joda.time;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.base.BasePartial;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: loaded from: classes8.dex */
public final class YearMonth extends BasePartial {
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.year(), DateTimeFieldType.monthOfYear()};
    public static final int MONTH_OF_YEAR = 1;
    public static final int YEAR = 0;
    private static final long serialVersionUID = 797544782896179L;

    public YearMonth() {
    }

    public static YearMonth fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new YearMonth(calendar.get(1), calendar.get(2) + 1);
        }
        throw new IllegalArgumentException("The calendar must not be null");
    }

    public static YearMonth fromDateFields(Date date) {
        if (date != null) {
            return new YearMonth(date.getYear() + 1900, date.getMonth() + 1);
        }
        throw new IllegalArgumentException("The date must not be null");
    }

    public static YearMonth now() {
        return new YearMonth();
    }

    @FromString
    public static YearMonth parse(String str) {
        return parse(str, org.joda.time.format.i.m());
    }

    private Object readResolve() {
        return !DateTimeZone.UTC.equals(getChronology().getZone()) ? new YearMonth(this, getChronology().withUTC()) : this;
    }

    @Override // org.joda.time.base.e
    protected b getField(int i11, a aVar) {
        if (i11 == 0) {
            return aVar.year();
        }
        if (i11 == 1) {
            return aVar.monthOfYear();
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

    public YearMonth minus(l lVar) {
        return withPeriodAdded(lVar, -1);
    }

    public YearMonth minusMonths(int i11) {
        return withFieldAdded(DurationFieldType.months(), org.joda.time.field.e.k(i11));
    }

    public YearMonth minusYears(int i11) {
        return withFieldAdded(DurationFieldType.years(), org.joda.time.field.e.k(i11));
    }

    public Property monthOfYear() {
        return new Property(this, 1);
    }

    public YearMonth plus(l lVar) {
        return withPeriodAdded(lVar, 1);
    }

    public YearMonth plusMonths(int i11) {
        return withFieldAdded(DurationFieldType.months(), i11);
    }

    public YearMonth plusYears(int i11) {
        return withFieldAdded(DurationFieldType.years(), i11);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.base.BasePartial, org.joda.time.k
    public int size() {
        return 2;
    }

    public Interval toInterval() {
        return toInterval(null);
    }

    public LocalDate toLocalDate(int i11) {
        return new LocalDate(getYear(), getMonthOfYear(), i11, getChronology());
    }

    @ToString
    public String toString() {
        return org.joda.time.format.i.t().l(this);
    }

    public YearMonth withChronologyRetainFields(a aVar) {
        a aVarWithUTC = c.c(aVar).withUTC();
        if (aVarWithUTC == getChronology()) {
            return this;
        }
        YearMonth yearMonth = new YearMonth(this, aVarWithUTC);
        aVarWithUTC.validate(yearMonth, getValues());
        return yearMonth;
    }

    public YearMonth withField(DateTimeFieldType dateTimeFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i11 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new YearMonth(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i11));
    }

    public YearMonth withFieldAdded(DurationFieldType durationFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i11 == 0) {
            return this;
        }
        return new YearMonth(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i11));
    }

    public YearMonth withMonthOfYear(int i11) {
        return new YearMonth(this, getChronology().monthOfYear().set(this, 1, getValues(), i11));
    }

    public YearMonth withPeriodAdded(l lVar, int i11) {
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
        return new YearMonth(this, values);
    }

    public YearMonth withYear(int i11) {
        return new YearMonth(this, getChronology().year().set(this, 0, getValues(), i11));
    }

    public Property year() {
        return new Property(this, 0);
    }

    public YearMonth(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public static YearMonth now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new YearMonth(dateTimeZone);
        }
        throw new NullPointerException("Zone must not be null");
    }

    public static YearMonth parse(String str, org.joda.time.format.b bVar) {
        LocalDate localDateG = bVar.g(str);
        return new YearMonth(localDateG.getYear(), localDateG.getMonthOfYear());
    }

    public Interval toInterval(DateTimeZone dateTimeZone) {
        DateTimeZone dateTimeZoneM = c.m(dateTimeZone);
        return new Interval(toLocalDate(1).toDateTimeAtStartOfDay(dateTimeZoneM), plusMonths(1).toLocalDate(1).toDateTimeAtStartOfDay(dateTimeZoneM));
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str) {
        return str == null ? toString() : org.joda.time.format.a.e(str).l(this);
    }

    public static class Property extends org.joda.time.field.a implements Serializable {
        private static final long serialVersionUID = 5727734012190224363L;
        private final YearMonth iBase;
        private final int iFieldIndex;

        Property(YearMonth yearMonth, int i11) {
            this.iBase = yearMonth;
            this.iFieldIndex = i11;
        }

        public YearMonth addToCopy(int i11) {
            return new YearMonth(this.iBase, getField().add(this.iBase, this.iFieldIndex, this.iBase.getValues(), i11));
        }

        public YearMonth addWrapFieldToCopy(int i11) {
            return new YearMonth(this.iBase, getField().addWrapField(this.iBase, this.iFieldIndex, this.iBase.getValues(), i11));
        }

        @Override // org.joda.time.field.a
        public int get() {
            return this.iBase.getValue(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public b getField() {
            return this.iBase.getField(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        protected k getReadablePartial() {
            return this.iBase;
        }

        public YearMonth getYearMonth() {
            return this.iBase;
        }

        public YearMonth setCopy(int i11) {
            return new YearMonth(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), i11));
        }

        public YearMonth setCopy(String str, Locale locale) {
            return new YearMonth(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), str, locale));
        }

        public YearMonth setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public YearMonth(a aVar) {
        super(aVar);
    }

    public YearMonth(long j11) {
        super(j11);
    }

    public static YearMonth now(a aVar) {
        if (aVar != null) {
            return new YearMonth(aVar);
        }
        throw new NullPointerException("Chronology must not be null");
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.e(str).v(locale).l(this);
    }

    public YearMonth(long j11, a aVar) {
        super(j11, aVar);
    }

    public YearMonth(Object obj) {
        super(obj, null, org.joda.time.format.i.m());
    }

    public YearMonth(Object obj, a aVar) {
        super(obj, c.c(aVar), org.joda.time.format.i.m());
    }

    public YearMonth(int i11, int i12) {
        this(i11, i12, null);
    }

    public YearMonth(int i11, int i12, a aVar) {
        super(new int[]{i11, i12}, aVar);
    }

    YearMonth(YearMonth yearMonth, int[] iArr) {
        super(yearMonth, iArr);
    }

    YearMonth(YearMonth yearMonth, a aVar) {
        super((BasePartial) yearMonth, aVar);
    }
}
