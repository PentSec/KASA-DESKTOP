package org.joda.time;

import java.util.Locale;

/* JADX INFO: compiled from: DateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    public abstract long add(long j11, int i11);

    public abstract long add(long j11, long j12);

    public abstract int[] add(k kVar, int i11, int[] iArr, int i12);

    public abstract long addWrapField(long j11, int i11);

    public abstract int[] addWrapField(k kVar, int i11, int[] iArr, int i12);

    public abstract int[] addWrapPartial(k kVar, int i11, int[] iArr, int i12);

    public abstract int get(long j11);

    public abstract String getAsShortText(int i11, Locale locale);

    public abstract String getAsShortText(long j11);

    public abstract String getAsShortText(long j11, Locale locale);

    public abstract String getAsShortText(k kVar, int i11, Locale locale);

    public abstract String getAsShortText(k kVar, Locale locale);

    public abstract String getAsText(int i11, Locale locale);

    public abstract String getAsText(long j11);

    public abstract String getAsText(long j11, Locale locale);

    public abstract String getAsText(k kVar, int i11, Locale locale);

    public abstract String getAsText(k kVar, Locale locale);

    public abstract int getDifference(long j11, long j12);

    public abstract long getDifferenceAsLong(long j11, long j12);

    public abstract d getDurationField();

    public abstract int getLeapAmount(long j11);

    public abstract d getLeapDurationField();

    public abstract int getMaximumShortTextLength(Locale locale);

    public abstract int getMaximumTextLength(Locale locale);

    public abstract int getMaximumValue();

    public abstract int getMaximumValue(long j11);

    public abstract int getMaximumValue(k kVar);

    public abstract int getMaximumValue(k kVar, int[] iArr);

    public abstract int getMinimumValue();

    public abstract int getMinimumValue(long j11);

    public abstract int getMinimumValue(k kVar);

    public abstract int getMinimumValue(k kVar, int[] iArr);

    public abstract String getName();

    public abstract d getRangeDurationField();

    public abstract DateTimeFieldType getType();

    public abstract boolean isLeap(long j11);

    public abstract boolean isLenient();

    public abstract boolean isSupported();

    public abstract long remainder(long j11);

    public abstract long roundCeiling(long j11);

    public abstract long roundFloor(long j11);

    public abstract long roundHalfCeiling(long j11);

    public abstract long roundHalfEven(long j11);

    public abstract long roundHalfFloor(long j11);

    public abstract long set(long j11, int i11);

    public abstract long set(long j11, String str);

    public abstract long set(long j11, String str, Locale locale);

    public abstract int[] set(k kVar, int i11, int[] iArr, int i12);

    public abstract int[] set(k kVar, int i11, int[] iArr, String str, Locale locale);

    public long setExtended(long j11, int i11) {
        return set(j11, i11);
    }

    public abstract String toString();
}
