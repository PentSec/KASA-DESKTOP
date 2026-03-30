package org.joda.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.field.AbstractReadableInstantFieldProperty;

/* JADX INFO: loaded from: classes8.dex */
public final class LocalTime extends org.joda.time.base.g implements Serializable {
    private static final int HOUR_OF_DAY = 0;
    public static final LocalTime MIDNIGHT = new LocalTime(0, 0, 0, 0);
    private static final int MILLIS_OF_SECOND = 3;
    private static final int MINUTE_OF_HOUR = 1;
    private static final int SECOND_OF_MINUTE = 2;
    private static final Set<DurationFieldType> TIME_DURATION_TYPES;
    private static final long serialVersionUID = -12873158713873L;
    private final a iChronology;
    private final long iLocalMillis;

    public static final class Property extends AbstractReadableInstantFieldProperty {
        private static final long serialVersionUID = -325842547277223L;
        private transient b iField;
        private transient LocalTime iInstant;

        Property(LocalTime localTime, b bVar) {
            this.iInstant = localTime;
            this.iField = bVar;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.iInstant = (LocalTime) objectInputStream.readObject();
            this.iField = ((DateTimeFieldType) objectInputStream.readObject()).getField(this.iInstant.getChronology());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.iInstant);
            objectOutputStream.writeObject(this.iField.getType());
        }

        public LocalTime addCopy(int i11) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.add(localTime.getLocalMillis(), i11));
        }

        public LocalTime addNoWrapToCopy(int i11) {
            long jAdd = this.iField.add(this.iInstant.getLocalMillis(), i11);
            if (this.iInstant.getChronology().millisOfDay().get(jAdd) == jAdd) {
                return this.iInstant.withLocalMillis(jAdd);
            }
            throw new IllegalArgumentException("The addition exceeded the boundaries of LocalTime");
        }

        public LocalTime addWrapFieldToCopy(int i11) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.addWrapField(localTime.getLocalMillis(), i11));
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        protected a getChronology() {
            return this.iInstant.getChronology();
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public b getField() {
            return this.iField;
        }

        public LocalTime getLocalTime() {
            return this.iInstant;
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        protected long getMillis() {
            return this.iInstant.getLocalMillis();
        }

        public LocalTime roundCeilingCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundCeiling(localTime.getLocalMillis()));
        }

        public LocalTime roundFloorCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundFloor(localTime.getLocalMillis()));
        }

        public LocalTime roundHalfCeilingCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundHalfCeiling(localTime.getLocalMillis()));
        }

        public LocalTime roundHalfEvenCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundHalfEven(localTime.getLocalMillis()));
        }

        public LocalTime roundHalfFloorCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundHalfFloor(localTime.getLocalMillis()));
        }

        public LocalTime setCopy(int i11) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.set(localTime.getLocalMillis(), i11));
        }

        public LocalTime withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public LocalTime withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public LocalTime addCopy(long j11) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.add(localTime.getLocalMillis(), j11));
        }

        public LocalTime setCopy(String str, Locale locale) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.set(localTime.getLocalMillis(), str, locale));
        }

        public LocalTime setCopy(String str) {
            return setCopy(str, null);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        TIME_DURATION_TYPES = hashSet;
        hashSet.add(DurationFieldType.millis());
        hashSet.add(DurationFieldType.seconds());
        hashSet.add(DurationFieldType.minutes());
        hashSet.add(DurationFieldType.hours());
    }

    public LocalTime() {
        this(c.b(), ISOChronology.getInstance());
    }

    public static LocalTime fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new LocalTime(calendar.get(11), calendar.get(12), calendar.get(13), calendar.get(14));
        }
        throw new IllegalArgumentException("The calendar must not be null");
    }

    public static LocalTime fromDateFields(Date date) {
        if (date != null) {
            return new LocalTime(date.getHours(), date.getMinutes(), date.getSeconds(), (((int) (date.getTime() % 1000)) + 1000) % 1000);
        }
        throw new IllegalArgumentException("The date must not be null");
    }

    public static LocalTime fromMillisOfDay(long j11) {
        return fromMillisOfDay(j11, null);
    }

    public static LocalTime now() {
        return new LocalTime();
    }

    @FromString
    public static LocalTime parse(String str) {
        return parse(str, org.joda.time.format.i.n());
    }

    private Object readResolve() {
        a aVar = this.iChronology;
        return aVar == null ? new LocalTime(this.iLocalMillis, ISOChronology.getInstanceUTC()) : !DateTimeZone.UTC.equals(aVar.getZone()) ? new LocalTime(this.iLocalMillis, this.iChronology.withUTC()) : this;
    }

    @Override // org.joda.time.base.e
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.iChronology.equals(localTime.iChronology)) {
                return this.iLocalMillis == localTime.iLocalMillis;
            }
        }
        return super.equals(obj);
    }

    @Override // org.joda.time.base.e, org.joda.time.k
    public int get(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The DateTimeFieldType must not be null");
        }
        if (isSupported(dateTimeFieldType)) {
            return dateTimeFieldType.getField(getChronology()).get(getLocalMillis());
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    @Override // org.joda.time.k
    public a getChronology() {
        return this.iChronology;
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

    public int getSecondOfMinute() {
        return getChronology().secondOfMinute().get(getLocalMillis());
    }

    @Override // org.joda.time.k
    public int getValue(int i11) {
        if (i11 == 0) {
            return getChronology().hourOfDay().get(getLocalMillis());
        }
        if (i11 == 1) {
            return getChronology().minuteOfHour().get(getLocalMillis());
        }
        if (i11 == 2) {
            return getChronology().secondOfMinute().get(getLocalMillis());
        }
        if (i11 == 3) {
            return getChronology().millisOfSecond().get(getLocalMillis());
        }
        throw new IndexOutOfBoundsException("Invalid index: " + i11);
    }

    public Property hourOfDay() {
        return new Property(this, getChronology().hourOfDay());
    }

    @Override // org.joda.time.base.e, org.joda.time.k
    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null || !isSupported(dateTimeFieldType.getDurationType())) {
            return false;
        }
        DurationFieldType rangeDurationType = dateTimeFieldType.getRangeDurationType();
        return isSupported(rangeDurationType) || rangeDurationType == DurationFieldType.days();
    }

    public Property millisOfDay() {
        return new Property(this, getChronology().millisOfDay());
    }

    public Property millisOfSecond() {
        return new Property(this, getChronology().millisOfSecond());
    }

    public LocalTime minus(l lVar) {
        return withPeriodAdded(lVar, -1);
    }

    public LocalTime minusHours(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().hours().subtract(getLocalMillis(), i11));
    }

    public LocalTime minusMillis(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().millis().subtract(getLocalMillis(), i11));
    }

    public LocalTime minusMinutes(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().minutes().subtract(getLocalMillis(), i11));
    }

    public LocalTime minusSeconds(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().seconds().subtract(getLocalMillis(), i11));
    }

    public Property minuteOfHour() {
        return new Property(this, getChronology().minuteOfHour());
    }

    public LocalTime plus(l lVar) {
        return withPeriodAdded(lVar, 1);
    }

    public LocalTime plusHours(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().hours().add(getLocalMillis(), i11));
    }

    public LocalTime plusMillis(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().millis().add(getLocalMillis(), i11));
    }

    public LocalTime plusMinutes(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().minutes().add(getLocalMillis(), i11));
    }

    public LocalTime plusSeconds(int i11) {
        return i11 == 0 ? this : withLocalMillis(getChronology().seconds().add(getLocalMillis(), i11));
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

    public DateTime toDateTimeToday() {
        return toDateTimeToday(null);
    }

    @ToString
    public String toString() {
        return org.joda.time.format.i.p().l(this);
    }

    public LocalTime withField(DateTimeFieldType dateTimeFieldType, int i11) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        if (isSupported(dateTimeFieldType)) {
            return withLocalMillis(dateTimeFieldType.getField(getChronology()).set(getLocalMillis(), i11));
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    public LocalTime withFieldAdded(DurationFieldType durationFieldType, int i11) {
        if (durationFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        if (isSupported(durationFieldType)) {
            return i11 == 0 ? this : withLocalMillis(durationFieldType.getField(getChronology()).add(getLocalMillis(), i11));
        }
        throw new IllegalArgumentException("Field '" + durationFieldType + "' is not supported");
    }

    public LocalTime withFields(k kVar) {
        return kVar == null ? this : withLocalMillis(getChronology().set(kVar, getLocalMillis()));
    }

    public LocalTime withHourOfDay(int i11) {
        return withLocalMillis(getChronology().hourOfDay().set(getLocalMillis(), i11));
    }

    LocalTime withLocalMillis(long j11) {
        return j11 == getLocalMillis() ? this : new LocalTime(j11, getChronology());
    }

    public LocalTime withMillisOfDay(int i11) {
        return withLocalMillis(getChronology().millisOfDay().set(getLocalMillis(), i11));
    }

    public LocalTime withMillisOfSecond(int i11) {
        return withLocalMillis(getChronology().millisOfSecond().set(getLocalMillis(), i11));
    }

    public LocalTime withMinuteOfHour(int i11) {
        return withLocalMillis(getChronology().minuteOfHour().set(getLocalMillis(), i11));
    }

    public LocalTime withPeriodAdded(l lVar, int i11) {
        return (lVar == null || i11 == 0) ? this : withLocalMillis(getChronology().add(lVar, getLocalMillis(), i11));
    }

    public LocalTime withSecondOfMinute(int i11) {
        return withLocalMillis(getChronology().secondOfMinute().set(getLocalMillis(), i11));
    }

    public LocalTime(DateTimeZone dateTimeZone) {
        this(c.b(), ISOChronology.getInstance(dateTimeZone));
    }

    public static LocalTime fromMillisOfDay(long j11, a aVar) {
        return new LocalTime(j11, c.c(aVar).withUTC());
    }

    public static LocalTime now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new LocalTime(dateTimeZone);
        }
        throw new NullPointerException("Zone must not be null");
    }

    public static LocalTime parse(String str, org.joda.time.format.b bVar) {
        return bVar.i(str);
    }

    @Override // org.joda.time.base.e, java.lang.Comparable
    public int compareTo(k kVar) {
        if (this == kVar) {
            return 0;
        }
        if (kVar instanceof LocalTime) {
            LocalTime localTime = (LocalTime) kVar;
            if (this.iChronology.equals(localTime.iChronology)) {
                long j11 = this.iLocalMillis;
                long j12 = localTime.iLocalMillis;
                if (j11 < j12) {
                    return -1;
                }
                return j11 == j12 ? 0 : 1;
            }
        }
        return super.compareTo(kVar);
    }

    public DateTime toDateTimeToday(DateTimeZone dateTimeZone) {
        a aVarWithZone = getChronology().withZone(dateTimeZone);
        return new DateTime(aVarWithZone.set(this, c.b()), aVarWithZone);
    }

    public String toString(String str) {
        return str == null ? toString() : org.joda.time.format.a.e(str).l(this);
    }

    public LocalTime(a aVar) {
        this(c.b(), aVar);
    }

    public LocalTime(long j11) {
        this(j11, ISOChronology.getInstance());
    }

    public static LocalTime now(a aVar) {
        if (aVar != null) {
            return new LocalTime(aVar);
        }
        throw new NullPointerException("Chronology must not be null");
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        if (durationFieldType == null) {
            return false;
        }
        d field = durationFieldType.getField(getChronology());
        if (TIME_DURATION_TYPES.contains(durationFieldType) || field.getUnitMillis() < getChronology().days().getUnitMillis()) {
            return field.isSupported();
        }
        return false;
    }

    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.e(str).v(locale).l(this);
    }

    public LocalTime(long j11, DateTimeZone dateTimeZone) {
        this(j11, ISOChronology.getInstance(dateTimeZone));
    }

    public LocalTime(long j11, a aVar) {
        a aVarC = c.c(aVar);
        long millisKeepLocal = aVarC.getZone().getMillisKeepLocal(DateTimeZone.UTC, j11);
        a aVarWithUTC = aVarC.withUTC();
        this.iLocalMillis = aVarWithUTC.millisOfDay().get(millisKeepLocal);
        this.iChronology = aVarWithUTC;
    }

    public LocalTime(Object obj) {
        this(obj, (a) null);
    }

    public LocalTime(Object obj, DateTimeZone dateTimeZone) {
        nk0.l lVarE = nk0.d.b().e(obj);
        a aVarC = c.c(lVarE.b(obj, dateTimeZone));
        a aVarWithUTC = aVarC.withUTC();
        this.iChronology = aVarWithUTC;
        int[] iArrF = lVarE.f(this, obj, aVarC, org.joda.time.format.i.n());
        this.iLocalMillis = aVarWithUTC.getDateTimeMillis(0L, iArrF[0], iArrF[1], iArrF[2], iArrF[3]);
    }

    public LocalTime(Object obj, a aVar) {
        nk0.l lVarE = nk0.d.b().e(obj);
        a aVarC = c.c(lVarE.a(obj, aVar));
        a aVarWithUTC = aVarC.withUTC();
        this.iChronology = aVarWithUTC;
        int[] iArrF = lVarE.f(this, obj, aVarC, org.joda.time.format.i.n());
        this.iLocalMillis = aVarWithUTC.getDateTimeMillis(0L, iArrF[0], iArrF[1], iArrF[2], iArrF[3]);
    }

    public LocalTime(int i11, int i12) {
        this(i11, i12, 0, 0, ISOChronology.getInstanceUTC());
    }

    public LocalTime(int i11, int i12, int i13) {
        this(i11, i12, i13, 0, ISOChronology.getInstanceUTC());
    }

    public LocalTime(int i11, int i12, int i13, int i14) {
        this(i11, i12, i13, i14, ISOChronology.getInstanceUTC());
    }

    public LocalTime(int i11, int i12, int i13, int i14, a aVar) {
        a aVarWithUTC = c.c(aVar).withUTC();
        long dateTimeMillis = aVarWithUTC.getDateTimeMillis(0L, i11, i12, i13, i14);
        this.iChronology = aVarWithUTC;
        this.iLocalMillis = dateTimeMillis;
    }
}
