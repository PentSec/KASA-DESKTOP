package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: BasicWeekOfWeekyearDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
final class e extends org.joda.time.field.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BasicChronology f85575d;

    e(BasicChronology basicChronology, org.joda.time.d dVar) {
        super(DateTimeFieldType.weekOfWeekyear(), dVar);
        this.f85575d = basicChronology;
    }

    @Override // org.joda.time.field.h
    protected int b(long j11, int i11) {
        if (i11 > 52) {
            return getMaximumValue(j11);
        }
        return 52;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return this.f85575d.getWeekOfWeekyear(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return 53;
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f85575d.weekyears();
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public long remainder(long j11) {
        return super.remainder(j11 + 259200000);
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public long roundCeiling(long j11) {
        return super.roundCeiling(j11 + 259200000) - 259200000;
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public long roundFloor(long j11) {
        return super.roundFloor(j11 + 259200000) - 259200000;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(long j11) {
        return this.f85575d.getWeeksInYear(this.f85575d.getWeekyear(j11));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(org.joda.time.k kVar) {
        if (!kVar.isSupported(DateTimeFieldType.weekyear())) {
            return 53;
        }
        return this.f85575d.getWeeksInYear(kVar.get(DateTimeFieldType.weekyear()));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(org.joda.time.k kVar, int[] iArr) {
        int size = kVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (kVar.getFieldType(i11) == DateTimeFieldType.weekyear()) {
                return this.f85575d.getWeeksInYear(iArr[i11]);
            }
        }
        return 53;
    }
}
