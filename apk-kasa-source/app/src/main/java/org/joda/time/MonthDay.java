package org.joda.time;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.base.BasePartial;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.DateTimeFormatterBuilder;

/* JADX INFO: loaded from: classes8.dex */
public final class MonthDay extends BasePartial {
    public static final int DAY_OF_MONTH = 1;
    public static final int MONTH_OF_YEAR = 0;
    private static final long serialVersionUID = 2954560699050434609L;
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.monthOfYear(), DateTimeFieldType.dayOfMonth()};
    private static final org.joda.time.format.b PARSER = new DateTimeFormatterBuilder().E(org.joda.time.format.i.m().b()).E(org.joda.time.format.a.e("--MM-dd").b()).f0();

    public MonthDay() {
    }

    public static MonthDay fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new MonthDay(calendar.get(2) + 1, calendar.get(5));
        }
        throw new IllegalArgumentException("The calendar must not be null");
    }

    public static MonthDay fromDateFields(Date date) {
        if (date != null) {
            return new MonthDay(date.getMonth() + 1, date.getDate());
        }
        throw new IllegalArgumentException("The date must not be null");
    }

    public static MonthDay now() {
        return new MonthDay();
    }

    @FromString
    public static MonthDay parse(String str) {
        return parse(str, PARSER);
    }

    private Object readResolve() {
        return !DateTimeZone.UTC.equals(getChronology().getZone()) ? new MonthDay(this, getChronology().withUTC()) : this;
    }

    public Property dayOfMonth() {
        return new Property(this, 1);
    }

    public int getDayOfMonth() {
        return getValue(1);
    }

    @Override // org.joda.time.base.e
    protected b getField(int i11, a aVar) {
        if (i11 == 0) {
            return aVar.monthOfYear();
        }
        if (i11 == 1) {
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
        return getValue(0);
    }

    public MonthDay minus(l lVar) {
        return withPeriodAdded(lVar, -1);
    }

    public MonthDay minusDays(int i11) {
        return withFieldAdded(DurationFieldType.days(), org.joda.time.field.e.k(i11));
    }

    public MonthDay minusMonths(int i11) {
        return withFieldAdded(DurationFieldType.months(), org.joda.time.field.e.k(i11));
    }

    public Property monthOfYear() {
        return new Property(this, 0);
    }

    public MonthDay plus(l lVar) {
        return withPeriodAdded(lVar, 1);
    }

    public MonthDay plusDays(int i11) {
        return withFieldAdded(DurationFieldType.days(), i11);
    }

    public MonthDay plusMonths(int i11) {
        return withFieldAdded(DurationFieldType.months(), i11);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.base.BasePartial, org.joda.time.k
    public int size() {
        return 2;
    }

    public LocalDate toLocalDate(int i11) {
        return new LocalDate(i11, getMonthOfYear(), getDayOfMonth(), getChronology());
    }

    @ToString
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DateTimeFieldType.monthOfYear());
        arrayList.add(DateTimeFieldType.dayOfMonth());
        return org.joda.time.format.i.j(arrayList, true, true).l(this);
    }

    public MonthDay withChronologyRetainFields(a aVar) {
        a aVarWithUTC = c.c(aVar).withUTC();
        if (aVarWithUTC == getChronology()) {
            return this;
        }
        MonthDay monthDay = new MonthDay(this, aVarWithUTC);
        aVarWithUTC.validate(monthDay, getValues());
        return monthDay;
    }

    public MonthDay withDayOfMonth(int i11) {
        return new MonthDay(this, getChronology().dayOfMonth().set(this, 1, getValues(), i11));
    }

    public MonthDay withField(DateTimeFieldType dateTimeFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i11 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new MonthDay(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i11));
    }

    public MonthDay withFieldAdded(DurationFieldType durationFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i11 == 0) {
            return this;
        }
        return new MonthDay(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i11));
    }

    public MonthDay withMonthOfYear(int i11) {
        return new MonthDay(this, getChronology().monthOfYear().set(this, 0, getValues(), i11));
    }

    public MonthDay withPeriodAdded(l lVar, int i11) {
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
        return new MonthDay(this, values);
    }

    public MonthDay(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public static MonthDay now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new MonthDay(dateTimeZone);
        }
        throw new NullPointerException("Zone must not be null");
    }

    public static MonthDay parse(String str, org.joda.time.format.b bVar) {
        LocalDate localDateG = bVar.g(str);
        return new MonthDay(localDateG.getMonthOfYear(), localDateG.getDayOfMonth());
    }

    public static class Property extends org.joda.time.field.a implements Serializable {
        private static final long serialVersionUID = 5727734012190224363L;
        private final MonthDay iBase;
        private final int iFieldIndex;

        Property(MonthDay monthDay, int i11) {
            this.iBase = monthDay;
            this.iFieldIndex = i11;
        }

        public MonthDay addToCopy(int i11) {
            return new MonthDay(this.iBase, getField().add(this.iBase, this.iFieldIndex, this.iBase.getValues(), i11));
        }

        public MonthDay addWrapFieldToCopy(int i11) {
            return new MonthDay(this.iBase, getField().addWrapField(this.iBase, this.iFieldIndex, this.iBase.getValues(), i11));
        }

        @Override // org.joda.time.field.a
        public int get() {
            return this.iBase.getValue(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public b getField() {
            return this.iBase.getField(this.iFieldIndex);
        }

        public MonthDay getMonthDay() {
            return this.iBase;
        }

        @Override // org.joda.time.field.a
        protected k getReadablePartial() {
            return this.iBase;
        }

        public MonthDay setCopy(int i11) {
            return new MonthDay(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), i11));
        }

        public MonthDay setCopy(String str, Locale locale) {
            return new MonthDay(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), str, locale));
        }

        public MonthDay setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public MonthDay(a aVar) {
        super(aVar);
    }

    public MonthDay(long j11) {
        super(j11);
    }

    public static MonthDay now(a aVar) {
        if (aVar != null) {
            return new MonthDay(aVar);
        }
        throw new NullPointerException("Chronology must not be null");
    }

    public MonthDay(long j11, a aVar) {
        super(j11, aVar);
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.e(str).l(this);
    }

    public MonthDay(Object obj) {
        super(obj, null, org.joda.time.format.i.m());
    }

    public MonthDay(Object obj, a aVar) {
        super(obj, c.c(aVar), org.joda.time.format.i.m());
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.e(str).v(locale).l(this);
    }

    public MonthDay(int i11, int i12) {
        this(i11, i12, null);
    }

    public MonthDay(int i11, int i12, a aVar) {
        super(new int[]{i11, i12}, aVar);
    }

    MonthDay(MonthDay monthDay, int[] iArr) {
        super(monthDay, iArr);
    }

    MonthDay(MonthDay monthDay, a aVar) {
        super((BasePartial) monthDay, aVar);
    }
}
