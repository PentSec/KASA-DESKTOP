package org.joda.time.base;

import androidx.databinding.library.baseAdapters.BR;
import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;
import org.joda.time.i;
import org.joda.time.k;

/* JADX INFO: compiled from: AbstractPartial.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e implements k, Comparable<k> {
    protected e() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (size() != kVar.size()) {
            return false;
        }
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (getValue(i11) != kVar.getValue(i11) || getFieldType(i11) != kVar.getFieldType(i11)) {
                return false;
            }
        }
        return org.joda.time.field.e.a(getChronology(), kVar.getChronology());
    }

    @Override // org.joda.time.k
    public int get(DateTimeFieldType dateTimeFieldType) {
        return getValue(indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.k
    public org.joda.time.b getField(int i11) {
        return getField(i11, getChronology());
    }

    protected abstract org.joda.time.b getField(int i11, org.joda.time.a aVar);

    @Override // org.joda.time.k
    public DateTimeFieldType getFieldType(int i11) {
        return getField(i11, getChronology()).getType();
    }

    public DateTimeFieldType[] getFieldTypes() {
        int size = size();
        DateTimeFieldType[] dateTimeFieldTypeArr = new DateTimeFieldType[size];
        for (int i11 = 0; i11 < size; i11++) {
            dateTimeFieldTypeArr[i11] = getFieldType(i11);
        }
        return dateTimeFieldTypeArr;
    }

    public org.joda.time.b[] getFields() {
        int size = size();
        org.joda.time.b[] bVarArr = new org.joda.time.b[size];
        for (int i11 = 0; i11 < size; i11++) {
            bVarArr[i11] = getField(i11);
        }
        return bVarArr;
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
        int value = BR.openQuestion3;
        for (int i11 = 0; i11 < size; i11++) {
            value = (((value * 23) + getValue(i11)) * 23) + getFieldType(i11).hashCode();
        }
        return value + getChronology().hashCode();
    }

    public int indexOf(DateTimeFieldType dateTimeFieldType) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (getFieldType(i11) == dateTimeFieldType) {
                return i11;
            }
        }
        return -1;
    }

    protected int indexOfSupported(DateTimeFieldType dateTimeFieldType) {
        int iIndexOf = indexOf(dateTimeFieldType);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    public boolean isAfter(k kVar) {
        if (kVar != null) {
            return compareTo(kVar) > 0;
        }
        throw new IllegalArgumentException("Partial cannot be null");
    }

    public boolean isBefore(k kVar) {
        if (kVar != null) {
            return compareTo(kVar) < 0;
        }
        throw new IllegalArgumentException("Partial cannot be null");
    }

    public boolean isEqual(k kVar) {
        if (kVar != null) {
            return compareTo(kVar) == 0;
        }
        throw new IllegalArgumentException("Partial cannot be null");
    }

    @Override // org.joda.time.k
    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        return indexOf(dateTimeFieldType) != -1;
    }

    public DateTime toDateTime(i iVar) {
        org.joda.time.a aVarG = org.joda.time.c.g(iVar);
        return new DateTime(aVarG.set(this, org.joda.time.c.h(iVar)), aVarG);
    }

    public String toString(org.joda.time.format.b bVar) {
        return bVar == null ? toString() : bVar.l(this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(k kVar) {
        if (this == kVar) {
            return 0;
        }
        if (size() != kVar.size()) {
            throw new ClassCastException("ReadablePartial objects must have matching field types");
        }
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (getFieldType(i11) != kVar.getFieldType(i11)) {
                throw new ClassCastException("ReadablePartial objects must have matching field types");
            }
        }
        int size2 = size();
        for (int i12 = 0; i12 < size2; i12++) {
            if (getValue(i12) > kVar.getValue(i12)) {
                return 1;
            }
            if (getValue(i12) < kVar.getValue(i12)) {
                return -1;
            }
        }
        return 0;
    }

    protected int indexOf(DurationFieldType durationFieldType) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (getFieldType(i11).getDurationType() == durationFieldType) {
                return i11;
            }
        }
        return -1;
    }

    protected int indexOfSupported(DurationFieldType durationFieldType) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        throw new IllegalArgumentException("Field '" + durationFieldType + "' is not supported");
    }
}
