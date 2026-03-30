package org.joda.time.field;

import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ImpreciseDateTimeField extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f85601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final org.joda.time.d f85602c;

    private final class LinkedDurationField extends BaseDurationField {
        private static final long serialVersionUID = -203813474600094134L;

        LinkedDurationField(DurationFieldType durationFieldType) {
            super(durationFieldType);
        }

        @Override // org.joda.time.d
        public long add(long j11, int i11) {
            return ImpreciseDateTimeField.this.add(j11, i11);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getDifference(long j11, long j12) {
            return ImpreciseDateTimeField.this.getDifference(j11, j12);
        }

        @Override // org.joda.time.d
        public long getDifferenceAsLong(long j11, long j12) {
            return ImpreciseDateTimeField.this.getDifferenceAsLong(j11, j12);
        }

        @Override // org.joda.time.d
        public long getMillis(int i11, long j11) {
            return ImpreciseDateTimeField.this.add(j11, i11) - j11;
        }

        @Override // org.joda.time.d
        public long getUnitMillis() {
            return ImpreciseDateTimeField.this.f85601b;
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getValue(long j11, long j12) {
            return ImpreciseDateTimeField.this.getDifference(j11 + j12, j12);
        }

        @Override // org.joda.time.d
        public long getValueAsLong(long j11, long j12) {
            return ImpreciseDateTimeField.this.getDifferenceAsLong(j11 + j12, j12);
        }

        @Override // org.joda.time.d
        public boolean isPrecise() {
            return false;
        }

        @Override // org.joda.time.d
        public long add(long j11, long j12) {
            return ImpreciseDateTimeField.this.add(j11, j12);
        }

        @Override // org.joda.time.d
        public long getMillis(long j11, long j12) {
            return ImpreciseDateTimeField.this.add(j12, j11) - j12;
        }
    }

    public ImpreciseDateTimeField(DateTimeFieldType dateTimeFieldType, long j11) {
        super(dateTimeFieldType);
        this.f85601b = j11;
        this.f85602c = new LinkedDurationField(dateTimeFieldType.getDurationType());
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public abstract long add(long j11, int i11);

    @Override // org.joda.time.field.b, org.joda.time.b
    public abstract long add(long j11, long j12);

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getDifference(long j11, long j12) {
        return e.m(getDifferenceAsLong(j11, j12));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public abstract long getDifferenceAsLong(long j11, long j12);

    @Override // org.joda.time.field.b, org.joda.time.b
    public final org.joda.time.d getDurationField() {
        return this.f85602c;
    }
}
