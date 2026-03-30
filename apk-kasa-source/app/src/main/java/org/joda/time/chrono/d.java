package org.joda.time.chrono;

import androidx.core.location.LocationRequestCompat;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.UnsupportedDurationField;

/* JADX INFO: compiled from: BasicSingleEraDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
final class d extends org.joda.time.field.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85574b;

    d(String str) {
        super(DateTimeFieldType.era());
        this.f85574b = str;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public String getAsText(int i11, Locale locale) {
        return this.f85574b;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getDurationField() {
        return UnsupportedDurationField.getInstance(DurationFieldType.eras());
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumTextLength(Locale locale) {
        return this.f85574b.length();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 1;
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
        return LocationRequestCompat.PASSIVE_INTERVAL;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundFloor(long j11) {
        return Long.MIN_VALUE;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundHalfCeiling(long j11) {
        return Long.MIN_VALUE;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundHalfEven(long j11) {
        return Long.MIN_VALUE;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundHalfFloor(long j11) {
        return Long.MIN_VALUE;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long set(long j11, int i11) {
        org.joda.time.field.e.n(this, i11, 1, 1);
        return j11;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long set(long j11, String str, Locale locale) {
        if (this.f85574b.equals(str) || "1".equals(str)) {
            return j11;
        }
        throw new IllegalFieldValueException(DateTimeFieldType.era(), str);
    }
}
