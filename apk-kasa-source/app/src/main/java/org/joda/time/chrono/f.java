package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;
import org.joda.time.field.ImpreciseDateTimeField;

/* JADX INFO: compiled from: BasicWeekyearDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
final class f extends ImpreciseDateTimeField {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BasicChronology f85576d;

    f(BasicChronology basicChronology) {
        super(DateTimeFieldType.weekyear(), basicChronology.getAverageMillisPerYear());
        this.f85576d = basicChronology;
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.b, org.joda.time.b
    public long add(long j11, int i11) {
        return i11 == 0 ? j11 : set(j11, get(j11) + i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long addWrapField(long j11, int i11) {
        return add(j11, i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return this.f85576d.getWeekyear(j11);
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.b, org.joda.time.b
    public long getDifferenceAsLong(long j11, long j12) {
        if (j11 < j12) {
            return -getDifference(j12, j11);
        }
        int i11 = get(j11);
        int i12 = get(j12);
        long jRemainder = remainder(j11);
        long jRemainder2 = remainder(j12);
        if (jRemainder2 >= 31449600000L && this.f85576d.getWeeksInYear(i11) <= 52) {
            jRemainder2 -= 604800000;
        }
        int i13 = i11 - i12;
        if (jRemainder < jRemainder2) {
            i13--;
        }
        return i13;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getLeapAmount(long j11) {
        BasicChronology basicChronology = this.f85576d;
        return basicChronology.getWeeksInYear(basicChronology.getWeekyear(j11)) - 52;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getLeapDurationField() {
        return this.f85576d.weeks();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return this.f85576d.getMaxYear();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return this.f85576d.getMinYear();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return null;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public boolean isLeap(long j11) {
        BasicChronology basicChronology = this.f85576d;
        return basicChronology.getWeeksInYear(basicChronology.getWeekyear(j11)) > 52;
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
        long jRoundFloor = this.f85576d.weekOfWeekyear().roundFloor(j11);
        int weekOfWeekyear = this.f85576d.getWeekOfWeekyear(jRoundFloor);
        return weekOfWeekyear > 1 ? jRoundFloor - (((long) (weekOfWeekyear - 1)) * 604800000) : jRoundFloor;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        org.joda.time.field.e.n(this, Math.abs(i11), this.f85576d.getMinYear(), this.f85576d.getMaxYear());
        int i12 = get(j11);
        if (i12 == i11) {
            return j11;
        }
        int dayOfWeek = this.f85576d.getDayOfWeek(j11);
        int weeksInYear = this.f85576d.getWeeksInYear(i12);
        int weeksInYear2 = this.f85576d.getWeeksInYear(i11);
        if (weeksInYear2 < weeksInYear) {
            weeksInYear = weeksInYear2;
        }
        int weekOfWeekyear = this.f85576d.getWeekOfWeekyear(j11);
        if (weekOfWeekyear <= weeksInYear) {
            weeksInYear = weekOfWeekyear;
        }
        long year = this.f85576d.setYear(j11, i11);
        int i13 = get(year);
        if (i13 < i11) {
            year += 604800000;
        } else if (i13 > i11) {
            year -= 604800000;
        }
        return this.f85576d.dayOfWeek().set(year + (((long) (weeksInYear - this.f85576d.getWeekOfWeekyear(year))) * 604800000), dayOfWeek);
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.b, org.joda.time.b
    public long add(long j11, long j12) {
        return add(j11, org.joda.time.field.e.m(j12));
    }
}
