package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: BasicDayOfMonthDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
final class a extends org.joda.time.field.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BasicChronology f85569d;

    a(BasicChronology basicChronology, org.joda.time.d dVar) {
        super(DateTimeFieldType.dayOfMonth(), dVar);
        this.f85569d = basicChronology;
    }

    @Override // org.joda.time.field.h
    protected int b(long j11, int i11) {
        return this.f85569d.getDaysInMonthMaxForSet(j11, i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return this.f85569d.getDayOfMonth(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return this.f85569d.getDaysInMonthMax();
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f85569d.months();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public boolean isLeap(long j11) {
        return this.f85569d.isLeapDay(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(long j11) {
        return this.f85569d.getDaysInMonthMax(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(org.joda.time.k kVar) {
        if (kVar.isSupported(DateTimeFieldType.monthOfYear())) {
            int i11 = kVar.get(DateTimeFieldType.monthOfYear());
            if (kVar.isSupported(DateTimeFieldType.year())) {
                return this.f85569d.getDaysInYearMonth(kVar.get(DateTimeFieldType.year()), i11);
            }
            return this.f85569d.getDaysInMonthMax(i11);
        }
        return getMaximumValue();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(org.joda.time.k kVar, int[] iArr) {
        int size = kVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (kVar.getFieldType(i11) == DateTimeFieldType.monthOfYear()) {
                int i12 = iArr[i11];
                for (int i13 = 0; i13 < size; i13++) {
                    if (kVar.getFieldType(i13) == DateTimeFieldType.year()) {
                        return this.f85569d.getDaysInYearMonth(iArr[i13], i12);
                    }
                }
                return this.f85569d.getDaysInMonthMax(i12);
            }
        }
        return getMaximumValue();
    }
}
