package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: DecoratedDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.joda.time.b f85604b;

    protected c(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType) {
        super(dateTimeFieldType);
        if (bVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (!bVar.isSupported()) {
            throw new IllegalArgumentException("The field must be supported");
        }
        this.f85604b = bVar;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return this.f85604b.get(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getDurationField() {
        return this.f85604b.getDurationField();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return this.f85604b.getMaximumValue();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return this.f85604b.getMinimumValue();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f85604b.getRangeDurationField();
    }

    public final org.joda.time.b getWrappedField() {
        return this.f85604b;
    }

    @Override // org.joda.time.b
    public boolean isLenient() {
        return this.f85604b.isLenient();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        return this.f85604b.set(j11, i11);
    }
}
