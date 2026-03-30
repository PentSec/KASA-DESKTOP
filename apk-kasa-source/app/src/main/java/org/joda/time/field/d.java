package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: DividedDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
public class d extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f85605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final org.joda.time.d f85606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final org.joda.time.d f85607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f85608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f85609g;

    public d(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType, int i11) {
        this(bVar, bVar.getRangeDurationField(), dateTimeFieldType, i11);
    }

    private int b(int i11) {
        if (i11 >= 0) {
            return i11 % this.f85605c;
        }
        int i12 = this.f85605c;
        return (i12 - 1) + ((i11 + 1) % i12);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long add(long j11, int i11) {
        return getWrappedField().add(j11, i11 * this.f85605c);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long addWrapField(long j11, int i11) {
        return set(j11, e.c(get(j11), i11, this.f85608f, this.f85609g));
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        int i11 = getWrappedField().get(j11);
        return i11 >= 0 ? i11 / this.f85605c : ((i11 + 1) / this.f85605c) - 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getDifference(long j11, long j12) {
        return getWrappedField().getDifference(j11, j12) / this.f85605c;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long getDifferenceAsLong(long j11, long j12) {
        return getWrappedField().getDifferenceAsLong(j11, j12) / ((long) this.f85605c);
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getDurationField() {
        return this.f85606d;
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return this.f85609g;
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return this.f85608f;
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        org.joda.time.d dVar = this.f85607e;
        return dVar != null ? dVar : super.getRangeDurationField();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long remainder(long j11) {
        return set(j11, get(getWrappedField().remainder(j11)));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundFloor(long j11) {
        org.joda.time.b wrappedField = getWrappedField();
        return wrappedField.roundFloor(wrappedField.set(j11, get(j11) * this.f85605c));
    }

    @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        e.n(this, i11, this.f85608f, this.f85609g);
        return getWrappedField().set(j11, (i11 * this.f85605c) + b(getWrappedField().get(j11)));
    }

    public d(org.joda.time.b bVar, org.joda.time.d dVar, DateTimeFieldType dateTimeFieldType, int i11) {
        super(bVar, dateTimeFieldType);
        if (i11 < 2) {
            throw new IllegalArgumentException("The divisor must be at least 2");
        }
        org.joda.time.d durationField = bVar.getDurationField();
        if (durationField == null) {
            this.f85606d = null;
        } else {
            this.f85606d = new ScaledDurationField(durationField, dateTimeFieldType.getDurationType(), i11);
        }
        this.f85607e = dVar;
        this.f85605c = i11;
        int minimumValue = bVar.getMinimumValue();
        int i12 = minimumValue >= 0 ? minimumValue / i11 : ((minimumValue + 1) / i11) - 1;
        int maximumValue = bVar.getMaximumValue();
        int i13 = maximumValue >= 0 ? maximumValue / i11 : ((maximumValue + 1) / i11) - 1;
        this.f85608f = i12;
        this.f85609g = i13;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long add(long j11, long j12) {
        return getWrappedField().add(j11, j12 * ((long) this.f85605c));
    }
}
