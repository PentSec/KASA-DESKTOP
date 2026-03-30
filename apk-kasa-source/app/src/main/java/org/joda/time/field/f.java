package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: OffsetDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
public class f extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f85611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f85612e;

    public f(org.joda.time.b bVar, int i11) {
        this(bVar, bVar == null ? null : bVar.getType(), i11, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long add(long j11, int i11) {
        long jAdd = super.add(j11, i11);
        e.n(this, get(jAdd), this.f85611d, this.f85612e);
        return jAdd;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long addWrapField(long j11, int i11) {
        return set(j11, e.c(get(j11), i11, this.f85611d, this.f85612e));
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return super.get(j11) + this.f85610c;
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
        return this.f85612e;
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return this.f85611d;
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
        e.n(this, i11, this.f85611d, this.f85612e);
        return super.set(j11, i11 - this.f85610c);
    }

    public f(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType, int i11) {
        this(bVar, dateTimeFieldType, i11, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public f(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType, int i11, int i12, int i13) {
        super(bVar, dateTimeFieldType);
        if (i11 != 0) {
            this.f85610c = i11;
            if (i12 < bVar.getMinimumValue() + i11) {
                this.f85611d = bVar.getMinimumValue() + i11;
            } else {
                this.f85611d = i12;
            }
            if (i13 > bVar.getMaximumValue() + i11) {
                this.f85612e = bVar.getMaximumValue() + i11;
                return;
            } else {
                this.f85612e = i13;
                return;
            }
        }
        throw new IllegalArgumentException("The offset cannot be zero");
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long add(long j11, long j12) {
        long jAdd = super.add(j11, j12);
        e.n(this, get(jAdd), this.f85611d, this.f85612e);
        return jAdd;
    }
}
