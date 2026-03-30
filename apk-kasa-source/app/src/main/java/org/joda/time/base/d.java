package org.joda.time.base;

import org.joda.time.DateTime;
import org.joda.time.Duration;
import org.joda.time.Interval;
import org.joda.time.MutableInterval;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.format.i;
import org.joda.time.j;

/* JADX INFO: compiled from: AbstractInterval.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class d implements j {
    protected d() {
    }

    protected void checkInterval(long j11, long j12) {
        if (j12 < j11) {
            throw new IllegalArgumentException("The end instant must be greater than the start instant");
        }
    }

    public boolean contains(long j11) {
        return j11 >= getStartMillis() && j11 < getEndMillis();
    }

    public boolean containsNow() {
        return contains(org.joda.time.c.b());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return getStartMillis() == jVar.getStartMillis() && getEndMillis() == jVar.getEndMillis() && org.joda.time.field.e.a(getChronology(), jVar.getChronology());
    }

    @Override // org.joda.time.j
    public DateTime getEnd() {
        return new DateTime(getEndMillis(), getChronology());
    }

    @Override // org.joda.time.j
    public DateTime getStart() {
        return new DateTime(getStartMillis(), getChronology());
    }

    public int hashCode() {
        long startMillis = getStartMillis();
        long endMillis = getEndMillis();
        return ((((3007 + ((int) (startMillis ^ (startMillis >>> 32)))) * 31) + ((int) (endMillis ^ (endMillis >>> 32)))) * 31) + getChronology().hashCode();
    }

    public boolean isAfter(long j11) {
        return getStartMillis() > j11;
    }

    public boolean isAfterNow() {
        return isAfter(org.joda.time.c.b());
    }

    public boolean isBefore(long j11) {
        return getEndMillis() <= j11;
    }

    public boolean isBeforeNow() {
        return isBefore(org.joda.time.c.b());
    }

    public boolean isEqual(j jVar) {
        return getStartMillis() == jVar.getStartMillis() && getEndMillis() == jVar.getEndMillis();
    }

    public boolean overlaps(j jVar) {
        long startMillis = getStartMillis();
        long endMillis = getEndMillis();
        if (jVar != null) {
            return startMillis < jVar.getEndMillis() && jVar.getStartMillis() < endMillis;
        }
        long jB = org.joda.time.c.b();
        return startMillis < jB && jB < endMillis;
    }

    public Duration toDuration() {
        long durationMillis = toDurationMillis();
        return durationMillis == 0 ? Duration.ZERO : new Duration(durationMillis);
    }

    @Override // org.joda.time.j
    public long toDurationMillis() {
        return org.joda.time.field.e.l(getEndMillis(), getStartMillis());
    }

    public Interval toInterval() {
        return new Interval(getStartMillis(), getEndMillis(), getChronology());
    }

    public MutableInterval toMutableInterval() {
        return new MutableInterval(getStartMillis(), getEndMillis(), getChronology());
    }

    public Period toPeriod() {
        return new Period(getStartMillis(), getEndMillis(), getChronology());
    }

    public String toString() {
        org.joda.time.format.b bVarU = i.h().u(getChronology());
        StringBuffer stringBuffer = new StringBuffer(48);
        bVarU.q(stringBuffer, getStartMillis());
        stringBuffer.append('/');
        bVarU.q(stringBuffer, getEndMillis());
        return stringBuffer.toString();
    }

    public boolean isAfter(org.joda.time.i iVar) {
        return iVar == null ? isAfterNow() : isAfter(iVar.getMillis());
    }

    public boolean isBefore(org.joda.time.i iVar) {
        return iVar == null ? isBeforeNow() : isBefore(iVar.getMillis());
    }

    @Override // org.joda.time.j
    public Period toPeriod(PeriodType periodType) {
        return new Period(getStartMillis(), getEndMillis(), periodType, getChronology());
    }

    public boolean contains(org.joda.time.i iVar) {
        if (iVar == null) {
            return containsNow();
        }
        return contains(iVar.getMillis());
    }

    public boolean isAfter(j jVar) {
        long endMillis;
        if (jVar == null) {
            endMillis = org.joda.time.c.b();
        } else {
            endMillis = jVar.getEndMillis();
        }
        return getStartMillis() >= endMillis;
    }

    public boolean isBefore(j jVar) {
        if (jVar == null) {
            return isBeforeNow();
        }
        return isBefore(jVar.getStartMillis());
    }

    public boolean contains(j jVar) {
        if (jVar == null) {
            return containsNow();
        }
        long startMillis = jVar.getStartMillis();
        long endMillis = jVar.getEndMillis();
        long startMillis2 = getStartMillis();
        long endMillis2 = getEndMillis();
        return startMillis2 <= startMillis && startMillis < endMillis2 && endMillis <= endMillis2;
    }
}
