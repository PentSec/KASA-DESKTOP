package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: GJYearOfEraDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
final class m extends org.joda.time.field.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BasicChronology f85599c;

    m(org.joda.time.b bVar, BasicChronology basicChronology) {
        super(bVar, DateTimeFieldType.yearOfEra());
        this.f85599c = basicChronology;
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
        return i11 <= 0 ? 1 - i11 : i11;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getDifference(long j11, long j12) {
        return getWrappedField().getDifference(j11, j12);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long getDifferenceAsLong(long j11, long j12) {
        return getWrappedField().getDifferenceAsLong(j11, j12);
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return getWrappedField().getMaximumValue();
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f85599c.eras();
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

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        org.joda.time.field.e.n(this, i11, 1, getMaximumValue());
        if (this.f85599c.getYear(j11) <= 0) {
            i11 = 1 - i11;
        }
        return super.set(j11, i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long add(long j11, long j12) {
        return getWrappedField().add(j11, j12);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int[] addWrapField(org.joda.time.k kVar, int i11, int[] iArr, int i12) {
        return getWrappedField().addWrapField(kVar, i11, iArr, i12);
    }
}
