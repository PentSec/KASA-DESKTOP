package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: BasicDayOfYearDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
final class b extends org.joda.time.field.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BasicChronology f85570d;

    b(BasicChronology basicChronology, org.joda.time.d dVar) {
        super(DateTimeFieldType.dayOfYear(), dVar);
        this.f85570d = basicChronology;
    }

    @Override // org.joda.time.field.h
    protected int b(long j11, int i11) {
        int daysInYearMax = this.f85570d.getDaysInYearMax() - 1;
        return (i11 > daysInYearMax || i11 < 1) ? getMaximumValue(j11) : daysInYearMax;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return this.f85570d.getDayOfYear(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return this.f85570d.getDaysInYearMax();
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f85570d.years();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public boolean isLeap(long j11) {
        return this.f85570d.isLeapDay(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(long j11) {
        return this.f85570d.getDaysInYear(this.f85570d.getYear(j11));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(org.joda.time.k kVar) {
        if (kVar.isSupported(DateTimeFieldType.year())) {
            return this.f85570d.getDaysInYear(kVar.get(DateTimeFieldType.year()));
        }
        return this.f85570d.getDaysInYearMax();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(org.joda.time.k kVar, int[] iArr) {
        int size = kVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (kVar.getFieldType(i11) == DateTimeFieldType.year()) {
                return this.f85570d.getDaysInYear(iArr[i11]);
            }
        }
        return this.f85570d.getDaysInYearMax();
    }
}
