package org.joda.time.chrono;

import androidx.core.location.LocationRequestCompat;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;
import org.joda.time.field.UnsupportedDurationField;

/* JADX INFO: compiled from: GJEraDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
final class j extends org.joda.time.field.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BasicChronology f85582b;

    j(BasicChronology basicChronology) {
        super(DateTimeFieldType.era());
        this.f85582b = basicChronology;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return this.f85582b.getYear(j11) <= 0 ? 0 : 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public String getAsText(int i11, Locale locale) {
        return k.h(locale).g(i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getDurationField() {
        return UnsupportedDurationField.getInstance(DurationFieldType.eras());
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumTextLength(Locale locale) {
        return k.h(locale).k();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 0;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return null;
    }

    @Override // org.joda.time.b
    public boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundCeiling(long j11) {
        return get(j11) == 0 ? this.f85582b.setYear(0L, 1) : LocationRequestCompat.PASSIVE_INTERVAL;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundFloor(long j11) {
        if (get(j11) == 1) {
            return this.f85582b.setYear(0L, 1);
        }
        return Long.MIN_VALUE;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundHalfCeiling(long j11) {
        return roundFloor(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundHalfEven(long j11) {
        return roundFloor(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundHalfFloor(long j11) {
        return roundFloor(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        org.joda.time.field.e.n(this, i11, 0, 1);
        if (get(j11) == i11) {
            return j11;
        }
        return this.f85582b.setYear(j11, -this.f85582b.getYear(j11));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long set(long j11, String str, Locale locale) {
        return set(j11, k.h(locale).f(str));
    }
}
