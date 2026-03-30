package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: PreciseDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
public class g extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f85613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final org.joda.time.d f85614e;

    public g(DateTimeFieldType dateTimeFieldType, org.joda.time.d dVar, org.joda.time.d dVar2) {
        super(dateTimeFieldType, dVar);
        if (!dVar2.isPrecise()) {
            throw new IllegalArgumentException("Range duration field must be precise");
        }
        int unitMillis = (int) (dVar2.getUnitMillis() / c());
        this.f85613d = unitMillis;
        if (unitMillis < 2) {
            throw new IllegalArgumentException("The effective range must be at least 2");
        }
        this.f85614e = dVar2;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long addWrapField(long j11, int i11) {
        int i12 = get(j11);
        return j11 + (((long) (e.c(i12, i11, getMinimumValue(), getMaximumValue()) - i12)) * c());
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return j11 >= 0 ? (int) ((j11 / c()) % ((long) this.f85613d)) : (this.f85613d - 1) + ((int) (((j11 + 1) / c()) % ((long) this.f85613d)));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return this.f85613d - 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f85614e;
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        e.n(this, i11, getMinimumValue(), getMaximumValue());
        return j11 + (((long) (i11 - get(j11))) * this.f85615b);
    }
}
