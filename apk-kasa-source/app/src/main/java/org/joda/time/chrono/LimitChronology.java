package org.joda.time.chrono;

import java.util.HashMap;
import java.util.Locale;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableDateTime;
import org.joda.time.chrono.AssembledChronology;
import org.joda.time.field.DecoratedDurationField;

/* JADX INFO: loaded from: classes8.dex */
public final class LimitChronology extends AssembledChronology {
    private static final long serialVersionUID = 7670866536893052522L;
    final DateTime iLowerLimit;
    final DateTime iUpperLimit;
    private transient LimitChronology iWithUTC;

    private class LimitException extends IllegalArgumentException {
        private static final long serialVersionUID = -5924689995607498581L;
        private final boolean iIsLow;

        LimitException(String str, boolean z11) {
            super(str);
            this.iIsLow = z11;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            StringBuffer stringBuffer = new StringBuffer(85);
            stringBuffer.append("The");
            String message = super.getMessage();
            if (message != null) {
                stringBuffer.append(' ');
                stringBuffer.append(message);
            }
            stringBuffer.append(" instant is ");
            org.joda.time.format.b bVarU = org.joda.time.format.i.h().u(LimitChronology.this.getBase());
            if (this.iIsLow) {
                stringBuffer.append("below the supported minimum of ");
                bVarU.q(stringBuffer, LimitChronology.this.getLowerLimit().getMillis());
            } else {
                stringBuffer.append("above the supported maximum of ");
                bVarU.q(stringBuffer, LimitChronology.this.getUpperLimit().getMillis());
            }
            stringBuffer.append(" (");
            stringBuffer.append(LimitChronology.this.getBase());
            stringBuffer.append(')');
            return stringBuffer.toString();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IllegalArgumentException: " + getMessage();
        }
    }

    private LimitChronology(org.joda.time.a aVar, DateTime dateTime, DateTime dateTime2) {
        super(aVar, null);
        this.iLowerLimit = dateTime;
        this.iUpperLimit = dateTime2;
    }

    private org.joda.time.d convertField(org.joda.time.d dVar, HashMap<Object, Object> map) {
        if (dVar == null || !dVar.isSupported()) {
            return dVar;
        }
        if (map.containsKey(dVar)) {
            return (org.joda.time.d) map.get(dVar);
        }
        LimitDurationField limitDurationField = new LimitDurationField(dVar);
        map.put(dVar, limitDurationField);
        return limitDurationField;
    }

    public static LimitChronology getInstance(org.joda.time.a aVar, org.joda.time.g gVar, org.joda.time.g gVar2) {
        if (aVar == null) {
            throw new IllegalArgumentException("Must supply a chronology");
        }
        DateTime dateTime = gVar == null ? null : gVar.toDateTime();
        DateTime dateTime2 = gVar2 != null ? gVar2.toDateTime() : null;
        if (dateTime == null || dateTime2 == null || dateTime.isBefore(dateTime2)) {
            return new LimitChronology(aVar, dateTime, dateTime2);
        }
        throw new IllegalArgumentException("The lower limit must be come before than the upper limit");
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

    void checkLimits(long j11, String str) {
        DateTime dateTime = this.iLowerLimit;
        if (dateTime != null && j11 < dateTime.getMillis()) {
            throw new LimitException(str, true);
        }
        DateTime dateTime2 = this.iUpperLimit;
        if (dateTime2 != null && j11 >= dateTime2.getMillis()) {
            throw new LimitException(str, false);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LimitChronology)) {
            return false;
        }
        LimitChronology limitChronology = (LimitChronology) obj;
        return getBase().equals(limitChronology.getBase()) && org.joda.time.field.e.a(getLowerLimit(), limitChronology.getLowerLimit()) && org.joda.time.field.e.a(getUpperLimit(), limitChronology.getUpperLimit());
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        long dateTimeMillis = getBase().getDateTimeMillis(i11, i12, i13, i14);
        checkLimits(dateTimeMillis, "resulting");
        return dateTimeMillis;
    }

    public DateTime getLowerLimit() {
        return this.iLowerLimit;
    }

    public DateTime getUpperLimit() {
        return this.iUpperLimit;
    }

    public int hashCode() {
        return (getLowerLimit() != null ? getLowerLimit().hashCode() : 0) + 317351877 + (getUpperLimit() != null ? getUpperLimit().hashCode() : 0) + (getBase().hashCode() * 7);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LimitChronology[");
        sb2.append(getBase().toString());
        sb2.append(", ");
        sb2.append(getLowerLimit() == null ? "NoLimit" : getLowerLimit().toString());
        sb2.append(", ");
        sb2.append(getUpperLimit() != null ? getUpperLimit().toString() : "NoLimit");
        sb2.append(']');
        return sb2.toString();
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withUTC() {
        return withZone(DateTimeZone.UTC);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withZone(DateTimeZone dateTimeZone) {
        LimitChronology limitChronology;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        if (dateTimeZone == getZone()) {
            return this;
        }
        DateTimeZone dateTimeZone2 = DateTimeZone.UTC;
        if (dateTimeZone == dateTimeZone2 && (limitChronology = this.iWithUTC) != null) {
            return limitChronology;
        }
        DateTime dateTime = this.iLowerLimit;
        if (dateTime != null) {
            MutableDateTime mutableDateTime = dateTime.toMutableDateTime();
            mutableDateTime.setZoneRetainFields(dateTimeZone);
            dateTime = mutableDateTime.toDateTime();
        }
        DateTime dateTime2 = this.iUpperLimit;
        if (dateTime2 != null) {
            MutableDateTime mutableDateTime2 = dateTime2.toMutableDateTime();
            mutableDateTime2.setZoneRetainFields(dateTimeZone);
            dateTime2 = mutableDateTime2.toDateTime();
        }
        LimitChronology limitChronology2 = getInstance(getBase().withZone(dateTimeZone), dateTime, dateTime2);
        if (dateTimeZone == dateTimeZone2) {
            this.iWithUTC = limitChronology2;
        }
        return limitChronology2;
    }

    private class LimitDurationField extends DecoratedDurationField {
        private static final long serialVersionUID = 8049297699408782284L;

        LimitDurationField(org.joda.time.d dVar) {
            super(dVar, dVar.getType());
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long add(long j11, int i11) {
            LimitChronology.this.checkLimits(j11, null);
            long jAdd = getWrappedField().add(j11, i11);
            LimitChronology.this.checkLimits(jAdd, "resulting");
            return jAdd;
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getDifference(long j11, long j12) {
            LimitChronology.this.checkLimits(j11, "minuend");
            LimitChronology.this.checkLimits(j12, "subtrahend");
            return getWrappedField().getDifference(j11, j12);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getDifferenceAsLong(long j11, long j12) {
            LimitChronology.this.checkLimits(j11, "minuend");
            LimitChronology.this.checkLimits(j12, "subtrahend");
            return getWrappedField().getDifferenceAsLong(j11, j12);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getMillis(int i11, long j11) {
            LimitChronology.this.checkLimits(j11, null);
            return getWrappedField().getMillis(i11, j11);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getValue(long j11, long j12) {
            LimitChronology.this.checkLimits(j12, null);
            return getWrappedField().getValue(j11, j12);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getValueAsLong(long j11, long j12) {
            LimitChronology.this.checkLimits(j12, null);
            return getWrappedField().getValueAsLong(j11, j12);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getMillis(long j11, long j12) {
            LimitChronology.this.checkLimits(j12, null);
            return getWrappedField().getMillis(j11, j12);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long add(long j11, long j12) {
            LimitChronology.this.checkLimits(j11, null);
            long jAdd = getWrappedField().add(j11, j12);
            LimitChronology.this.checkLimits(jAdd, "resulting");
            return jAdd;
        }
    }

    private class a extends org.joda.time.field.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final org.joda.time.d f85559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final org.joda.time.d f85560d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final org.joda.time.d f85561e;

        a(org.joda.time.b bVar, org.joda.time.d dVar, org.joda.time.d dVar2, org.joda.time.d dVar3) {
            super(bVar, bVar.getType());
            this.f85559c = dVar;
            this.f85560d = dVar2;
            this.f85561e = dVar3;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long add(long j11, int i11) {
            LimitChronology.this.checkLimits(j11, null);
            long jAdd = getWrappedField().add(j11, i11);
            LimitChronology.this.checkLimits(jAdd, "resulting");
            return jAdd;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long addWrapField(long j11, int i11) {
            LimitChronology.this.checkLimits(j11, null);
            long jAddWrapField = getWrappedField().addWrapField(j11, i11);
            LimitChronology.this.checkLimits(jAddWrapField, "resulting");
            return jAddWrapField;
        }

        @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
        public int get(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            return getWrappedField().get(j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsShortText(long j11, Locale locale) {
            LimitChronology.this.checkLimits(j11, null);
            return getWrappedField().getAsShortText(j11, locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsText(long j11, Locale locale) {
            LimitChronology.this.checkLimits(j11, null);
            return getWrappedField().getAsText(j11, locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getDifference(long j11, long j12) {
            LimitChronology.this.checkLimits(j11, "minuend");
            LimitChronology.this.checkLimits(j12, "subtrahend");
            return getWrappedField().getDifference(j11, j12);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long getDifferenceAsLong(long j11, long j12) {
            LimitChronology.this.checkLimits(j11, "minuend");
            LimitChronology.this.checkLimits(j12, "subtrahend");
            return getWrappedField().getDifferenceAsLong(j11, j12);
        }

        @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
        public final org.joda.time.d getDurationField() {
            return this.f85559c;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getLeapAmount(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            return getWrappedField().getLeapAmount(j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public final org.joda.time.d getLeapDurationField() {
            return this.f85561e;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumShortTextLength(Locale locale) {
            return getWrappedField().getMaximumShortTextLength(locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumTextLength(Locale locale) {
            return getWrappedField().getMaximumTextLength(locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            return getWrappedField().getMaximumValue(j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            return getWrappedField().getMinimumValue(j11);
        }

        @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
        public final org.joda.time.d getRangeDurationField() {
            return this.f85560d;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public boolean isLeap(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            return getWrappedField().isLeap(j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long remainder(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            long jRemainder = getWrappedField().remainder(j11);
            LimitChronology.this.checkLimits(jRemainder, "resulting");
            return jRemainder;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long roundCeiling(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            long jRoundCeiling = getWrappedField().roundCeiling(j11);
            LimitChronology.this.checkLimits(jRoundCeiling, "resulting");
            return jRoundCeiling;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long roundFloor(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            long jRoundFloor = getWrappedField().roundFloor(j11);
            LimitChronology.this.checkLimits(jRoundFloor, "resulting");
            return jRoundFloor;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long roundHalfCeiling(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            long jRoundHalfCeiling = getWrappedField().roundHalfCeiling(j11);
            LimitChronology.this.checkLimits(jRoundHalfCeiling, "resulting");
            return jRoundHalfCeiling;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long roundHalfEven(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            long jRoundHalfEven = getWrappedField().roundHalfEven(j11);
            LimitChronology.this.checkLimits(jRoundHalfEven, "resulting");
            return jRoundHalfEven;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long roundHalfFloor(long j11) {
            LimitChronology.this.checkLimits(j11, null);
            long jRoundHalfFloor = getWrappedField().roundHalfFloor(j11);
            LimitChronology.this.checkLimits(jRoundHalfFloor, "resulting");
            return jRoundHalfFloor;
        }

        @Override // org.joda.time.field.c, org.joda.time.field.b, org.joda.time.b
        public long set(long j11, int i11) {
            LimitChronology.this.checkLimits(j11, null);
            long j12 = getWrappedField().set(j11, i11);
            LimitChronology.this.checkLimits(j12, "resulting");
            return j12;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long add(long j11, long j12) {
            LimitChronology.this.checkLimits(j11, null);
            long jAdd = getWrappedField().add(j11, j12);
            LimitChronology.this.checkLimits(jAdd, "resulting");
            return jAdd;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long set(long j11, String str, Locale locale) {
            LimitChronology.this.checkLimits(j11, null);
            long j12 = getWrappedField().set(j11, str, locale);
            LimitChronology.this.checkLimits(j12, "resulting");
            return j12;
        }
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14, int i15, int i16, int i17) throws IllegalArgumentException {
        long dateTimeMillis = getBase().getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17);
        checkLimits(dateTimeMillis, "resulting");
        return dateTimeMillis;
    }

    private org.joda.time.b convertField(org.joda.time.b bVar, HashMap<Object, Object> map) {
        if (bVar == null || !bVar.isSupported()) {
            return bVar;
        }
        if (map.containsKey(bVar)) {
            return (org.joda.time.b) map.get(bVar);
        }
        a aVar = new a(bVar, convertField(bVar.getDurationField(), map), convertField(bVar.getRangeDurationField(), map), convertField(bVar.getLeapDurationField(), map));
        map.put(bVar, aVar);
        return aVar;
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(long j11, int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        checkLimits(j11, null);
        long dateTimeMillis = getBase().getDateTimeMillis(j11, i11, i12, i13, i14);
        checkLimits(dateTimeMillis, "resulting");
        return dateTimeMillis;
    }
}
