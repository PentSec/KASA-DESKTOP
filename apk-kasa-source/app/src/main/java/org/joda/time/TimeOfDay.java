package org.joda.time;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.joda.time.base.BasePartial;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class TimeOfDay extends BasePartial {
    public static final int HOUR_OF_DAY = 0;
    public static final int MILLIS_OF_SECOND = 3;
    public static final int MINUTE_OF_HOUR = 1;
    public static final int SECOND_OF_MINUTE = 2;
    private static final long serialVersionUID = 3633353405803318660L;
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.hourOfDay(), DateTimeFieldType.minuteOfHour(), DateTimeFieldType.secondOfMinute(), DateTimeFieldType.millisOfSecond()};
    public static final TimeOfDay MIDNIGHT = new TimeOfDay(0, 0, 0, 0);

    public TimeOfDay() {
    }

    public static TimeOfDay fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new TimeOfDay(calendar.get(11), calendar.get(12), calendar.get(13), calendar.get(14));
        }
        throw new IllegalArgumentException("The calendar must not be null");
    }

    public static TimeOfDay fromDateFields(Date date) {
        if (date != null) {
            return new TimeOfDay(date.getHours(), date.getMinutes(), date.getSeconds(), (((int) (date.getTime() % 1000)) + 1000) % 1000);
        }
        throw new IllegalArgumentException("The date must not be null");
    }

    public static TimeOfDay fromMillisOfDay(long j11) {
        return fromMillisOfDay(j11, null);
    }

    @Override // org.joda.time.base.e
    protected b getField(int i11, a aVar) {
        if (i11 == 0) {
            return aVar.hourOfDay();
        }
        if (i11 == 1) {
            return aVar.minuteOfHour();
        }
        if (i11 == 2) {
            return aVar.secondOfMinute();
        }
        if (i11 == 3) {
            return aVar.millisOfSecond();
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

    public int getHourOfDay() {
        return getValue(0);
    }

    public int getMillisOfSecond() {
        return getValue(3);
    }

    public int getMinuteOfHour() {
        return getValue(1);
    }

    public int getSecondOfMinute() {
        return getValue(2);
    }

    public Property hourOfDay() {
        return new Property(this, 0);
    }

    public Property millisOfSecond() {
        return new Property(this, 3);
    }

    public TimeOfDay minus(l lVar) {
        return withPeriodAdded(lVar, -1);
    }

    public TimeOfDay minusHours(int i11) {
        return withFieldAdded(DurationFieldType.hours(), org.joda.time.field.e.k(i11));
    }

    public TimeOfDay minusMillis(int i11) {
        return withFieldAdded(DurationFieldType.millis(), org.joda.time.field.e.k(i11));
    }

    public TimeOfDay minusMinutes(int i11) {
        return withFieldAdded(DurationFieldType.minutes(), org.joda.time.field.e.k(i11));
    }

    public TimeOfDay minusSeconds(int i11) {
        return withFieldAdded(DurationFieldType.seconds(), org.joda.time.field.e.k(i11));
    }

    public Property minuteOfHour() {
        return new Property(this, 1);
    }

    public TimeOfDay plus(l lVar) {
        return withPeriodAdded(lVar, 1);
    }

    public TimeOfDay plusHours(int i11) {
        return withFieldAdded(DurationFieldType.hours(), i11);
    }

    public TimeOfDay plusMillis(int i11) {
        return withFieldAdded(DurationFieldType.millis(), i11);
    }

    public TimeOfDay plusMinutes(int i11) {
        return withFieldAdded(DurationFieldType.minutes(), i11);
    }

    public TimeOfDay plusSeconds(int i11) {
        return withFieldAdded(DurationFieldType.seconds(), i11);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    public Property secondOfMinute() {
        return new Property(this, 2);
    }

    @Override // org.joda.time.base.BasePartial, org.joda.time.k
    public int size() {
        return 4;
    }

    public DateTime toDateTimeToday() {
        return toDateTimeToday(null);
    }

    public LocalTime toLocalTime() {
        return new LocalTime(getHourOfDay(), getMinuteOfHour(), getSecondOfMinute(), getMillisOfSecond(), getChronology());
    }

    public String toString() {
        return org.joda.time.format.i.o().l(this);
    }

    public TimeOfDay withChronologyRetainFields(a aVar) {
        a aVarWithUTC = c.c(aVar).withUTC();
        if (aVarWithUTC == getChronology()) {
            return this;
        }
        TimeOfDay timeOfDay = new TimeOfDay(this, aVarWithUTC);
        aVarWithUTC.validate(timeOfDay, getValues());
        return timeOfDay;
    }

    public TimeOfDay withField(DateTimeFieldType dateTimeFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i11 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new TimeOfDay(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i11));
    }

    public TimeOfDay withFieldAdded(DurationFieldType durationFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i11 == 0) {
            return this;
        }
        return new TimeOfDay(this, getField(iIndexOfSupported).addWrapPartial(this, iIndexOfSupported, getValues(), i11));
    }

    public TimeOfDay withHourOfDay(int i11) {
        return new TimeOfDay(this, getChronology().hourOfDay().set(this, 0, getValues(), i11));
    }

    public TimeOfDay withMillisOfSecond(int i11) {
        return new TimeOfDay(this, getChronology().millisOfSecond().set(this, 3, getValues(), i11));
    }

    public TimeOfDay withMinuteOfHour(int i11) {
        return new TimeOfDay(this, getChronology().minuteOfHour().set(this, 1, getValues(), i11));
    }

    public TimeOfDay withPeriodAdded(l lVar, int i11) {
        if (lVar == null || i11 == 0) {
            return this;
        }
        int[] values = getValues();
        for (int i12 = 0; i12 < lVar.size(); i12++) {
            int iIndexOf = indexOf(lVar.getFieldType(i12));
            if (iIndexOf >= 0) {
                values = getField(iIndexOf).addWrapPartial(this, iIndexOf, values, org.joda.time.field.e.h(lVar.getValue(i12), i11));
            }
        }
        return new TimeOfDay(this, values);
    }

    public TimeOfDay withSecondOfMinute(int i11) {
        return new TimeOfDay(this, getChronology().secondOfMinute().set(this, 2, getValues(), i11));
    }

    public TimeOfDay(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public static TimeOfDay fromMillisOfDay(long j11, a aVar) {
        return new TimeOfDay(j11, c.c(aVar).withUTC());
    }

    public DateTime toDateTimeToday(DateTimeZone dateTimeZone) {
        a aVarWithZone = getChronology().withZone(dateTimeZone);
        return new DateTime(aVarWithZone.set(this, c.b()), aVarWithZone);
    }

    @Deprecated
    public static class Property extends org.joda.time.field.a implements Serializable {
        private static final long serialVersionUID = 5598459141741063833L;
        private final int iFieldIndex;
        private final TimeOfDay iTimeOfDay;

        Property(TimeOfDay timeOfDay, int i11) {
            this.iTimeOfDay = timeOfDay;
            this.iFieldIndex = i11;
        }

        public TimeOfDay addNoWrapToCopy(int i11) {
            return new TimeOfDay(this.iTimeOfDay, getField().add(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i11));
        }

        public TimeOfDay addToCopy(int i11) {
            return new TimeOfDay(this.iTimeOfDay, getField().addWrapPartial(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i11));
        }

        public TimeOfDay addWrapFieldToCopy(int i11) {
            return new TimeOfDay(this.iTimeOfDay, getField().addWrapField(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i11));
        }

        @Override // org.joda.time.field.a
        public int get() {
            return this.iTimeOfDay.getValue(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public b getField() {
            return this.iTimeOfDay.getField(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        protected k getReadablePartial() {
            return this.iTimeOfDay;
        }

        public TimeOfDay getTimeOfDay() {
            return this.iTimeOfDay;
        }

        public TimeOfDay setCopy(int i11) {
            return new TimeOfDay(this.iTimeOfDay, getField().set(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i11));
        }

        public TimeOfDay withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public TimeOfDay withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public TimeOfDay setCopy(String str, Locale locale) {
            return new TimeOfDay(this.iTimeOfDay, getField().set(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), str, locale));
        }

        public TimeOfDay setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public TimeOfDay(a aVar) {
        super(aVar);
    }

    public TimeOfDay(long j11) {
        super(j11);
    }

    public TimeOfDay(long j11, a aVar) {
        super(j11, aVar);
    }

    public TimeOfDay(Object obj) {
        super(obj, null, org.joda.time.format.i.r());
    }

    public TimeOfDay(Object obj, a aVar) {
        super(obj, c.c(aVar), org.joda.time.format.i.r());
    }

    public TimeOfDay(int i11, int i12) {
        this(i11, i12, 0, 0, null);
    }

    public TimeOfDay(int i11, int i12, a aVar) {
        this(i11, i12, 0, 0, aVar);
    }

    public TimeOfDay(int i11, int i12, int i13) {
        this(i11, i12, i13, 0, null);
    }

    public TimeOfDay(int i11, int i12, int i13, a aVar) {
        this(i11, i12, i13, 0, aVar);
    }

    public TimeOfDay(int i11, int i12, int i13, int i14) {
        this(i11, i12, i13, i14, null);
    }

    public TimeOfDay(int i11, int i12, int i13, int i14, a aVar) {
        super(new int[]{i11, i12, i13, i14}, aVar);
    }

    TimeOfDay(TimeOfDay timeOfDay, int[] iArr) {
        super(timeOfDay, iArr);
    }

    TimeOfDay(TimeOfDay timeOfDay, a aVar) {
        super((BasePartial) timeOfDay, aVar);
    }
}
