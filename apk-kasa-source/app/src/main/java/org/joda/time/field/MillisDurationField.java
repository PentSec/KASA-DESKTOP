package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationFieldType;

/* JADX INFO: loaded from: classes8.dex */
public final class MillisDurationField extends org.joda.time.d implements Serializable {
    public static final org.joda.time.d INSTANCE = new MillisDurationField();
    private static final long serialVersionUID = 2656707858124633367L;

    private MillisDurationField() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // org.joda.time.d
    public long add(long j11, int i11) {
        return e.e(j11, i11);
    }

    public boolean equals(Object obj) {
        return (obj instanceof MillisDurationField) && getUnitMillis() == ((MillisDurationField) obj).getUnitMillis();
    }

    @Override // org.joda.time.d
    public int getDifference(long j11, long j12) {
        return e.m(e.l(j11, j12));
    }

    @Override // org.joda.time.d
    public long getDifferenceAsLong(long j11, long j12) {
        return e.l(j11, j12);
    }

    @Override // org.joda.time.d
    public long getMillis(int i11) {
        return i11;
    }

    @Override // org.joda.time.d
    public String getName() {
        return "millis";
    }

    @Override // org.joda.time.d
    public DurationFieldType getType() {
        return DurationFieldType.millis();
    }

    @Override // org.joda.time.d
    public final long getUnitMillis() {
        return 1L;
    }

    @Override // org.joda.time.d
    public int getValue(long j11) {
        return e.m(j11);
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j11) {
        return j11;
    }

    public int hashCode() {
        return (int) getUnitMillis();
    }

    @Override // org.joda.time.d
    public final boolean isPrecise() {
        return true;
    }

    @Override // org.joda.time.d
    public boolean isSupported() {
        return true;
    }

    @Override // org.joda.time.d
    public String toString() {
        return "DurationField[millis]";
    }

    @Override // org.joda.time.d
    public long add(long j11, long j12) {
        return e.e(j11, j12);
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
    public long getMillis(int i11, long j11) {
        return i11;
    }

    @Override // org.joda.time.d
    public int getValue(long j11, long j12) {
        return e.m(j11);
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j11, long j12) {
        return j11;
    }

    @Override // org.joda.time.d
    public long getMillis(long j11) {
        return j11;
    }

    @Override // org.joda.time.d
    public long getMillis(long j11, long j12) {
        return j11;
    }
}
