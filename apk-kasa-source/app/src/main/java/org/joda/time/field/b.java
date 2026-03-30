package org.joda.time.field;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.k;

/* JADX INFO: compiled from: BaseDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends org.joda.time.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateTimeFieldType f85603a;

    protected b(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        this.f85603a = dateTimeFieldType;
    }

    protected int a(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new IllegalFieldValueException(getType(), str);
        }
    }

    @Override // org.joda.time.b
    public long add(long j11, int i11) {
        return getDurationField().add(j11, i11);
    }

    @Override // org.joda.time.b
    public long addWrapField(long j11, int i11) {
        return set(j11, e.c(get(j11), i11, getMinimumValue(j11), getMaximumValue(j11)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r12 >= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        r2 = getMinimumValue(r9, r11);
        r3 = r11[r10];
        r4 = r3 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r4 < r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        r11[r10] = (int) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        if (r0 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (r10 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        r12 = r12 - ((r2 - 1) - r3);
        r11[r10] = getMaximumValue(r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        r0 = r9.getField(r10 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (getRangeDurationField().getType() != r0.getDurationField().getType()) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        throw new java.lang.IllegalArgumentException("Fields invalid for add");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009e, code lost:
    
        r12 = r12 - ((r2 - 1) - r11[r10]);
        r11 = r0.addWrapPartial(r9, r10 - 1, r11, -1);
        r11[r10] = getMaximumValue(r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b8, code lost:
    
        return set(r9, r10, r11, r11[r10]);
     */
    @Override // org.joda.time.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int[] addWrapPartial(org.joda.time.k r9, int r10, int[] r11, int r12) {
        /*
            r8 = this;
            if (r12 != 0) goto L3
            return r11
        L3:
            r0 = 0
        L4:
            java.lang.String r1 = "Fields invalid for add"
            if (r12 <= 0) goto L5c
            int r2 = r8.getMaximumValue(r9, r11)
            r3 = r11[r10]
            int r4 = r3 + r12
            long r4 = (long) r4
            long r6 = (long) r2
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 > 0) goto L1a
            int r2 = (int) r4
            r11[r10] = r2
            goto L5c
        L1a:
            if (r0 != 0) goto L48
            if (r10 != 0) goto L29
            int r2 = r2 + 1
            int r2 = r2 - r3
            int r12 = r12 - r2
            int r1 = r8.getMinimumValue(r9, r11)
            r11[r10] = r1
            goto L4
        L29:
            int r0 = r10 + (-1)
            org.joda.time.b r0 = r9.getField(r0)
            org.joda.time.d r3 = r8.getRangeDurationField()
            org.joda.time.DurationFieldType r3 = r3.getType()
            org.joda.time.d r4 = r0.getDurationField()
            org.joda.time.DurationFieldType r4 = r4.getType()
            if (r3 != r4) goto L42
            goto L48
        L42:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r1)
            throw r9
        L48:
            int r2 = r2 + 1
            r1 = r11[r10]
            int r2 = r2 - r1
            int r12 = r12 - r2
            int r1 = r10 + (-1)
            r2 = 1
            int[] r11 = r0.addWrapPartial(r9, r1, r11, r2)
            int r1 = r8.getMinimumValue(r9, r11)
            r11[r10] = r1
            goto L4
        L5c:
            if (r12 >= 0) goto Lb2
            int r2 = r8.getMinimumValue(r9, r11)
            r3 = r11[r10]
            int r4 = r3 + r12
            long r4 = (long) r4
            long r6 = (long) r2
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 < 0) goto L70
            int r12 = (int) r4
            r11[r10] = r12
            goto Lb2
        L70:
            if (r0 != 0) goto L9e
            if (r10 != 0) goto L7f
            int r2 = r2 + (-1)
            int r2 = r2 - r3
            int r12 = r12 - r2
            int r2 = r8.getMaximumValue(r9, r11)
            r11[r10] = r2
            goto L5c
        L7f:
            int r0 = r10 + (-1)
            org.joda.time.b r0 = r9.getField(r0)
            org.joda.time.d r3 = r8.getRangeDurationField()
            org.joda.time.DurationFieldType r3 = r3.getType()
            org.joda.time.d r4 = r0.getDurationField()
            org.joda.time.DurationFieldType r4 = r4.getType()
            if (r3 != r4) goto L98
            goto L9e
        L98:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r1)
            throw r9
        L9e:
            int r2 = r2 + (-1)
            r3 = r11[r10]
            int r2 = r2 - r3
            int r12 = r12 - r2
            int r2 = r10 + (-1)
            r3 = -1
            int[] r11 = r0.addWrapPartial(r9, r2, r11, r3)
            int r2 = r8.getMaximumValue(r9, r11)
            r11[r10] = r2
            goto L5c
        Lb2:
            r12 = r11[r10]
            int[] r9 = r8.set(r9, r10, r11, r12)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.field.b.addWrapPartial(org.joda.time.k, int, int[], int):int[]");
    }

    @Override // org.joda.time.b
    public abstract int get(long j11);

    @Override // org.joda.time.b
    public String getAsShortText(long j11, Locale locale) {
        return getAsShortText(get(j11), locale);
    }

    @Override // org.joda.time.b
    public String getAsText(long j11, Locale locale) {
        return getAsText(get(j11), locale);
    }

    @Override // org.joda.time.b
    public int getDifference(long j11, long j12) {
        return getDurationField().getDifference(j11, j12);
    }

    @Override // org.joda.time.b
    public long getDifferenceAsLong(long j11, long j12) {
        return getDurationField().getDifferenceAsLong(j11, j12);
    }

    @Override // org.joda.time.b
    public abstract org.joda.time.d getDurationField();

    @Override // org.joda.time.b
    public int getLeapAmount(long j11) {
        return 0;
    }

    @Override // org.joda.time.b
    public org.joda.time.d getLeapDurationField() {
        return null;
    }

    @Override // org.joda.time.b
    public int getMaximumShortTextLength(Locale locale) {
        return getMaximumTextLength(locale);
    }

    @Override // org.joda.time.b
    public int getMaximumTextLength(Locale locale) {
        int maximumValue = getMaximumValue();
        if (maximumValue >= 0) {
            if (maximumValue < 10) {
                return 1;
            }
            if (maximumValue < 100) {
                return 2;
            }
            if (maximumValue < 1000) {
                return 3;
            }
        }
        return Integer.toString(maximumValue).length();
    }

    @Override // org.joda.time.b
    public abstract int getMaximumValue();

    @Override // org.joda.time.b
    public int getMaximumValue(long j11) {
        return getMaximumValue();
    }

    @Override // org.joda.time.b
    public abstract int getMinimumValue();

    @Override // org.joda.time.b
    public int getMinimumValue(long j11) {
        return getMinimumValue();
    }

    @Override // org.joda.time.b
    public final String getName() {
        return this.f85603a.getName();
    }

    @Override // org.joda.time.b
    public abstract org.joda.time.d getRangeDurationField();

    @Override // org.joda.time.b
    public final DateTimeFieldType getType() {
        return this.f85603a;
    }

    @Override // org.joda.time.b
    public boolean isLeap(long j11) {
        return false;
    }

    @Override // org.joda.time.b
    public final boolean isSupported() {
        return true;
    }

    @Override // org.joda.time.b
    public long remainder(long j11) {
        return j11 - roundFloor(j11);
    }

    @Override // org.joda.time.b
    public long roundCeiling(long j11) {
        long jRoundFloor = roundFloor(j11);
        return jRoundFloor != j11 ? add(jRoundFloor, 1) : j11;
    }

    @Override // org.joda.time.b
    public abstract long roundFloor(long j11);

    @Override // org.joda.time.b
    public long roundHalfCeiling(long j11) {
        long jRoundFloor = roundFloor(j11);
        long jRoundCeiling = roundCeiling(j11);
        return jRoundCeiling - j11 <= j11 - jRoundFloor ? jRoundCeiling : jRoundFloor;
    }

    @Override // org.joda.time.b
    public long roundHalfEven(long j11) {
        long jRoundFloor = roundFloor(j11);
        long jRoundCeiling = roundCeiling(j11);
        long j12 = j11 - jRoundFloor;
        long j13 = jRoundCeiling - j11;
        return j12 < j13 ? jRoundFloor : (j13 >= j12 && (get(jRoundCeiling) & 1) != 0) ? jRoundFloor : jRoundCeiling;
    }

    @Override // org.joda.time.b
    public long roundHalfFloor(long j11) {
        long jRoundFloor = roundFloor(j11);
        long jRoundCeiling = roundCeiling(j11);
        return j11 - jRoundFloor <= jRoundCeiling - j11 ? jRoundFloor : jRoundCeiling;
    }

    @Override // org.joda.time.b
    public abstract long set(long j11, int i11);

    @Override // org.joda.time.b
    public int[] set(k kVar, int i11, int[] iArr, int i12) {
        e.n(this, i12, getMinimumValue(kVar, iArr), getMaximumValue(kVar, iArr));
        iArr[i11] = i12;
        while (true) {
            i11++;
            if (i11 >= kVar.size()) {
                return iArr;
            }
            org.joda.time.b field = kVar.getField(i11);
            if (iArr[i11] > field.getMaximumValue(kVar, iArr)) {
                iArr[i11] = field.getMaximumValue(kVar, iArr);
            }
            if (iArr[i11] < field.getMinimumValue(kVar, iArr)) {
                iArr[i11] = field.getMinimumValue(kVar, iArr);
            }
        }
    }

    @Override // org.joda.time.b
    public String toString() {
        return "DateTimeField[" + getName() + ']';
    }

    @Override // org.joda.time.b
    public long add(long j11, long j12) {
        return getDurationField().add(j11, j12);
    }

    @Override // org.joda.time.b
    public final String getAsShortText(long j11) {
        return getAsShortText(j11, (Locale) null);
    }

    @Override // org.joda.time.b
    public final String getAsText(long j11) {
        return getAsText(j11, (Locale) null);
    }

    @Override // org.joda.time.b
    public int getMaximumValue(k kVar) {
        return getMaximumValue();
    }

    @Override // org.joda.time.b
    public int getMinimumValue(k kVar) {
        return getMinimumValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r12 >= 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        r3 = getMinimumValue(r9, r11);
        r4 = r11[r10] + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r4 < r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        r11[r10] = (int) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (r0 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        if (r10 == 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        r0 = r9.getField(r10 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0085, code lost:
    
        if (getRangeDurationField().getType() != r0.getDurationField().getType()) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008d, code lost:
    
        throw new java.lang.IllegalArgumentException("Fields invalid for add");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0093, code lost:
    
        throw new java.lang.IllegalArgumentException("Maximum value exceeded for add");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0094, code lost:
    
        r12 = r12 - ((r3 - 1) - r11[r10]);
        r11 = r0.add(r9, r10 - 1, r11, -1);
        r11[r10] = getMaximumValue(r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
    
        return set(r9, r10, r11, r11[r10]);
     */
    @Override // org.joda.time.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int[] add(org.joda.time.k r9, int r10, int[] r11, int r12) {
        /*
            r8 = this;
            if (r12 != 0) goto L3
            return r11
        L3:
            r0 = 0
        L4:
            java.lang.String r1 = "Fields invalid for add"
            java.lang.String r2 = "Maximum value exceeded for add"
            if (r12 <= 0) goto L58
            int r3 = r8.getMaximumValue(r9, r11)
            r4 = r11[r10]
            int r4 = r4 + r12
            long r4 = (long) r4
            long r6 = (long) r3
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 > 0) goto L1b
            int r3 = (int) r4
            r11[r10] = r3
            goto L58
        L1b:
            if (r0 != 0) goto L44
            if (r10 == 0) goto L3e
            int r0 = r10 + (-1)
            org.joda.time.b r0 = r9.getField(r0)
            org.joda.time.d r2 = r8.getRangeDurationField()
            org.joda.time.DurationFieldType r2 = r2.getType()
            org.joda.time.d r4 = r0.getDurationField()
            org.joda.time.DurationFieldType r4 = r4.getType()
            if (r2 != r4) goto L38
            goto L44
        L38:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r1)
            throw r9
        L3e:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            throw r9
        L44:
            int r3 = r3 + 1
            r1 = r11[r10]
            int r3 = r3 - r1
            int r12 = r12 - r3
            int r1 = r10 + (-1)
            r2 = 1
            int[] r11 = r0.add(r9, r1, r11, r2)
            int r1 = r8.getMinimumValue(r9, r11)
            r11[r10] = r1
            goto L4
        L58:
            if (r12 >= 0) goto La8
            int r3 = r8.getMinimumValue(r9, r11)
            r4 = r11[r10]
            int r4 = r4 + r12
            long r4 = (long) r4
            long r6 = (long) r3
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 < 0) goto L6b
            int r12 = (int) r4
            r11[r10] = r12
            goto La8
        L6b:
            if (r0 != 0) goto L94
            if (r10 == 0) goto L8e
            int r0 = r10 + (-1)
            org.joda.time.b r0 = r9.getField(r0)
            org.joda.time.d r4 = r8.getRangeDurationField()
            org.joda.time.DurationFieldType r4 = r4.getType()
            org.joda.time.d r5 = r0.getDurationField()
            org.joda.time.DurationFieldType r5 = r5.getType()
            if (r4 != r5) goto L88
            goto L94
        L88:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r1)
            throw r9
        L8e:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            throw r9
        L94:
            int r3 = r3 + (-1)
            r4 = r11[r10]
            int r3 = r3 - r4
            int r12 = r12 - r3
            int r3 = r10 + (-1)
            r4 = -1
            int[] r11 = r0.add(r9, r3, r11, r4)
            int r3 = r8.getMaximumValue(r9, r11)
            r11[r10] = r3
            goto L58
        La8:
            r12 = r11[r10]
            int[] r9 = r8.set(r9, r10, r11, r12)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.field.b.add(org.joda.time.k, int, int[], int):int[]");
    }

    @Override // org.joda.time.b
    public String getAsShortText(k kVar, int i11, Locale locale) {
        return getAsShortText(i11, locale);
    }

    @Override // org.joda.time.b
    public String getAsText(k kVar, int i11, Locale locale) {
        return getAsText(i11, locale);
    }

    @Override // org.joda.time.b
    public int getMaximumValue(k kVar, int[] iArr) {
        return getMaximumValue(kVar);
    }

    @Override // org.joda.time.b
    public int getMinimumValue(k kVar, int[] iArr) {
        return getMinimumValue(kVar);
    }

    @Override // org.joda.time.b
    public int[] addWrapField(k kVar, int i11, int[] iArr, int i12) {
        return set(kVar, i11, iArr, e.c(iArr[i11], i12, getMinimumValue(kVar), getMaximumValue(kVar)));
    }

    @Override // org.joda.time.b
    public final String getAsShortText(k kVar, Locale locale) {
        return getAsShortText(kVar, kVar.get(getType()), locale);
    }

    @Override // org.joda.time.b
    public final String getAsText(k kVar, Locale locale) {
        return getAsText(kVar, kVar.get(getType()), locale);
    }

    @Override // org.joda.time.b
    public String getAsShortText(int i11, Locale locale) {
        return getAsText(i11, locale);
    }

    @Override // org.joda.time.b
    public String getAsText(int i11, Locale locale) {
        return Integer.toString(i11);
    }

    @Override // org.joda.time.b
    public long set(long j11, String str, Locale locale) {
        return set(j11, a(str, locale));
    }

    @Override // org.joda.time.b
    public final long set(long j11, String str) {
        return set(j11, str, null);
    }

    @Override // org.joda.time.b
    public int[] set(k kVar, int i11, int[] iArr, String str, Locale locale) {
        return set(kVar, i11, iArr, a(str, locale));
    }
}
