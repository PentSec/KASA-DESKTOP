package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: RemainderDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
public class i extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f85617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final org.joda.time.d f85618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final org.joda.time.d f85619e;

    public i(org.joda.time.b bVar, org.joda.time.d dVar, DateTimeFieldType dateTimeFieldType, int i11) {
        super(bVar, dateTimeFieldType);
        if (i11 < 2) {
            throw new IllegalArgumentException("The divisor must be at least 2");
        }
        this.f85619e = dVar;
        this.f85618d = bVar.getDurationField();
        this.f85617c = i11;
    }

    private int b(int i11) {
        return i11 >= 0 ? i11 / this.f85617c : ((i11 + 1) / this.f85617c) - 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long addWrapField(long j11, int i11) {
        return set(j11, e.c(get(j11), i11, 0, this.f85617c - 1));
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        int i11 = getWrappedField().get(j11);
        if (i11 >= 0) {
            return i11 % this.f85617c;
        }
        int i12 = this.f85617c;
        return (i12 - 1) + ((i11 + 1) % i12);
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getDurationField() {
        return this.f85618d;
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return this.f85617c - 1;
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 0;
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f85619e;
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
        e.n(this, i11, 0, this.f85617c - 1);
        return getWrappedField().set(j11, (b(getWrappedField().get(j11)) * this.f85617c) + i11);
    }

    public i(d dVar) {
        this(dVar, dVar.getType());
    }

    public i(d dVar, DateTimeFieldType dateTimeFieldType) {
        this(dVar, dVar.getWrappedField().getDurationField(), dateTimeFieldType);
    }

    public i(d dVar, org.joda.time.d dVar2, DateTimeFieldType dateTimeFieldType) {
        super(dVar.getWrappedField(), dateTimeFieldType);
        this.f85617c = dVar.f85605c;
        this.f85618d = dVar2;
        this.f85619e = dVar.f85606d;
    }
}
