package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;
import org.joda.time.field.ImpreciseDateTimeField;

/* JADX INFO: compiled from: BasicMonthOfYearDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
class c extends ImpreciseDateTimeField {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BasicChronology f85571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f85572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f85573f;

    c(BasicChronology basicChronology, int i11) {
        super(DateTimeFieldType.monthOfYear(), basicChronology.getAverageMillisPerMonth());
        this.f85571d = basicChronology;
        this.f85572e = basicChronology.getMaxMonth();
        this.f85573f = i11;
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.b, org.joda.time.b
    public long add(long j11, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (i11 == 0) {
            return j11;
        }
        long millisOfDay = this.f85571d.getMillisOfDay(j11);
        int year = this.f85571d.getYear(j11);
        int monthOfYear = this.f85571d.getMonthOfYear(j11, year);
        int i17 = monthOfYear - 1;
        int i18 = i17 + i11;
        if (monthOfYear <= 0 || i18 >= 0) {
            i12 = year;
        } else {
            if (Math.signum(this.f85572e + i11) == Math.signum(i11)) {
                i15 = year - 1;
                i16 = i11 + this.f85572e;
            } else {
                i15 = year + 1;
                i16 = i11 - this.f85572e;
            }
            int i19 = i15;
            i18 = i16 + i17;
            i12 = i19;
        }
        if (i18 >= 0) {
            int i21 = this.f85572e;
            i13 = i12 + (i18 / i21);
            i14 = (i18 % i21) + 1;
        } else {
            i13 = (i12 + (i18 / this.f85572e)) - 1;
            int iAbs = Math.abs(i18);
            int i22 = this.f85572e;
            int i23 = iAbs % i22;
            if (i23 == 0) {
                i23 = i22;
            }
            i14 = (i22 - i23) + 1;
            if (i14 == 1) {
                i13++;
            }
        }
        int dayOfMonth = this.f85571d.getDayOfMonth(j11, year, monthOfYear);
        int daysInYearMonth = this.f85571d.getDaysInYearMonth(i13, i14);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return this.f85571d.getYearMonthDayMillis(i13, i14, dayOfMonth) + millisOfDay;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long addWrapField(long j11, int i11) {
        return set(j11, org.joda.time.field.e.c(get(j11), i11, 1, this.f85572e));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return this.f85571d.getMonthOfYear(j11);
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.b, org.joda.time.b
    public long getDifferenceAsLong(long j11, long j12) {
        if (j11 < j12) {
            return -getDifference(j12, j11);
        }
        int year = this.f85571d.getYear(j11);
        int monthOfYear = this.f85571d.getMonthOfYear(j11, year);
        int year2 = this.f85571d.getYear(j12);
        int monthOfYear2 = this.f85571d.getMonthOfYear(j12, year2);
        long j13 = ((((long) (year - year2)) * ((long) this.f85572e)) + ((long) monthOfYear)) - ((long) monthOfYear2);
        int dayOfMonth = this.f85571d.getDayOfMonth(j11, year, monthOfYear);
        if (dayOfMonth == this.f85571d.getDaysInYearMonth(year, monthOfYear) && this.f85571d.getDayOfMonth(j12, year2, monthOfYear2) > dayOfMonth) {
            j12 = this.f85571d.dayOfMonth().set(j12, dayOfMonth);
        }
        return j11 - this.f85571d.getYearMonthMillis(year, monthOfYear) < j12 - this.f85571d.getYearMonthMillis(year2, monthOfYear2) ? j13 - 1 : j13;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getLeapAmount(long j11) {
        return isLeap(j11) ? 1 : 0;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getLeapDurationField() {
        return this.f85571d.days();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return this.f85572e;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f85571d.years();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public boolean isLeap(long j11) {
        int year = this.f85571d.getYear(j11);
        return this.f85571d.isLeapYear(year) && this.f85571d.getMonthOfYear(j11, year) == this.f85573f;
    }

    @Override // org.joda.time.b
    public boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long remainder(long j11) {
        return j11 - roundFloor(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundFloor(long j11) {
        int year = this.f85571d.getYear(j11);
        return this.f85571d.getYearMonthMillis(year, this.f85571d.getMonthOfYear(j11, year));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        org.joda.time.field.e.n(this, i11, 1, this.f85572e);
        int year = this.f85571d.getYear(j11);
        int dayOfMonth = this.f85571d.getDayOfMonth(j11, year);
        int daysInYearMonth = this.f85571d.getDaysInYearMonth(year, i11);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return this.f85571d.getYearMonthDayMillis(year, i11, dayOfMonth) + ((long) this.f85571d.getMillisOfDay(j11));
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.b, org.joda.time.b
    public long add(long j11, long j12) {
        long j13;
        long j14;
        int i11 = (int) j12;
        if (i11 == j12) {
            return add(j11, i11);
        }
        long millisOfDay = this.f85571d.getMillisOfDay(j11);
        int year = this.f85571d.getYear(j11);
        int monthOfYear = this.f85571d.getMonthOfYear(j11, year);
        long j15 = ((long) (monthOfYear - 1)) + j12;
        if (j15 >= 0) {
            int i12 = this.f85572e;
            j13 = ((long) year) + (j15 / ((long) i12));
            j14 = (j15 % ((long) i12)) + 1;
        } else {
            j13 = (((long) year) + (j15 / ((long) this.f85572e))) - 1;
            long jAbs = Math.abs(j15);
            int i13 = this.f85572e;
            int i14 = (int) (jAbs % ((long) i13));
            if (i14 == 0) {
                i14 = i13;
            }
            j14 = (i13 - i14) + 1;
            if (j14 == 1) {
                j13++;
            }
        }
        if (j13 >= this.f85571d.getMinYear() && j13 <= this.f85571d.getMaxYear()) {
            int i15 = (int) j13;
            int i16 = (int) j14;
            int dayOfMonth = this.f85571d.getDayOfMonth(j11, year, monthOfYear);
            int daysInYearMonth = this.f85571d.getDaysInYearMonth(i15, i16);
            if (dayOfMonth > daysInYearMonth) {
                dayOfMonth = daysInYearMonth;
            }
            return this.f85571d.getYearMonthDayMillis(i15, i16, dayOfMonth) + millisOfDay;
        }
        throw new IllegalArgumentException("Magnitude of add amount is too large: " + j12);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int[] add(org.joda.time.k kVar, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            return iArr;
        }
        if (kVar.size() > 0 && kVar.getFieldType(0).equals(DateTimeFieldType.monthOfYear()) && i11 == 0) {
            return set(kVar, 0, iArr, ((((iArr[0] - 1) + (i12 % 12)) + 12) % 12) + 1);
        }
        if (org.joda.time.c.n(kVar)) {
            int size = kVar.size();
            long j11 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                j11 = kVar.getFieldType(i13).getField(this.f85571d).set(j11, iArr[i13]);
            }
            return this.f85571d.get(kVar, add(j11, i12));
        }
        return super.add(kVar, i11, iArr, i12);
    }
}
