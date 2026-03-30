package org.joda.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.field.AbstractReadableInstantFieldProperty;

/* JADX INFO: loaded from: classes8.dex */
public final class LocalDateTime extends org.joda.time.base.g implements Serializable {
    private static final int DAY_OF_MONTH = 2;
    private static final int MILLIS_OF_DAY = 3;
    private static final int MONTH_OF_YEAR = 1;
    private static final int YEAR = 0;
    private static final long serialVersionUID = -268716875315837168L;
    private final a iChronology;
    private final long iLocalMillis;

    public static final class Property extends AbstractReadableInstantFieldProperty {
        private static final long serialVersionUID = -358138762846288L;
        private transient b iField;
        private transient LocalDateTime iInstant;

        Property(LocalDateTime localDateTime, b bVar) {
            this.iInstant = localDateTime;
            this.iField = bVar;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.iInstant = (LocalDateTime) objectInputStream.readObject();
            this.iField = ((DateTimeFieldType) objectInputStream.readObject()).getField(this.iInstant.getChronology());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.iInstant);
            objectOutputStream.writeObject(this.iField.getType());
        }

        public LocalDateTime addToCopy(int i11) {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.add(localDateTime.getLocalMillis(), i11));
        }

        public LocalDateTime addWrapFieldToCopy(int i11) {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.addWrapField(localDateTime.getLocalMillis(), i11));
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        protected a getChronology() {
            return this.iInstant.getChronology();
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public b getField() {
            return this.iField;
        }

        public LocalDateTime getLocalDateTime() {
            return this.iInstant;
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        protected long getMillis() {
            return this.iInstant.getLocalMillis();
        }

        public LocalDateTime roundCeilingCopy() {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.roundCeiling(localDateTime.getLocalMillis()));
        }

        public LocalDateTime roundFloorCopy() {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.roundFloor(localDateTime.getLocalMillis()));
        }

        public LocalDateTime roundHalfCeilingCopy() {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.roundHalfCeiling(localDateTime.getLocalMillis()));
        }

        public LocalDateTime roundHalfEvenCopy() {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.roundHalfEven(localDateTime.getLocalMillis()));
        }

        public LocalDateTime roundHalfFloorCopy() {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.roundHalfFloor(localDateTime.getLocalMillis()));
        }

        public LocalDateTime setCopy(int i11) {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.set(localDateTime.getLocalMillis(), i11));
        }

        public LocalDateTime withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public LocalDateTime withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public LocalDateTime addToCopy(long j11) {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.add(localDateTime.getLocalMillis(), j11));
        }

        public LocalDateTime setCopy(String str, Locale locale) {
            LocalDateTime localDateTime = this.iInstant;
            return localDateTime.withLocalMillis(this.iField.set(localDateTime.getLocalMillis(), str, locale));
        }

        public LocalDateTime setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public LocalDateTime() {
        this(c.b(), ISOChronology.getInstance());
    }

    private Date correctDstTransition(Date date, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(date);
        LocalDateTime localDateTimeFromCalendarFields = fromCalendarFields(calendar);
        if (localDateTimeFromCalendarFields.isBefore(this)) {
            while (localDateTimeFromCalendarFields.isBefore(this)) {
                calendar.setTimeInMillis(calendar.getTimeInMillis() + 60000);
                localDateTimeFromCalendarFields = fromCalendarFields(calendar);
            }
            while (!localDateTimeFromCalendarFields.isBefore(this)) {
                calendar.setTimeInMillis(calendar.getTimeInMillis() - 1000);
                localDateTimeFromCalendarFields = fromCalendarFields(calendar);
            }
            calendar.setTimeInMillis(calendar.getTimeInMillis() + 1000);
        } else if (localDateTimeFromCalendarFields.equals(this)) {
            Calendar calendar2 = Calendar.getInstance(timeZone);
            calendar2.setTimeInMillis(calendar.getTimeInMillis() - ((long) timeZone.getDSTSavings()));
            if (fromCalendarFields(calendar2).equals(this)) {
                calendar = calendar2;
            }
        }
        return calendar.getTime();
    }

    public static LocalDateTime fromCalendarFields(Calendar calendar) {
        if (calendar == null) {
            throw new IllegalArgumentException("The calendar must not be null");
        }
        int i11 = calendar.get(0);
        int i12 = calendar.get(1);
        if (i11 != 1) {
            i12 = 1 - i12;
        }
        return new LocalDateTime(i12, calendar.get(2) + 1, calendar.get(5), calendar.get(11), calendar.get(12), calendar.get(13), calendar.get(14));
    }

    public static LocalDateTime fromDateFields(Date date) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (date.getTime() >= 0) {
            return new LocalDateTime(date.getYear() + 1900, date.getMonth() + 1, date.getDate(), date.getHours(), date.getMinutes(), date.getSeconds(), (((int) (date.getTime() % 1000)) + 1000) % 1000);
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        return fromCalendarFields(gregorianCalendar);
    }

    public static LocalDateTime now() {
        return new LocalDateTime();
    }

    @FromString
    public static LocalDateTime parse(String str) {
        return parse(str, org.joda.time.format.i.l());
    }

    private Object readResolve() {
        a aVar = this.iChronology;
        return aVar == null ? new LocalDateTime(this.iLocalMillis, ISOChronology.getInstanceUTC()) : !DateTimeZone.UTC.equals(aVar.getZone()) ? new LocalDateTime(this.iLocalMillis, this.iChronology.withUTC()) : this;
    }

    public Property centuryOfEra() {
        return new Property(this, getChronology().centuryOfEra());
    }

    public Property dayOfMonth() {
        return new Property(this, getChronology().dayOfMonth());
    }

    public Property dayOfWeek() {
        return new Property(this, getChronology().dayOfWeek());
    }

    public Property dayOfYear() {
        return new Property(this, getChronology().dayOfYear());
    }

    @Override // org.joda.time.base.e
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.iChronology.equals(localDateTime.iChronology)) {
                return this.iLocalMillis == localDateTime.iLocalMillis;
            }
        }
        return super.equals(obj);
    }

    public Property era() {
        return new Property(this, getChronology().era());
    }

    @Override // org.joda.time.base.e, org.joda.time.k
    public int get(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return dateTimeFieldType.getField(getChronology()).get(getLocalMillis());
        }
        throw new IllegalArgumentException("The DateTimeFieldType must not be null");
    }

    public int getCenturyOfEra() {
        return getChronology().centuryOfEra().get(getLocalMillis());
    }

    @Override // org.joda.time.k
    public a getChronology() {
        return this.iChronology;
    }

    public int getDayOfMonth() {
        return getChronology().dayOfMonth().get(getLocalMillis());
    }

    public int getDayOfWeek() {
        return getChronology().dayOfWeek().get(getLocalMillis());
    }

    public int getDayOfYear() {
        return getChronology().dayOfYear().get(getLocalMillis());
    }

    public int getEra() {
        return getChronology().era().get(getLocalMillis());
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
        if (i11 == 3) {
            return aVar.millisOfDay();
        }
        throw new IndexOutOfBoundsException("Invalid index: " + i11);
    }

    public int getHourOfDay() {
        return getChronology().hourOfDay().get(getLocalMillis());
    }

    @Override // org.joda.time.base.g
    protected long getLocalMillis() {
        return this.iLocalMillis;
    }

    public int getMillisOfDay() {
        return getChronology().millisOfDay().get(getLocalMillis());
    }

    public int getMillisOfSecond() {
        return getChronology().millisOfSecond().get(getLocalMillis());
    }

    public int getMinuteOfHour() {
        return getChronology().minuteOfHour().get(getLocalMillis());
    }

    public int getMonthOfYear() {
        return getChronology().monthOfYear().get(getLocalMillis());
    }

    public int getSecondOfMinute() {
        return getChronology().secondOfMinute().get(getLocalMillis());
    }

    @Override // org.joda.time.k
    public int getValue(int i11) {
        if (i11 == 0) {
            return getChronology().year().get(getLocalMillis());
        }
        if (i11 == 1) {
            return getChronology().monthOfYear().get(getLocalMillis());
        }
        if (i11 == 2) {
            return getChronology().dayOfMonth().get(getLocalMillis());
        }
        if (i11 == 3) {
            return getChronology().millisOfDay().get(getLocalMillis());
        }
        throw new IndexOutOfBoundsException("Invalid index: " + i11);
    }

    public int getWeekOfWeekyear() {
        return getChronology().weekOfWeekyear().get(getLocalMillis());
    }

    public int getWeekyear() {
        return getChronology().weekyear().get(getLocalMillis());
    }

    public int getYear() {
        return getChronology().year().get(getLocalMillis());
    }

    public int getYearOfCentury() {
        return getChronology().yearOfCentury().get(getLocalMillis());
    }

    public int getYearOfEra() {
        return getChronology().yearOfEra().get(getLocalMillis());
    }

    public Property hourOfDay() {
        return new Property(this, getChronology().hourOfDay());
    }

    @Override // org.joda.time.base.e, org.joda.time.k
    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            return false;
        }
        return dateTimeFieldType.getField(getChronology()).isSupported();
    }

    public Property millisOfDay() {
        return new Property(this, getChronology().millisOfDay());
    }

    public Property millisOfSecond() {
        return new Property(this, getChronology().millisOfSecond());
    }

    public LocalDateTime minus(h hVar) {
        return withDurationAdded(hVar, -1);
    }

    public LocalDateTime minusDays(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().days().subtract(getLocalMillis(), i11));
    }

    public LocalDateTime minusHours(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().hours().subtract(getLocalMillis(), i11));
    }

    public LocalDateTime minusMillis(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().millis().subtract(getLocalMillis(), i11));
    }

    public LocalDateTime minusMinutes(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().minutes().subtract(getLocalMillis(), i11));
    }

    public LocalDateTime minusMonths(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().months().subtract(getLocalMillis(), i11));
    }

    public LocalDateTime minusSeconds(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().seconds().subtract(getLocalMillis(), i11));
    }

    public LocalDateTime minusWeeks(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().weeks().subtract(getLocalMillis(), i11));
    }

    public LocalDateTime minusYears(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().years().subtract(getLocalMillis(), i11));
    }

    public Property minuteOfHour() {
        return new Property(this, getChronology().minuteOfHour());
    }

    public Property monthOfYear() {
        return new Property(this, getChronology().monthOfYear());
    }

    public LocalDateTime plus(h hVar) {
        return withDurationAdded(hVar, 1);
    }

    public LocalDateTime plusDays(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().days().add(getLocalMillis(), i11));
    }

    public LocalDateTime plusHours(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().hours().add(getLocalMillis(), i11));
    }

    public LocalDateTime plusMillis(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().millis().add(getLocalMillis(), i11));
    }

    public LocalDateTime plusMinutes(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().minutes().add(getLocalMillis(), i11));
    }

    public LocalDateTime plusMonths(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().months().add(getLocalMillis(), i11));
    }

    public LocalDateTime plusSeconds(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().seconds().add(getLocalMillis(), i11));
    }

    public LocalDateTime plusWeeks(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().weeks().add(getLocalMillis(), i11));
    }

    public LocalDateTime plusYears(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().years().add(getLocalMillis(), i11));
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The DateTimeFieldType must not be null");
        }
        if (isSupported(dateTimeFieldType)) {
            return new Property(this, dateTimeFieldType.getField(getChronology()));
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    public Property secondOfMinute() {
        return new Property(this, getChronology().secondOfMinute());
    }

    @Override // org.joda.time.k
    public int size() {
        return 4;
    }

    public Date toDate() {
        Date date = new Date(getYear() - 1900, getMonthOfYear() - 1, getDayOfMonth(), getHourOfDay(), getMinuteOfHour(), getSecondOfMinute());
        date.setTime(date.getTime() + ((long) getMillisOfSecond()));
        return correctDstTransition(date, TimeZone.getDefault());
    }

    public DateTime toDateTime() {
        return toDateTime((DateTimeZone) null);
    }

    public LocalDate toLocalDate() {
        return new LocalDate(getLocalMillis(), getChronology());
    }

    public LocalTime toLocalTime() {
        return new LocalTime(getLocalMillis(), getChronology());
    }

    @ToString
    public String toString() {
        return org.joda.time.format.i.h().l(this);
    }

    public Property weekOfWeekyear() {
        return new Property(this, getChronology().weekOfWeekyear());
    }

    public Property weekyear() {
        return new Property(this, getChronology().weekyear());
    }

    public LocalDateTime withCenturyOfEra(int i11) {
        return withLocalMillis(getChronology().centuryOfEra().set(getLocalMillis(), i11));
    }

    public LocalDateTime withDate(int i11, int i12, int i13) {
        a chronology = getChronology();
        return withLocalMillis(chronology.dayOfMonth().set(chronology.monthOfYear().set(chronology.year().set(getLocalMillis(), i11), i12), i13));
    }

    public LocalDateTime withDayOfMonth(int i11) {
        return withLocalMillis(getChronology().dayOfMonth().set(getLocalMillis(), i11));
    }

    public LocalDateTime withDayOfWeek(int i11) {
        return withLocalMillis(getChronology().dayOfWeek().set(getLocalMillis(), i11));
    }

    public LocalDateTime withDayOfYear(int i11) {
        return withLocalMillis(getChronology().dayOfYear().set(getLocalMillis(), i11));
    }

    public LocalDateTime withDurationAdded(h hVar, int i11) {
        return (hVar == null || i11 == 0) ? this : withLocalMillis(getChronology().add(getLocalMillis(), hVar.getMillis(), i11));
    }

    public LocalDateTime withEra(int i11) {
        return withLocalMillis(getChronology().era().set(getLocalMillis(), i11));
    }

    public LocalDateTime withField(DateTimeFieldType dateTimeFieldType, int i11) {
        if (dateTimeFieldType != null) {
            return withLocalMillis(dateTimeFieldType.getField(getChronology()).set(getLocalMillis(), i11));
        }
        throw new IllegalArgumentException("Field must not be null");
    }

    public LocalDateTime withFieldAdded(DurationFieldType durationFieldType, int i11) {
        if (durationFieldType != null) {
            return i11 == 0 ? this : withLocalMillis(durationFieldType.getField(getChronology()).add(getLocalMillis(), i11));
        }
        throw new IllegalArgumentException("Field must not be null");
    }

    public LocalDateTime withFields(k kVar) {
        return kVar == null ? this : withLocalMillis(getChronology().set(kVar, getLocalMillis()));
    }

    public LocalDateTime withHourOfDay(int i11) {
        return withLocalMillis(getChronology().hourOfDay().set(getLocalMillis(), i11));
    }

    LocalDateTime withLocalMillis(long j11) {
        return j11 == getLocalMillis() ? this : new LocalDateTime(j11, getChronology());
    }

    public LocalDateTime withMillisOfDay(int i11) {
        return withLocalMillis(getChronology().millisOfDay().set(getLocalMillis(), i11));
    }

    public LocalDateTime withMillisOfSecond(int i11) {
        return withLocalMillis(getChronology().millisOfSecond().set(getLocalMillis(), i11));
    }

    public LocalDateTime withMinuteOfHour(int i11) {
        return withLocalMillis(getChronology().minuteOfHour().set(getLocalMillis(), i11));
    }

    public LocalDateTime withMonthOfYear(int i11) {
        return withLocalMillis(getChronology().monthOfYear().set(getLocalMillis(), i11));
    }

    public LocalDateTime withPeriodAdded(l lVar, int i11) {
        return (lVar == null || i11 == 0) ? this : withLocalMillis(getChronology().add(lVar, getLocalMillis(), i11));
    }

    public LocalDateTime withSecondOfMinute(int i11) {
        return withLocalMillis(getChronology().secondOfMinute().set(getLocalMillis(), i11));
    }

    public LocalDateTime withTime(int i11, int i12, int i13, int i14) {
        a chronology = getChronology();
        return withLocalMillis(chronology.millisOfSecond().set(chronology.secondOfMinute().set(chronology.minuteOfHour().set(chronology.hourOfDay().set(getLocalMillis(), i11), i12), i13), i14));
    }

    public LocalDateTime withWeekOfWeekyear(int i11) {
        return withLocalMillis(getChronology().weekOfWeekyear().set(getLocalMillis(), i11));
    }

    public LocalDateTime withWeekyear(int i11) {
        return withLocalMillis(getChronology().weekyear().set(getLocalMillis(), i11));
    }

    public LocalDateTime withYear(int i11) {
        return withLocalMillis(getChronology().year().set(getLocalMillis(), i11));
    }

    public LocalDateTime withYearOfCentury(int i11) {
        return withLocalMillis(getChronology().yearOfCentury().set(getLocalMillis(), i11));
    }

    public LocalDateTime withYearOfEra(int i11) {
        return withLocalMillis(getChronology().yearOfEra().set(getLocalMillis(), i11));
    }

    public Property year() {
        return new Property(this, getChronology().year());
    }

    public Property yearOfCentury() {
        return new Property(this, getChronology().yearOfCentury());
    }

    public Property yearOfEra() {
        return new Property(this, getChronology().yearOfEra());
    }

    public LocalDateTime(DateTimeZone dateTimeZone) {
        this(c.b(), ISOChronology.getInstance(dateTimeZone));
    }

    public static LocalDateTime now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new LocalDateTime(dateTimeZone);
        }
        throw new NullPointerException("Zone must not be null");
    }

    public static LocalDateTime parse(String str, org.joda.time.format.b bVar) {
        return bVar.h(str);
    }

    @Override // org.joda.time.base.e, java.lang.Comparable
    public int compareTo(k kVar) {
        if (this == kVar) {
            return 0;
        }
        if (kVar instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) kVar;
            if (this.iChronology.equals(localDateTime.iChronology)) {
                long j11 = this.iLocalMillis;
                long j12 = localDateTime.iLocalMillis;
                if (j11 < j12) {
                    return -1;
                }
                return j11 == j12 ? 0 : 1;
            }
        }
        return super.compareTo(kVar);
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        if (durationFieldType == null) {
            return false;
        }
        return durationFieldType.getField(getChronology()).isSupported();
    }

    public LocalDateTime minus(l lVar) {
        return withPeriodAdded(lVar, -1);
    }

    public LocalDateTime plus(l lVar) {
        return withPeriodAdded(lVar, 1);
    }

    public DateTime toDateTime(DateTimeZone dateTimeZone) {
        return new DateTime(getYear(), getMonthOfYear(), getDayOfMonth(), getHourOfDay(), getMinuteOfHour(), getSecondOfMinute(), getMillisOfSecond(), this.iChronology.withZone(c.m(dateTimeZone)));
    }

    public String toString(String str) {
        return str == null ? toString() : org.joda.time.format.a.e(str).l(this);
    }

    public LocalDateTime(a aVar) {
        this(c.b(), aVar);
    }

    public LocalDateTime(long j11) {
        this(j11, ISOChronology.getInstance());
    }

    public static LocalDateTime now(a aVar) {
        if (aVar != null) {
            return new LocalDateTime(aVar);
        }
        throw new NullPointerException("Chronology must not be null");
    }

    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.e(str).v(locale).l(this);
    }

    public LocalDateTime(long j11, DateTimeZone dateTimeZone) {
        this(j11, ISOChronology.getInstance(dateTimeZone));
    }

    public LocalDateTime(long j11, a aVar) {
        a aVarC = c.c(aVar);
        this.iLocalMillis = aVarC.getZone().getMillisKeepLocal(DateTimeZone.UTC, j11);
        this.iChronology = aVarC.withUTC();
    }

    public Date toDate(TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.clear();
        calendar.set(getYear(), getMonthOfYear() - 1, getDayOfMonth(), getHourOfDay(), getMinuteOfHour(), getSecondOfMinute());
        Date time = calendar.getTime();
        time.setTime(time.getTime() + ((long) getMillisOfSecond()));
        return correctDstTransition(time, timeZone);
    }

    public LocalDateTime(Object obj) {
        this(obj, (a) null);
    }

    public LocalDateTime(Object obj, DateTimeZone dateTimeZone) {
        nk0.l lVarE = nk0.d.b().e(obj);
        a aVarC = c.c(lVarE.b(obj, dateTimeZone));
        a aVarWithUTC = aVarC.withUTC();
        this.iChronology = aVarWithUTC;
        int[] iArrF = lVarE.f(this, obj, aVarC, org.joda.time.format.i.l());
        this.iLocalMillis = aVarWithUTC.getDateTimeMillis(iArrF[0], iArrF[1], iArrF[2], iArrF[3]);
    }

    public LocalDateTime(Object obj, a aVar) {
        nk0.l lVarE = nk0.d.b().e(obj);
        a aVarC = c.c(lVarE.a(obj, aVar));
        a aVarWithUTC = aVarC.withUTC();
        this.iChronology = aVarWithUTC;
        int[] iArrF = lVarE.f(this, obj, aVarC, org.joda.time.format.i.l());
        this.iLocalMillis = aVarWithUTC.getDateTimeMillis(iArrF[0], iArrF[1], iArrF[2], iArrF[3]);
    }

    public LocalDateTime(int i11, int i12, int i13, int i14, int i15) {
        this(i11, i12, i13, i14, i15, 0, 0, ISOChronology.getInstanceUTC());
    }

    public LocalDateTime(int i11, int i12, int i13, int i14, int i15, int i16) {
        this(i11, i12, i13, i14, i15, i16, 0, ISOChronology.getInstanceUTC());
    }

    public LocalDateTime(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this(i11, i12, i13, i14, i15, i16, i17, ISOChronology.getInstanceUTC());
    }

    public LocalDateTime(int i11, int i12, int i13, int i14, int i15, int i16, int i17, a aVar) {
        a aVarWithUTC = c.c(aVar).withUTC();
        long dateTimeMillis = aVarWithUTC.getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17);
        this.iChronology = aVarWithUTC;
        this.iLocalMillis = dateTimeMillis;
    }
}
