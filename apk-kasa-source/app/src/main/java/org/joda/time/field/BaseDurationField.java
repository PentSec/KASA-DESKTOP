package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationFieldType;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseDurationField extends org.joda.time.d implements Serializable {
    private static final long serialVersionUID = -2554245107589433218L;
    private final DurationFieldType iType;

    protected BaseDurationField(DurationFieldType durationFieldType) {
        if (durationFieldType == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        this.iType = durationFieldType;
    }

    @Override // org.joda.time.d
    public int getDifference(long j11, long j12) {
        return e.m(getDifferenceAsLong(j11, j12));
    }

    @Override // org.joda.time.d
    public long getMillis(int i11) {
        return ((long) i11) * getUnitMillis();
    }

    @Override // org.joda.time.d
    public final String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.d
    public final DurationFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.d
    public int getValue(long j11) {
        return e.m(getValueAsLong(j11));
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j11) {
        return j11 / getUnitMillis();
    }

    @Override // org.joda.time.d
    public final boolean isSupported() {
        return true;
    }

    @Override // org.joda.time.d
    public String toString() {
        return "DurationField[" + getName() + ']';
    }

    @Override // java.lang.Comparable
    public int compareTo(org.joda.time.d dVar) {
        long unitMillis = dVar.getUnitMillis();
        long unitMillis2 = getUnitMillis();
        if (unitMillis2 == unitMillis) {
            return 0;
        }
        return unitMillis2 < unitMillis ? -1 : 1;
    }

    @Override // org.joda.time.d
    public long getMillis(long j11) {
        return e.j(j11, getUnitMillis());
    }

    @Override // org.joda.time.d
    public int getValue(long j11, long j12) {
        return e.m(getValueAsLong(j11, j12));
    }
}
