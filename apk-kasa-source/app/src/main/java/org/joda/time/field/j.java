package org.joda.time.field;

import org.joda.time.DateTimeFieldType;
import org.joda.time.k;

/* JADX INFO: compiled from: ZeroIsMaxDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
public final class j extends c {
    public j(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType) {
        super(bVar, dateTimeFieldType);
        if (bVar.getMinimumValue() != 0) {
            throw new IllegalArgumentException("Wrapped field's minumum value must be zero");
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long add(long j11, int i11) {
        return getWrappedField().add(j11, i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long addWrapField(long j11, int i11) {
        return getWrappedField().addWrapField(j11, i11);
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        int i11 = getWrappedField().get(j11);
        return i11 == 0 ? getMaximumValue() : i11;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getDifference(long j11, long j12) {
        return getWrappedField().getDifference(j11, j12);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long getDifferenceAsLong(long j11, long j12) {
        return getWrappedField().getDifferenceAsLong(j11, j12);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getLeapAmount(long j11) {
        return getWrappedField().getLeapAmount(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getLeapDurationField() {
        return getWrappedField().getLeapDurationField();
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return getWrappedField().getMaximumValue() + 1;
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public boolean isLeap(long j11) {
        return getWrappedField().isLeap(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long remainder(long j11) {
        return getWrappedField().remainder(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundCeiling(long j11) {
        return getWrappedField().roundCeiling(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundFloor(long j11) {
        return getWrappedField().roundFloor(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundHalfCeiling(long j11) {
        return getWrappedField().roundHalfCeiling(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundHalfEven(long j11) {
        return getWrappedField().roundHalfEven(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundHalfFloor(long j11) {
        return getWrappedField().roundHalfFloor(j11);
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        int maximumValue = getMaximumValue();
        e.n(this, i11, 1, maximumValue);
        if (i11 == maximumValue) {
            i11 = 0;
        }
        return getWrappedField().set(j11, i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long add(long j11, long j12) {
        return getWrappedField().add(j11, j12);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int[] addWrapField(k kVar, int i11, int[] iArr, int i12) {
        return getWrappedField().addWrapField(kVar, i11, iArr, i12);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(long j11) {
        return getWrappedField().getMaximumValue(j11) + 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue(long j11) {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(k kVar) {
        return getWrappedField().getMaximumValue(kVar) + 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue(k kVar) {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(k kVar, int[] iArr) {
        return getWrappedField().getMaximumValue(kVar, iArr) + 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue(k kVar, int[] iArr) {
        return 1;
    }
}
