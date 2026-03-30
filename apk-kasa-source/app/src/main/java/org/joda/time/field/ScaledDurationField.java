package org.joda.time.field;

import org.joda.time.DurationFieldType;

/* JADX INFO: loaded from: classes8.dex */
public class ScaledDurationField extends DecoratedDurationField {
    private static final long serialVersionUID = -3205227092378684157L;
    private final int iScalar;

    public ScaledDurationField(org.joda.time.d dVar, DurationFieldType durationFieldType, int i11) {
        super(dVar, durationFieldType);
        if (i11 == 0 || i11 == 1) {
            throw new IllegalArgumentException("The scalar must not be 0 or 1");
        }
        this.iScalar = i11;
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
    public long add(long j11, int i11) {
        return getWrappedField().add(j11, ((long) i11) * ((long) this.iScalar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScaledDurationField)) {
            return false;
        }
        ScaledDurationField scaledDurationField = (ScaledDurationField) obj;
        return getWrappedField().equals(scaledDurationField.getWrappedField()) && getType() == scaledDurationField.getType() && this.iScalar == scaledDurationField.iScalar;
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
    public int getDifference(long j11, long j12) {
        return getWrappedField().getDifference(j11, j12) / this.iScalar;
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
    public long getDifferenceAsLong(long j11, long j12) {
        return getWrappedField().getDifferenceAsLong(j11, j12) / ((long) this.iScalar);
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
    public long getMillis(int i11) {
        return getWrappedField().getMillis(((long) i11) * ((long) this.iScalar));
    }

    public int getScalar() {
        return this.iScalar;
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
    public long getUnitMillis() {
        return getWrappedField().getUnitMillis() * ((long) this.iScalar);
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
    public int getValue(long j11) {
        return getWrappedField().getValue(j11) / this.iScalar;
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
    public long getValueAsLong(long j11) {
        return getWrappedField().getValueAsLong(j11) / ((long) this.iScalar);
    }

    public int hashCode() {
        long j11 = this.iScalar;
        return ((int) (j11 ^ (j11 >>> 32))) + getType().hashCode() + getWrappedField().hashCode();
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
    public int getValue(long j11, long j12) {
        return getWrappedField().getValue(j11, j12) / this.iScalar;
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
    public long getValueAsLong(long j11, long j12) {
        return getWrappedField().getValueAsLong(j11, j12) / ((long) this.iScalar);
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
    public long add(long j11, long j12) {
        return getWrappedField().add(j11, e.i(j12, this.iScalar));
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
    public long getMillis(long j11) {
        return getWrappedField().getMillis(e.i(j11, this.iScalar));
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
    public long getMillis(int i11, long j11) {
        return getWrappedField().getMillis(((long) i11) * ((long) this.iScalar), j11);
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
    public long getMillis(long j11, long j12) {
        return getWrappedField().getMillis(e.i(j11, this.iScalar), j12);
    }
}
