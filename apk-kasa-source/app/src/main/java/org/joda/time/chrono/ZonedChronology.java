package org.joda.time.chrono;

import androidx.core.location.LocationRequestCompat;
import java.util.HashMap;
import java.util.Locale;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.IllegalInstantException;
import org.joda.time.chrono.AssembledChronology;
import org.joda.time.field.BaseDurationField;

/* JADX INFO: loaded from: classes8.dex */
public final class ZonedChronology extends AssembledChronology {
    private static final long NEAR_ZERO = 604800000;
    private static final long serialVersionUID = -1079258847191166848L;

    static class ZonedDurationField extends BaseDurationField {
        private static final long serialVersionUID = -485345310999208286L;
        final org.joda.time.d iField;
        final boolean iTimeField;
        final DateTimeZone iZone;

        ZonedDurationField(org.joda.time.d dVar, DateTimeZone dateTimeZone) {
            super(dVar.getType());
            if (!dVar.isSupported()) {
                throw new IllegalArgumentException();
            }
            this.iField = dVar;
            this.iTimeField = ZonedChronology.useTimeArithmetic(dVar);
            this.iZone = dateTimeZone;
        }

        private long a(long j11) {
            return this.iZone.convertUTCToLocal(j11);
        }

        private int b(long j11) {
            int offsetFromLocal = this.iZone.getOffsetFromLocal(j11);
            long j12 = offsetFromLocal;
            if (((j11 - j12) ^ j11) >= 0 || (j11 ^ j12) >= 0) {
                return offsetFromLocal;
            }
            throw new ArithmeticException("Subtracting time zone offset caused overflow");
        }

        private int c(long j11) {
            int offset = this.iZone.getOffset(j11);
            long j12 = offset;
            if (((j11 + j12) ^ j11) >= 0 || (j11 ^ j12) < 0) {
                return offset;
            }
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }

        @Override // org.joda.time.d
        public long add(long j11, int i11) {
            int iC = c(j11);
            long jAdd = this.iField.add(j11 + ((long) iC), i11);
            if (!this.iTimeField) {
                iC = b(jAdd);
            }
            return jAdd - ((long) iC);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ZonedDurationField)) {
                return false;
            }
            ZonedDurationField zonedDurationField = (ZonedDurationField) obj;
            return this.iField.equals(zonedDurationField.iField) && this.iZone.equals(zonedDurationField.iZone);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getDifference(long j11, long j12) {
            int iC = c(j12);
            return this.iField.getDifference(j11 + ((long) (this.iTimeField ? iC : c(j11))), j12 + ((long) iC));
        }

        @Override // org.joda.time.d
        public long getDifferenceAsLong(long j11, long j12) {
            int iC = c(j12);
            return this.iField.getDifferenceAsLong(j11 + ((long) (this.iTimeField ? iC : c(j11))), j12 + ((long) iC));
        }

        @Override // org.joda.time.d
        public long getMillis(int i11, long j11) {
            return this.iField.getMillis(i11, a(j11));
        }

        @Override // org.joda.time.d
        public long getUnitMillis() {
            return this.iField.getUnitMillis();
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getValue(long j11, long j12) {
            return this.iField.getValue(j11, a(j12));
        }

        @Override // org.joda.time.d
        public long getValueAsLong(long j11, long j12) {
            return this.iField.getValueAsLong(j11, a(j12));
        }

        public int hashCode() {
            return this.iField.hashCode() ^ this.iZone.hashCode();
        }

        @Override // org.joda.time.d
        public boolean isPrecise() {
            return this.iTimeField ? this.iField.isPrecise() : this.iField.isPrecise() && this.iZone.isFixed();
        }

        @Override // org.joda.time.d
        public long getMillis(long j11, long j12) {
            return this.iField.getMillis(j11, a(j12));
        }

        @Override // org.joda.time.d
        public long add(long j11, long j12) {
            int iC = c(j11);
            long jAdd = this.iField.add(j11 + ((long) iC), j12);
            if (!this.iTimeField) {
                iC = b(jAdd);
            }
            return jAdd - ((long) iC);
        }
    }

    static final class a extends org.joda.time.field.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.joda.time.b f85563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final DateTimeZone f85564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final org.joda.time.d f85565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f85566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final org.joda.time.d f85567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final org.joda.time.d f85568g;

        a(org.joda.time.b bVar, DateTimeZone dateTimeZone, org.joda.time.d dVar, org.joda.time.d dVar2, org.joda.time.d dVar3) {
            super(bVar.getType());
            if (!bVar.isSupported()) {
                throw new IllegalArgumentException();
            }
            this.f85563b = bVar;
            this.f85564c = dateTimeZone;
            this.f85565d = dVar;
            this.f85566e = ZonedChronology.useTimeArithmetic(dVar);
            this.f85567f = dVar2;
            this.f85568g = dVar3;
        }

        private int b(long j11) {
            int offset = this.f85564c.getOffset(j11);
            long j12 = offset;
            if (((j11 + j12) ^ j11) >= 0 || (j11 ^ j12) < 0) {
                return offset;
            }
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long add(long j11, int i11) {
            if (this.f85566e) {
                long jB = b(j11);
                return this.f85563b.add(j11 + jB, i11) - jB;
            }
            return this.f85564c.convertLocalToUTC(this.f85563b.add(this.f85564c.convertUTCToLocal(j11), i11), false, j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long addWrapField(long j11, int i11) {
            if (this.f85566e) {
                long jB = b(j11);
                return this.f85563b.addWrapField(j11 + jB, i11) - jB;
            }
            return this.f85564c.convertLocalToUTC(this.f85563b.addWrapField(this.f85564c.convertUTCToLocal(j11), i11), false, j11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f85563b.equals(aVar.f85563b) && this.f85564c.equals(aVar.f85564c) && this.f85565d.equals(aVar.f85565d) && this.f85567f.equals(aVar.f85567f);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int get(long j11) {
            return this.f85563b.get(this.f85564c.convertUTCToLocal(j11));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsShortText(long j11, Locale locale) {
            return this.f85563b.getAsShortText(this.f85564c.convertUTCToLocal(j11), locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsText(long j11, Locale locale) {
            return this.f85563b.getAsText(this.f85564c.convertUTCToLocal(j11), locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getDifference(long j11, long j12) {
            int iB = b(j12);
            return this.f85563b.getDifference(j11 + ((long) (this.f85566e ? iB : b(j11))), j12 + ((long) iB));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long getDifferenceAsLong(long j11, long j12) {
            int iB = b(j12);
            return this.f85563b.getDifferenceAsLong(j11 + ((long) (this.f85566e ? iB : b(j11))), j12 + ((long) iB));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public final org.joda.time.d getDurationField() {
            return this.f85565d;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getLeapAmount(long j11) {
            return this.f85563b.getLeapAmount(this.f85564c.convertUTCToLocal(j11));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public final org.joda.time.d getLeapDurationField() {
            return this.f85568g;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumShortTextLength(Locale locale) {
            return this.f85563b.getMaximumShortTextLength(locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumTextLength(Locale locale) {
            return this.f85563b.getMaximumTextLength(locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue() {
            return this.f85563b.getMaximumValue();
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue() {
            return this.f85563b.getMinimumValue();
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public final org.joda.time.d getRangeDurationField() {
            return this.f85567f;
        }

        public int hashCode() {
            return this.f85563b.hashCode() ^ this.f85564c.hashCode();
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public boolean isLeap(long j11) {
            return this.f85563b.isLeap(this.f85564c.convertUTCToLocal(j11));
        }

        @Override // org.joda.time.b
        public boolean isLenient() {
            return this.f85563b.isLenient();
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long remainder(long j11) {
            return this.f85563b.remainder(this.f85564c.convertUTCToLocal(j11));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long roundCeiling(long j11) {
            if (this.f85566e) {
                long jB = b(j11);
                return this.f85563b.roundCeiling(j11 + jB) - jB;
            }
            return this.f85564c.convertLocalToUTC(this.f85563b.roundCeiling(this.f85564c.convertUTCToLocal(j11)), false, j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long roundFloor(long j11) {
            if (this.f85566e) {
                long jB = b(j11);
                return this.f85563b.roundFloor(j11 + jB) - jB;
            }
            return this.f85564c.convertLocalToUTC(this.f85563b.roundFloor(this.f85564c.convertUTCToLocal(j11)), false, j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long set(long j11, int i11) {
            long j12 = this.f85563b.set(this.f85564c.convertUTCToLocal(j11), i11);
            long jConvertLocalToUTC = this.f85564c.convertLocalToUTC(j12, false, j11);
            if (get(jConvertLocalToUTC) == i11) {
                return jConvertLocalToUTC;
            }
            IllegalInstantException illegalInstantException = new IllegalInstantException(j12, this.f85564c.getID());
            IllegalFieldValueException illegalFieldValueException = new IllegalFieldValueException(this.f85563b.getType(), Integer.valueOf(i11), illegalInstantException.getMessage());
            illegalFieldValueException.initCause(illegalInstantException);
            throw illegalFieldValueException;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue(long j11) {
            return this.f85563b.getMaximumValue(this.f85564c.convertUTCToLocal(j11));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue(long j11) {
            return this.f85563b.getMinimumValue(this.f85564c.convertUTCToLocal(j11));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsShortText(int i11, Locale locale) {
            return this.f85563b.getAsShortText(i11, locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsText(int i11, Locale locale) {
            return this.f85563b.getAsText(i11, locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue(org.joda.time.k kVar) {
            return this.f85563b.getMaximumValue(kVar);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue(org.joda.time.k kVar) {
            return this.f85563b.getMinimumValue(kVar);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue(org.joda.time.k kVar, int[] iArr) {
            return this.f85563b.getMaximumValue(kVar, iArr);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue(org.joda.time.k kVar, int[] iArr) {
            return this.f85563b.getMinimumValue(kVar, iArr);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long add(long j11, long j12) {
            if (this.f85566e) {
                long jB = b(j11);
                return this.f85563b.add(j11 + jB, j12) - jB;
            }
            return this.f85564c.convertLocalToUTC(this.f85563b.add(this.f85564c.convertUTCToLocal(j11), j12), false, j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long set(long j11, String str, Locale locale) {
            return this.f85564c.convertLocalToUTC(this.f85563b.set(this.f85564c.convertUTCToLocal(j11), str, locale), false, j11);
        }
    }

    private ZonedChronology(org.joda.time.a aVar, DateTimeZone dateTimeZone) {
        super(aVar, dateTimeZone);
    }

    private org.joda.time.d convertField(org.joda.time.d dVar, HashMap<Object, Object> map) {
        if (dVar == null || !dVar.isSupported()) {
            return dVar;
        }
        if (map.containsKey(dVar)) {
            return (org.joda.time.d) map.get(dVar);
        }
        ZonedDurationField zonedDurationField = new ZonedDurationField(dVar, getZone());
        map.put(dVar, zonedDurationField);
        return zonedDurationField;
    }

    public static ZonedChronology getInstance(org.joda.time.a aVar, DateTimeZone dateTimeZone) {
        if (aVar == null) {
            throw new IllegalArgumentException("Must supply a chronology");
        }
        org.joda.time.a aVarWithUTC = aVar.withUTC();
        if (aVarWithUTC == null) {
            throw new IllegalArgumentException("UTC chronology must not be null");
        }
        if (dateTimeZone != null) {
            return new ZonedChronology(aVarWithUTC, dateTimeZone);
        }
        throw new IllegalArgumentException("DateTimeZone must not be null");
    }

    private long localToUTC(long j11) {
        if (j11 == LocationRequestCompat.PASSIVE_INTERVAL) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        if (j11 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        DateTimeZone zone = getZone();
        int offsetFromLocal = zone.getOffsetFromLocal(j11);
        long j12 = j11 - ((long) offsetFromLocal);
        if (j11 > NEAR_ZERO && j12 < 0) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        if (j11 < -604800000 && j12 > 0) {
            return Long.MIN_VALUE;
        }
        if (offsetFromLocal == zone.getOffset(j12)) {
            return j12;
        }
        throw new IllegalInstantException(j11, zone.getID());
    }

    static boolean useTimeArithmetic(org.joda.time.d dVar) {
        return dVar != null && dVar.getUnitMillis() < 43200000;
    }

    @Override // org.joda.time.chrono.AssembledChronology
    protected void assemble(AssembledChronology.a aVar) {
        HashMap<Object, Object> map = new HashMap<>();
        aVar.f85533l = convertField(aVar.f85533l, map);
        aVar.f85532k = convertField(aVar.f85532k, map);
        aVar.f85531j = convertField(aVar.f85531j, map);
        aVar.f85530i = convertField(aVar.f85530i, map);
        aVar.f85529h = convertField(aVar.f85529h, map);
        aVar.f85528g = convertField(aVar.f85528g, map);
        aVar.f85527f = convertField(aVar.f85527f, map);
        aVar.f85526e = convertField(aVar.f85526e, map);
        aVar.f85525d = convertField(aVar.f85525d, map);
        aVar.f85524c = convertField(aVar.f85524c, map);
        aVar.f85523b = convertField(aVar.f85523b, map);
        aVar.f85522a = convertField(aVar.f85522a, map);
        aVar.E = convertField(aVar.E, map);
        aVar.F = convertField(aVar.F, map);
        aVar.G = convertField(aVar.G, map);
        aVar.H = convertField(aVar.H, map);
        aVar.I = convertField(aVar.I, map);
        aVar.f85545x = convertField(aVar.f85545x, map);
        aVar.f85546y = convertField(aVar.f85546y, map);
        aVar.f85547z = convertField(aVar.f85547z, map);
        aVar.D = convertField(aVar.D, map);
        aVar.A = convertField(aVar.A, map);
        aVar.B = convertField(aVar.B, map);
        aVar.C = convertField(aVar.C, map);
        aVar.f85534m = convertField(aVar.f85534m, map);
        aVar.f85535n = convertField(aVar.f85535n, map);
        aVar.f85536o = convertField(aVar.f85536o, map);
        aVar.f85537p = convertField(aVar.f85537p, map);
        aVar.f85538q = convertField(aVar.f85538q, map);
        aVar.f85539r = convertField(aVar.f85539r, map);
        aVar.f85540s = convertField(aVar.f85540s, map);
        aVar.f85542u = convertField(aVar.f85542u, map);
        aVar.f85541t = convertField(aVar.f85541t, map);
        aVar.f85543v = convertField(aVar.f85543v, map);
        aVar.f85544w = convertField(aVar.f85544w, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZonedChronology)) {
            return false;
        }
        ZonedChronology zonedChronology = (ZonedChronology) obj;
        return getBase().equals(zonedChronology.getBase()) && getZone().equals(zonedChronology.getZone());
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        return localToUTC(getBase().getDateTimeMillis(i11, i12, i13, i14));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public DateTimeZone getZone() {
        return (DateTimeZone) getParam();
    }

    public int hashCode() {
        return (getZone().hashCode() * 11) + 326565 + (getBase().hashCode() * 7);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        return "ZonedChronology[" + getBase() + ", " + getZone().getID() + ']';
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withUTC() {
        return getBase();
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withZone(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return dateTimeZone == getParam() ? this : dateTimeZone == DateTimeZone.UTC ? getBase() : new ZonedChronology(getBase(), dateTimeZone);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14, int i15, int i16, int i17) throws IllegalArgumentException {
        return localToUTC(getBase().getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17));
    }

    private org.joda.time.b convertField(org.joda.time.b bVar, HashMap<Object, Object> map) {
        if (bVar == null || !bVar.isSupported()) {
            return bVar;
        }
        if (map.containsKey(bVar)) {
            return (org.joda.time.b) map.get(bVar);
        }
        a aVar = new a(bVar, getZone(), convertField(bVar.getDurationField(), map), convertField(bVar.getRangeDurationField(), map), convertField(bVar.getLeapDurationField(), map));
        map.put(bVar, aVar);
        return aVar;
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(long j11, int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        return localToUTC(getBase().getDateTimeMillis(((long) getZone().getOffset(j11)) + j11, i11, i12, i13, i14));
    }
}
