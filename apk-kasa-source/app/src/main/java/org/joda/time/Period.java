package org.joda.time;

import org.joda.convert.FromString;
import org.joda.time.base.BasePeriod;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.n;

/* JADX INFO: loaded from: classes8.dex */
public final class Period extends BasePeriod {
    public static final Period ZERO = new Period();
    private static final long serialVersionUID = 741052353876488155L;

    public Period() {
        super(0L, (PeriodType) null, (a) null);
    }

    private void checkYearsAndMonths(String str) {
        if (getMonths() != 0) {
            throw new UnsupportedOperationException("Cannot convert to " + str + " as this period contains months and months vary in length");
        }
        if (getYears() == 0) {
            return;
        }
        throw new UnsupportedOperationException("Cannot convert to " + str + " as this period contains years and years vary in length");
    }

    public static Period days(int i11) {
        return new Period(new int[]{0, 0, 0, i11, 0, 0, 0, 0}, PeriodType.standard());
    }

    public static Period fieldDifference(k kVar, k kVar2) {
        if (kVar == null || kVar2 == null) {
            throw new IllegalArgumentException("ReadablePartial objects must not be null");
        }
        if (kVar.size() != kVar2.size()) {
            throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
        }
        DurationFieldType[] durationFieldTypeArr = new DurationFieldType[kVar.size()];
        int[] iArr = new int[kVar.size()];
        int size = kVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (kVar.getFieldType(i11) != kVar2.getFieldType(i11)) {
                throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
            }
            DurationFieldType durationType = kVar.getFieldType(i11).getDurationType();
            durationFieldTypeArr[i11] = durationType;
            if (i11 > 0 && durationFieldTypeArr[i11 - 1] == durationType) {
                throw new IllegalArgumentException("ReadablePartial objects must not have overlapping fields");
            }
            iArr[i11] = kVar2.getValue(i11) - kVar.getValue(i11);
        }
        return new Period(iArr, PeriodType.forFields(durationFieldTypeArr));
    }

    public static Period hours(int i11) {
        return new Period(new int[]{0, 0, 0, 0, i11, 0, 0, 0}, PeriodType.standard());
    }

    public static Period millis(int i11) {
        return new Period(new int[]{0, 0, 0, 0, 0, 0, 0, i11}, PeriodType.standard());
    }

    public static Period minutes(int i11) {
        return new Period(new int[]{0, 0, 0, 0, 0, i11, 0, 0}, PeriodType.standard());
    }

    public static Period months(int i11) {
        return new Period(new int[]{0, i11, 0, 0, 0, 0, 0, 0}, PeriodType.standard());
    }

    @FromString
    public static Period parse(String str) {
        return parse(str, org.joda.time.format.j.a());
    }

    public static Period seconds(int i11) {
        return new Period(new int[]{0, 0, 0, 0, 0, 0, i11, 0}, PeriodType.standard());
    }

    public static Period weeks(int i11) {
        return new Period(new int[]{0, 0, i11, 0, 0, 0, 0, 0}, PeriodType.standard());
    }

    public static Period years(int i11) {
        return new Period(new int[]{i11, 0, 0, 0, 0, 0, 0, 0}, PeriodType.standard());
    }

    public int getDays() {
        return getPeriodType().getIndexedField(this, PeriodType.DAY_INDEX);
    }

    public int getHours() {
        return getPeriodType().getIndexedField(this, PeriodType.HOUR_INDEX);
    }

    public int getMillis() {
        return getPeriodType().getIndexedField(this, PeriodType.MILLI_INDEX);
    }

    public int getMinutes() {
        return getPeriodType().getIndexedField(this, PeriodType.MINUTE_INDEX);
    }

    public int getMonths() {
        return getPeriodType().getIndexedField(this, PeriodType.MONTH_INDEX);
    }

    public int getSeconds() {
        return getPeriodType().getIndexedField(this, PeriodType.SECOND_INDEX);
    }

    public int getWeeks() {
        return getPeriodType().getIndexedField(this, PeriodType.WEEK_INDEX);
    }

    public int getYears() {
        return getPeriodType().getIndexedField(this, PeriodType.YEAR_INDEX);
    }

    public Period minus(l lVar) {
        if (lVar == null) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.YEAR_INDEX, values, -lVar.get(DurationFieldType.YEARS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MONTH_INDEX, values, -lVar.get(DurationFieldType.MONTHS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.WEEK_INDEX, values, -lVar.get(DurationFieldType.WEEKS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.DAY_INDEX, values, -lVar.get(DurationFieldType.DAYS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.HOUR_INDEX, values, -lVar.get(DurationFieldType.HOURS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MINUTE_INDEX, values, -lVar.get(DurationFieldType.MINUTES_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.SECOND_INDEX, values, -lVar.get(DurationFieldType.SECONDS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MILLI_INDEX, values, -lVar.get(DurationFieldType.MILLIS_TYPE));
        return new Period(values, getPeriodType());
    }

    public Period minusDays(int i11) {
        return plusDays(-i11);
    }

    public Period minusHours(int i11) {
        return plusHours(-i11);
    }

    public Period minusMillis(int i11) {
        return plusMillis(-i11);
    }

    public Period minusMinutes(int i11) {
        return plusMinutes(-i11);
    }

    public Period minusMonths(int i11) {
        return plusMonths(-i11);
    }

    public Period minusSeconds(int i11) {
        return plusSeconds(-i11);
    }

    public Period minusWeeks(int i11) {
        return plusWeeks(-i11);
    }

    public Period minusYears(int i11) {
        return plusYears(-i11);
    }

    public Period multipliedBy(int i11) {
        if (this == ZERO || i11 == 1) {
            return this;
        }
        int[] values = getValues();
        for (int i12 = 0; i12 < values.length; i12++) {
            values[i12] = org.joda.time.field.e.h(values[i12], i11);
        }
        return new Period(values, getPeriodType());
    }

    public Period negated() {
        return multipliedBy(-1);
    }

    public Period normalizedStandard() {
        return normalizedStandard(PeriodType.standard());
    }

    public Period plus(l lVar) {
        if (lVar == null) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.YEAR_INDEX, values, lVar.get(DurationFieldType.YEARS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MONTH_INDEX, values, lVar.get(DurationFieldType.MONTHS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.WEEK_INDEX, values, lVar.get(DurationFieldType.WEEKS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.DAY_INDEX, values, lVar.get(DurationFieldType.DAYS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.HOUR_INDEX, values, lVar.get(DurationFieldType.HOURS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MINUTE_INDEX, values, lVar.get(DurationFieldType.MINUTES_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.SECOND_INDEX, values, lVar.get(DurationFieldType.SECONDS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MILLI_INDEX, values, lVar.get(DurationFieldType.MILLIS_TYPE));
        return new Period(values, getPeriodType());
    }

    public Period plusDays(int i11) {
        if (i11 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.DAY_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period plusHours(int i11) {
        if (i11 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.HOUR_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period plusMillis(int i11) {
        if (i11 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.MILLI_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period plusMinutes(int i11) {
        if (i11 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.MINUTE_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period plusMonths(int i11) {
        if (i11 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.MONTH_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period plusSeconds(int i11) {
        if (i11 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.SECOND_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period plusWeeks(int i11) {
        if (i11 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.WEEK_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period plusYears(int i11) {
        if (i11 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.YEAR_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Days toStandardDays() {
        checkYearsAndMonths("Days");
        return Days.days(org.joda.time.field.e.m(org.joda.time.field.e.e(org.joda.time.field.e.e((((((long) getMillis()) + (((long) getSeconds()) * 1000)) + (((long) getMinutes()) * 60000)) + (((long) getHours()) * 3600000)) / 86400000, getDays()), ((long) getWeeks()) * 7)));
    }

    public Duration toStandardDuration() {
        checkYearsAndMonths("Duration");
        return new Duration(((long) getMillis()) + (((long) getSeconds()) * 1000) + (((long) getMinutes()) * 60000) + (((long) getHours()) * 3600000) + (((long) getDays()) * 86400000) + (((long) getWeeks()) * 604800000));
    }

    public Hours toStandardHours() {
        checkYearsAndMonths("Hours");
        return Hours.hours(org.joda.time.field.e.m(org.joda.time.field.e.e(org.joda.time.field.e.e(org.joda.time.field.e.e(((((long) getMillis()) + (((long) getSeconds()) * 1000)) + (((long) getMinutes()) * 60000)) / 3600000, getHours()), ((long) getDays()) * 24), ((long) getWeeks()) * 168)));
    }

    public Minutes toStandardMinutes() {
        checkYearsAndMonths("Minutes");
        return Minutes.minutes(org.joda.time.field.e.m(org.joda.time.field.e.e(org.joda.time.field.e.e(org.joda.time.field.e.e(org.joda.time.field.e.e((((long) getMillis()) + (((long) getSeconds()) * 1000)) / 60000, getMinutes()), ((long) getHours()) * 60), ((long) getDays()) * 1440), ((long) getWeeks()) * 10080)));
    }

    public Seconds toStandardSeconds() {
        checkYearsAndMonths("Seconds");
        return Seconds.seconds(org.joda.time.field.e.m(org.joda.time.field.e.e(org.joda.time.field.e.e(org.joda.time.field.e.e(org.joda.time.field.e.e(org.joda.time.field.e.e(getMillis() / 1000, getSeconds()), ((long) getMinutes()) * 60), ((long) getHours()) * 3600), ((long) getDays()) * 86400), ((long) getWeeks()) * 604800)));
    }

    public Weeks toStandardWeeks() {
        checkYearsAndMonths("Weeks");
        return Weeks.weeks(org.joda.time.field.e.m(((long) getWeeks()) + (((((((long) getMillis()) + (((long) getSeconds()) * 1000)) + (((long) getMinutes()) * 60000)) + (((long) getHours()) * 3600000)) + (((long) getDays()) * 86400000)) / 604800000)));
    }

    public Period withDays(int i11) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.DAY_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period withField(DurationFieldType durationFieldType, int i11) {
        if (durationFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        int[] values = getValues();
        super.setFieldInto(values, durationFieldType, i11);
        return new Period(values, getPeriodType());
    }

    public Period withFieldAdded(DurationFieldType durationFieldType, int i11) {
        if (durationFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        if (i11 == 0) {
            return this;
        }
        int[] values = getValues();
        super.addFieldInto(values, durationFieldType, i11);
        return new Period(values, getPeriodType());
    }

    public Period withFields(l lVar) {
        return lVar == null ? this : new Period(super.mergePeriodInto(getValues(), lVar), getPeriodType());
    }

    public Period withHours(int i11) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.HOUR_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period withMillis(int i11) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.MILLI_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period withMinutes(int i11) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.MINUTE_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period withMonths(int i11) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.MONTH_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period withPeriodType(PeriodType periodType) {
        PeriodType periodTypeK = c.k(periodType);
        return periodTypeK.equals(getPeriodType()) ? this : new Period(this, periodTypeK);
    }

    public Period withSeconds(int i11) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.SECOND_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period withWeeks(int i11) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.WEEK_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period withYears(int i11) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.YEAR_INDEX, values, i11);
        return new Period(values, getPeriodType());
    }

    public Period(int i11, int i12, int i13, int i14) {
        super(0, 0, 0, 0, i11, i12, i13, i14, PeriodType.standard());
    }

    public static Period parse(String str, n nVar) {
        return nVar.h(str);
    }

    public Period normalizedStandard(PeriodType periodType) {
        PeriodType periodTypeK = c.k(periodType);
        Period period = new Period(((long) getMillis()) + (((long) getSeconds()) * 1000) + (((long) getMinutes()) * 60000) + (((long) getHours()) * 3600000) + (((long) getDays()) * 86400000) + (((long) getWeeks()) * 604800000), periodTypeK, ISOChronology.getInstanceUTC());
        int years = getYears();
        int months = getMonths();
        if (years != 0 || months != 0) {
            long j11 = (((long) years) * 12) + ((long) months);
            if (periodTypeK.isSupported(DurationFieldType.YEARS_TYPE)) {
                int iM = org.joda.time.field.e.m(j11 / 12);
                period = period.withYears(iM);
                j11 -= (long) (iM * 12);
            }
            if (periodTypeK.isSupported(DurationFieldType.MONTHS_TYPE)) {
                int iM2 = org.joda.time.field.e.m(j11);
                j11 -= (long) iM2;
                period = period.withMonths(iM2);
            }
            if (j11 != 0) {
                throw new UnsupportedOperationException("Unable to normalize as PeriodType is missing either years or months but period has a month/year amount: " + toString());
            }
        }
        return period;
    }

    public Period(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        super(i11, i12, i13, i14, i15, i16, i17, i18, PeriodType.standard());
    }

    public Period(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, PeriodType periodType) {
        super(i11, i12, i13, i14, i15, i16, i17, i18, periodType);
    }

    public Period(long j11) {
        super(j11);
    }

    public Period(long j11, PeriodType periodType) {
        super(j11, periodType, (a) null);
    }

    public Period(long j11, a aVar) {
        super(j11, (PeriodType) null, aVar);
    }

    public Period(long j11, PeriodType periodType, a aVar) {
        super(j11, periodType, aVar);
    }

    public Period(long j11, long j12) {
        super(j11, j12, null, null);
    }

    public Period(long j11, long j12, PeriodType periodType) {
        super(j11, j12, periodType, null);
    }

    public Period(long j11, long j12, a aVar) {
        super(j11, j12, null, aVar);
    }

    public Period(long j11, long j12, PeriodType periodType, a aVar) {
        super(j11, j12, periodType, aVar);
    }

    public Period(i iVar, i iVar2) {
        super(iVar, iVar2, (PeriodType) null);
    }

    public Period(i iVar, i iVar2, PeriodType periodType) {
        super(iVar, iVar2, periodType);
    }

    public Period(k kVar, k kVar2) {
        super(kVar, kVar2, (PeriodType) null);
    }

    public Period(k kVar, k kVar2, PeriodType periodType) {
        super(kVar, kVar2, periodType);
    }

    public Period(i iVar, h hVar) {
        super(iVar, hVar, (PeriodType) null);
    }

    public Period(i iVar, h hVar, PeriodType periodType) {
        super(iVar, hVar, periodType);
    }

    public Period(h hVar, i iVar) {
        super(hVar, iVar, (PeriodType) null);
    }

    public Period(h hVar, i iVar, PeriodType periodType) {
        super(hVar, iVar, periodType);
    }

    public Period(Object obj) {
        super(obj, (PeriodType) null, (a) null);
    }

    public Period(Object obj, PeriodType periodType) {
        super(obj, periodType, (a) null);
    }

    public Period(Object obj, a aVar) {
        super(obj, (PeriodType) null, aVar);
    }

    public Period(Object obj, PeriodType periodType, a aVar) {
        super(obj, periodType, aVar);
    }

    @Override // org.joda.time.base.f
    public Period toPeriod() {
        return this;
    }

    private Period(int[] iArr, PeriodType periodType) {
        super(iArr, periodType);
    }
}
