package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: PreciseDurationDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class h extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f85615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final org.joda.time.d f85616c;

    public h(DateTimeFieldType dateTimeFieldType, org.joda.time.d dVar) {
        super(dateTimeFieldType);
        if (!dVar.isPrecise()) {
            throw new IllegalArgumentException("Unit duration field must be precise");
        }
        long unitMillis = dVar.getUnitMillis();
        this.f85615b = unitMillis;
        if (unitMillis < 1) {
            throw new IllegalArgumentException("The unit milliseconds must be at least 1");
        }
        this.f85616c = dVar;
    }

    protected int b(long j11, int i11) {
        return getMaximumValue(j11);
    }

    public final long c() {
        return this.f85615b;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getDurationField() {
        return this.f85616c;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 0;
    }

    @Override // org.joda.time.b
    public boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long remainder(long j11) {
        if (j11 >= 0) {
            return j11 % this.f85615b;
        }
        long j12 = this.f85615b;
        return (((j11 + 1) % j12) + j12) - 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundCeiling(long j11) {
        if (j11 <= 0) {
            return j11 - (j11 % this.f85615b);
        }
        long j12 = j11 - 1;
        long j13 = this.f85615b;
        return (j12 - (j12 % j13)) + j13;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundFloor(long j11) {
        long j12;
        if (j11 >= 0) {
            j12 = j11 % this.f85615b;
        } else {
            long j13 = j11 + 1;
            j12 = this.f85615b;
            j11 = j13 - (j13 % j12);
        }
        return j11 - j12;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        e.n(this, i11, getMinimumValue(), b(j11, i11));
        return j11 + (((long) (i11 - get(j11))) * this.f85615b);
    }
}
