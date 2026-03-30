package org.joda.time.base;

import org.joda.convert.ToString;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.Period;
import org.joda.time.format.j;
import org.joda.time.format.n;
import org.joda.time.l;

/* JADX INFO: compiled from: AbstractPeriod.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class f implements l {
    protected f() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (size() != lVar.size()) {
            return false;
        }
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (getValue(i11) != lVar.getValue(i11) || getFieldType(i11) != lVar.getFieldType(i11)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.joda.time.l
    public int get(DurationFieldType durationFieldType) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf == -1) {
            return 0;
        }
        return getValue(iIndexOf);
    }

    @Override // org.joda.time.l
    public DurationFieldType getFieldType(int i11) {
        return getPeriodType().getFieldType(i11);
    }

    public DurationFieldType[] getFieldTypes() {
        int size = size();
        DurationFieldType[] durationFieldTypeArr = new DurationFieldType[size];
        for (int i11 = 0; i11 < size; i11++) {
            durationFieldTypeArr[i11] = getFieldType(i11);
        }
        return durationFieldTypeArr;
    }

    public int[] getValues() {
        int size = size();
        int[] iArr = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr[i11] = getValue(i11);
        }
        return iArr;
    }

    public int hashCode() {
        int size = size();
        int value = 17;
        for (int i11 = 0; i11 < size; i11++) {
            value = (((value * 27) + getValue(i11)) * 27) + getFieldType(i11).hashCode();
        }
        return value;
    }

    public int indexOf(DurationFieldType durationFieldType) {
        return getPeriodType().indexOf(durationFieldType);
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        return getPeriodType().isSupported(durationFieldType);
    }

    @Override // org.joda.time.l
    public int size() {
        return getPeriodType().size();
    }

    public MutablePeriod toMutablePeriod() {
        return new MutablePeriod(this);
    }

    public Period toPeriod() {
        return new Period(this);
    }

    @ToString
    public String toString() {
        return j.a().i(this);
    }

    public String toString(n nVar) {
        return nVar == null ? toString() : nVar.i(this);
    }
}
